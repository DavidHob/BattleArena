package org.example;

import javax.swing.JOptionPane;
import java.util.Random;

public class Battle {

    public String executeAction(
            ArenaCharacter actor,
            ArenaCharacter opponent,
            Action action) {

        String actionMessage;

        if (action == Action.ATTACK) {
            int healthBefore = opponent.getHealth();
            actor.attack(opponent);
            int healthLoss = healthBefore - opponent.getHealth();

            actionMessage = actor.getName() + " attackerade "
                    + opponent.getName() + " och gjorde "
                    + healthLoss + " skada";
        } else {
            actionMessage = actor.useSpecialAbility(opponent);
        }

        printActionResult(actor, opponent, action, actionMessage);
        return actionMessage;
    }

    private void printActionResult(
            ArenaCharacter actor,
            ArenaCharacter opponent,
            Action action,
            String actionMessage) {

        System.out.println(actionMessage);
        System.out.println(actor.getName() + " valde:" + action);
        System.out.println(actor.getName() + " :" + actor.getHealth());
        System.out.println(opponent.getName() + " :" + opponent.getHealth());
    }

    public boolean isOver(
            ArenaCharacter player,
            ArenaCharacter computer) {

        return player.isDefeated() || computer.isDefeated();
    }

    // Anropas när matchen är slut.
    public ArenaCharacter getWinner(
            ArenaCharacter player,
            ArenaCharacter computer) {

        if (player.isDefeated()) {
            return computer;
        }

        return player;
    }

    public Action chooseComputerAction() {
        Random random = new Random();

        if (random.nextBoolean()) {
            return Action.ATTACK;
        }

        return Action.SPECIAL;
    }

    private String askPlayerAction(
            ArenaCharacter player,
            ArenaCharacter computer,
            String lastComputerAction) {

        return JOptionPane.showInputDialog(
                lastComputerAction
                        + "\nDin HP: " + player.getHealth()
                        + "\nDin mana:" + player.getMana()
                        + "\nDatorns HP: " + computer.getHealth()
                        + "\nDatorns mana:" + computer.getMana()
                        + "\n\n1. Attack\n2. SpecialAbility"
        );
    }

    private String playComputerTurn(
            ArenaCharacter computer,
            ArenaCharacter player) {

        Action computerAction = chooseComputerAction();

        // Utan tillräcklig mana används en vanlig attack.
        if (computerAction == Action.SPECIAL
                && !computer.trySpendMana()) {
            computerAction = Action.ATTACK;
        }

        return executeAction(computer, player, computerAction);
    }

    // Returnerar null om spelaren avbryter matchen.
    public ArenaCharacter play(
            ArenaCharacter player,
            ArenaCharacter computer) {

        String lastComputerAction = "";

        while (!isOver(player, computer)) {
            String actionChoice =
                    askPlayerAction(player, computer, lastComputerAction);

            if (actionChoice == null) {
                return null;
            }

            if (actionChoice.equals("1")) {
                executeAction(player, computer, Action.ATTACK);
            } else if (actionChoice.equals("2")) {
                if (!player.trySpendMana()) {
                    JOptionPane.showMessageDialog(
                            null, "Du måste ha 20 mana");
                    continue;
                }

                executeAction(player, computer, Action.SPECIAL);
            } else {
                JOptionPane.showMessageDialog(null, "Välj 1 eller 2");
                continue;
            }

            // En besegrad dator ska inte få en tur.
            if (!isOver(player, computer)) {
                lastComputerAction = playComputerTurn(computer, player);
            }
        }

        ArenaCharacter winningCharacter = getWinner(player, computer);

        System.out.println("Vinnaren är: " + winningCharacter.getName());
        JOptionPane.showMessageDialog(
                null, "Vinnaren är: " + winningCharacter.getName());

        return winningCharacter;
    }
}
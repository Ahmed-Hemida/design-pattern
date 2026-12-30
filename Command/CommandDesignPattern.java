import commands.AttackCommand;
import commands.Command;
import commands.JumpCommand;
import commands.MoveLeftCommand;
import commands.MoveRightCommand;
import model.Player;

public class CommandDesignPattern {
    public static void main(String[] args) {

                Player player = new Player("Ninja");

                movePlayerRight(player);
                movePlayerRight(player);
               jumpPlayer(player);
    }

    private static void runCommandDemo() {
        System.out.println("=== Command Design Pattern: Player Input System ===");

        // Receiver: this is the object that knows how to perform the actions.
        Player player = new Player("Ninja");

        movePlayerRight(player);
        movePlayerRight(player);
        jumpPlayer(player);
        attackPlayer(player);
        Command moveLeft = movePlayerLeft(player);

        System.out.println("Current state: " + player);

        System.out.println("Undoing the last command:");
        moveLeft.undo();
        System.out.println("Current state: " + player);

        System.out.println("Executing a command directly:");
        jumpPlayer(player);
        System.out.println("Current state: " + player);
    }

    private static Command movePlayerLeft(Player player) {
        Command command = new MoveLeftCommand(player);
        command.execute();
        return command;
    }

    private static void movePlayerRight(Player player) {

        Command command = new MoveRightCommand(player);
        command.execute();
    }

    private static void jumpPlayer(Player player) {
        Command command = new JumpCommand(player);
        command.execute();
    }

        private static void attackPlayer(Player player) {
            Command command = new AttackCommand(player);
            command.execute();
        }

    }

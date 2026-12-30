package commands;

import model.Player;

public class MoveRightCommand implements Command {
    private final Player player;

    public MoveRightCommand(Player player) {
        this.player = player;
    }

    @Override
    public void execute() {
        player.moveRight();
        player.moveRight();
        player.moveRight();
        player.moveRight();
    }

    @Override
    public void undo() {
        player.moveLeft();
    }
}

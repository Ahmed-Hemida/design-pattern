package commands;

/** A request that can be executed and reversed. */
public interface Command {
    void execute();

    void undo();
}

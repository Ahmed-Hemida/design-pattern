# Command Pattern Sequence Diagram

```mermaid
sequenceDiagram
    actor User
    participant Main as CommandDesignPattern.main()
    participant Demo as runCommandDemo()
    participant Helper as Action helper function
    participant Command as Command object
    participant Player as Player receiver

    User->>Main: Start program
    Main->>Demo: runCommandDemo()

    Demo->>Helper: movePlayerRight(player)
    Helper->>Command: create MoveRightCommand
    Helper->>Command: execute()
    Command->>Player: moveRight()
    Player-->>Command: Update position

    Demo->>Helper: jumpPlayer(player)
    Helper->>Command: create JumpCommand
    Helper->>Command: execute()
    Command->>Player: jump()
    Player-->>Command: Set airborne

    Demo->>Helper: attackPlayer(player)
    Helper->>Command: create AttackCommand
    Helper->>Command: execute()
    Command->>Player: attack()
    Player-->>Command: Set attacking

    Demo->>Helper: movePlayerLeft(player)
    Helper->>Command: create MoveLeftCommand
    Helper->>Command: execute()
    Command->>Player: moveLeft()
    Player-->>Command: Update position
    Helper-->>Demo: Return MoveLeftCommand

    Demo->>Command: undo()
    Command->>Player: moveRight()
    Player-->>Command: Restore position

    Demo-->>Main: Demo complete
    Main-->>User: Program output
```

## Class Diagram

```mermaid
classDiagram
    class Command {
        <<interface>>
        +execute()
        +undo()
    }

    class MoveLeftCommand {
        -Player player
        +MoveLeftCommand(Player player)
        +execute()
        +undo()
    }

    class MoveRightCommand {
        -Player player
        +MoveRightCommand(Player player)
        +execute()
        +undo()
    }

    class JumpCommand {
        -Player player
        +JumpCommand(Player player)
        +execute()
        +undo()
    }

    class AttackCommand {
        -Player player
        +AttackCommand(Player player)
        +execute()
        +undo()
    }

    class Player {
        -String name
        -int x
        -boolean airborne
        -boolean attacking
        +moveLeft()
        +moveRight()
        +jump()
        +land()
        +attack()
        +cancelAttack()
    }

    class CommandDesignPattern {
        +main(String[] args)
        -runCommandDemo()
        -movePlayerLeft(Player player)
        -movePlayerRight(Player player)
        -jumpPlayer(Player player)
        -attackPlayer(Player player)
    }

    Command <|.. MoveLeftCommand
    Command <|.. MoveRightCommand
    Command <|.. JumpCommand
    Command <|.. AttackCommand

    MoveLeftCommand --> Player
    MoveRightCommand --> Player
    JumpCommand --> Player
    AttackCommand --> Player
    CommandDesignPattern ..> Command
    CommandDesignPattern ..> Player
```


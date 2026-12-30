package model;

public class Player {
    private final String name;
    private int x;
    private boolean airborne;
    private boolean attacking;

    public Player(String name) {
        this.name = name;
    }

    public void moveLeft() {
        x--;
        System.out.println(name + " moved left to x=" + x);
    }

    public void moveRight() {
        x++;
        System.out.println(name + " moved right to x=" + x);
    }

    public void jump() {
        if (!airborne) {
            airborne = true;
            System.out.println(name + " jumped");
        } else {
            System.out.println(name + " is already in the air");
        }
    }

    public void land() {
        airborne = false;
        System.out.println(name + " landed");
    }

    public void attack() {
        attacking = true;
        System.out.println(name + " attacked");
    }

    public void cancelAttack() {
        attacking = false;
        System.out.println(name + " cancelled the attack");
    }

    @Override
    public String toString() {
        return "Player{name='%s', x=%d, airborne=%s, attacking=%s}"
                .formatted(name, x, airborne, attacking);
    }
}

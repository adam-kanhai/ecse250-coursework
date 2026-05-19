package ecse250.assignment1;

public class AngryBee extends HoneyBee {
    private int attackDamage;
    public static int BASE_HEALTH;
    public static int BASE_COST;


    public AngryBee(Tile position, int attackDamage) {
        super(position, BASE_HEALTH, BASE_COST);
        this.attackDamage = attackDamage;
    }

    public boolean takeAction() {
        if (!this.getPosition().isOnThePath()) {
            return false;
        }

        if (!this.getPosition().isNest() && this.getPosition().getHornet() != null) {
            this.getPosition().getHornet().takeDamage(attackDamage);
            return true;
        }

        Tile next = this.getPosition().towardTheNest();
        if (next != null && !next.isNest() && next.getHornet() != null) {
            next.getHornet().takeDamage(attackDamage);
            return true;
        }

        return false;
    }
}


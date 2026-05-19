package ecse250.assignment1;

public abstract class HoneyBee extends Insect {

    private int foodCost;
    public static double HIVE_DMG_REDUCTION = 0.1;

    public HoneyBee(Tile position, int healthPoints, int foodCost) {
        super(position, healthPoints);
        this.foodCost = foodCost;
    }

    public int getCost(){
        return this.foodCost;
    }

    public void takeDamage(int damageTaken){
        int health = this.getHealth();
        if (this.getPosition().isHive()){
            int new_health = (int) (health - (damageTaken*(HIVE_DMG_REDUCTION)));
            if (new_health <= 0){
                this.getPosition().removeInsect(this);
            }
            else {
                this.changeHealth(new_health);
            }
        }
        else {
            int new_health = health - damageTaken;
            if (new_health <= 0){
                this.getPosition().removeInsect(this);
            }
            else {
                this.changeHealth(new_health);
            }
        }

    }
}

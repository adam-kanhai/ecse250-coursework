package ecse250.assignment1;

public class BusyBee extends HoneyBee {
    public static int BASE_HEALTH = 5;
    public static int BASE_COST = 2;
    public static int BASE_AMOUNT_COLLECTED = 2;

    public BusyBee(Tile position) {
        super(position, BASE_HEALTH, BASE_COST);
    }

    public boolean takeAction(){
        this.getPosition().storeFood(BASE_AMOUNT_COLLECTED);
        return true;
    }
}

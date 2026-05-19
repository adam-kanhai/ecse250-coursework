package ecse250.assignment1;

public abstract class Insect {
  // TODO
    private Tile position;
    private int healthPoints;

    public Insect(Tile position, int healthPoints){
        this.position = position;
        this.healthPoints = healthPoints;
        if (this.position.addInsect(this) == false){
            throw new IllegalArgumentException("Can't add this insect to this tile!");
        }
    }

    public final Tile getPosition(){
        return this.position;
    }
    public final int getHealth() {
        return this.healthPoints;
    }
    public void changeHealth(int newHealth){
        this.healthPoints = newHealth;
    }
    public void setPosition(Tile position){
        this.position = position;
    }

    public void takeDamage(int damageTaken){
        this.healthPoints -= damageTaken;
        if (this.healthPoints <= 0){
            this.position.removeInsect(this);
        }
    }
    public abstract boolean takeAction();

    public boolean equals(Object object){
        if (this == object){
            return true;
        }
        if (object == null || object.getClass() != this.getClass()){
            return false;
        }
        return (this.healthPoints == ((Insect) object).healthPoints && this.position == ((Insect) object).position);
    }

}

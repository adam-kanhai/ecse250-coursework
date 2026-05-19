package ecse250.assignment1;

public class Hornet extends Insect {
    private int attackDamage;
    public Hornet(Tile position, int healthPoints, int attackDamage) {
        super(position, healthPoints);
        this.attackDamage = attackDamage;
    }

    public boolean takeAction(){
        HoneyBee bee = this.getPosition().getBee();
        if (this.getPosition().isHive() == false){
            if (bee != null){
                bee.takeDamage(this.attackDamage);
            }
            else {
                Tile nextStep = this.getPosition().towardTheHive();
                this.getPosition().removeInsect(this);
                this.setPosition(nextStep);
                nextStep.addInsect(this);
            }
        }
        else {
            if (bee != null){
                bee.takeDamage(this.attackDamage);
            }
            else {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object object){
        if (this == object){
            return true;
        }
        if (object == null || object.getClass() != this.getClass()){
            return false;
        }
        Hornet hornet_obj = (Hornet) object;
        if (this.getPosition() != hornet_obj.getPosition()){
            return false;
        }
        if (this.getHealth() != hornet_obj.getHealth()){
            return false;
        }
        return (this.attackDamage == hornet_obj.attackDamage);
    }
}

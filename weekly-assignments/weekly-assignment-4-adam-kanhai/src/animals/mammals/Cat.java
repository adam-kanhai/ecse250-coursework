package animals.mammals;

public class Cat extends Animal{
    private boolean mood;

    public Cat() {
        super("","","");
        this.mood = false;

    }

    public Cat(boolean mood, String name, String color, String breed) {
        super(name, color, breed);
        this.mood = mood;
    }

    public void meow() {
        if(!mood) {
            System.out.println("MEOW!");
        }
        else {
            System.out.println("meow~");
        }
    }

   //TODO override getSound
    public String getSound(){
        return "Meow";
    }
}

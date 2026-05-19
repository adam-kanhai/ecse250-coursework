package animals.mammals;

public class Dog extends Animal{
	private int energy;

    public Dog(String name) {
        this(name, "brown", "Chihuahua", 2);
    }

	public Dog(String name, String color, String breed, int energy) {
		super(name, color, breed);
		this.energy = energy;
	}

	public void bark() {
		if (energy>5) {
			System.out.println("WOOF WOOF!");
		}
		else {
			System.out.println("woof woof");
		}
	}

	@Override
	public String getSound() {
		return "Woof";
	}

    @Override
    public boolean equals(Object object) {
		if (object == null || !(object instanceof Dog)) {
			return false;
		}
		if (!super.equals(object)) {
			return false;
		}
		return ((Dog) object).energy == this.energy;
    }
	
}

package animals.mammals;

public class AnimalArrayList {
	
	Animal[] array ;
	int size ;
	static int INITIAL_CAPACITY = 10;
			
	public AnimalArrayList() {
		array = new Animal[INITIAL_CAPACITY] ;
		size = 0 ;
	}
	
	public void add(Animal d) {
		if (size == this.array.length){
			Animal[] newArray = new Animal[size + 1];
			for (int i = 0; i < size; i++){
				newArray[i] = array[i];
			}
			newArray[size] = d;
			this.array = newArray;
			this.size = size + 1;
		}
		else {
			this.array[size] = d;
			this.size = size + 1;
		}
	}
	
	public String toString() {
		
		// start with an empty string​
		String msg = "" ;
				
		// start with the head node				
		for (int i = 0 ; i < size ; i++ ) {
			// append animal name
			msg = msg + array[i].getName() + "\n" ;
		}		
		return msg ;
	}
}

package ecse250.assignment1;

import java.lang.reflect.Array;

public class SwarmOfHornets {
  private Hornet[] hornets;
  private int swarmSize;

  public SwarmOfHornets(){
      this.hornets = new Hornet[0];
      this.swarmSize = 0;
  }
  public int sizeOfSwarm(){
      return this.swarmSize;
  }
  public Hornet[] getHornets(){
      // Creates a new array new_hornets with size .swarmSize'
      // This is ensures the array returned is the size of.swarmSize
      Hornet[] new_hornets = new Hornet[this.swarmSize];
      for (int i = 0; i < this.swarmSize; i++){
          new_hornets[i] = this.hornets[i];
      }
      return new_hornets;
  }
  public Hornet getFirstHornet(){
      if (this.swarmSize == 0) {
          return null;
      }
      else {
         return this.hornets[0];
      }
  }
  public void addHornet(Hornet new_hornet){
      Hornet[] new_hornets = new Hornet[this.swarmSize + 1];
      for (int i = 0; i < this.swarmSize; i++){
          new_hornets[i] = this.hornets[i];
      }
      new_hornets[this.swarmSize] = new_hornet;

      this.hornets = new_hornets;
      this.swarmSize++;
  }
  public boolean removeHornet(Hornet hornet){
      boolean hornetRemoved = false;
      Hornet[] new_hornets = new Hornet[this.swarmSize-1];
      int j = 0;
      for (int i = 0; i < this.swarmSize; i++){
          if (this.hornets[i] == hornet && hornetRemoved == false){
              hornetRemoved = true;
          }
          else {
              new_hornets[j] = this.hornets[i];
              j++;
          }
      }
      if (hornetRemoved){
          this.hornets = new_hornets;
          swarmSize--;
      }
      return hornetRemoved;
  }

}

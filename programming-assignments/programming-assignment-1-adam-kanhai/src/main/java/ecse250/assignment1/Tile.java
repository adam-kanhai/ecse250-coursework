package ecse250.assignment1;

public class Tile {
  private int foodPresent;
  private boolean beeHiveBuilt;
  private boolean hornetNestBuilt;
  private boolean onPath;
  private Tile nextTileOnPath;
  private Tile prevTileOnPath;
  private HoneyBee bee;
  private SwarmOfHornets hornets;

  public Tile(){
      this.foodPresent = 0;
      this.beeHiveBuilt = false;
      this.hornetNestBuilt = false;
      this.onPath = false;
      this.nextTileOnPath = null;
      this.prevTileOnPath = null;
      this.bee = null;
      this.hornets = new SwarmOfHornets(); // empty swarm
  }
  public Tile(int foodPresent, boolean beeHiveBuilt, boolean hornetNestBuilt, boolean onPath,
              Tile nextTileOnPath, Tile prevTileOnPath, HoneyBee bee, SwarmOfHornets hornets) {
      this.foodPresent = foodPresent;
      this.beeHiveBuilt = beeHiveBuilt;
      this.hornetNestBuilt = hornetNestBuilt;
      this.onPath = onPath;
      this.nextTileOnPath = nextTileOnPath;
      this.prevTileOnPath = prevTileOnPath;
      this.bee = bee;
      this.hornets = hornets;
  }

  public boolean isHive(){
      return this.beeHiveBuilt;
  }
  public boolean isNest(){
      return this.hornetNestBuilt;
  }
  public void buildHive(){
      this.beeHiveBuilt = true;
  }
  public void buildNest(){
      this.hornetNestBuilt = true;
  }
  public boolean isOnThePath(){
      return this.onPath;
  }
  public Tile towardTheHive(){
      if (this.onPath == false || this.beeHiveBuilt == true){
          return null;
      }
      else {
          return this.nextTileOnPath;
      }
  }
  public Tile towardTheNest(){
      if (this.onPath == false || this.hornetNestBuilt == true){
          return null;
      }
      else {
          return this.prevTileOnPath;
      }
  }
  public void createPath(Tile nextTile, Tile prevTile){
      if (((nextTile == null && !(this.isHive())) || (prevTile == null && !(this.isNest())))){
          throw new IllegalArgumentException("This tile is end of path!");
      }
      else {
          this.nextTileOnPath = nextTile;
          this.prevTileOnPath = prevTile;
          this.onPath = true;
      }
    }
    public int collectFood(){
      int food = this.foodPresent;
      this.foodPresent = 0;
      return food;
    }
    public void storeFood(int food){
      this.foodPresent += food;
    }
    public int getNumOfHornets(){
      return this.hornets.sizeOfSwarm();
    }
    public HoneyBee getBee(){
      return this.bee;
    }
    public Hornet getHornet(){
      return this.hornets.getFirstHornet();
    }
    public Hornet[] getHornets(){
      return this.hornets.getHornets();
    }
    public boolean addInsect(Insect insect){
      boolean insectAdded = false;
      if (insect instanceof HoneyBee){
          if (this.bee == null && !(this.hornetNestBuilt == true)) {
              this.bee = (HoneyBee) insect;
              insect.setPosition(this);
              insectAdded = true;
          }
          else {
              insectAdded = false;
          }
      }
      else {
          if (this.onPath == true || this.beeHiveBuilt == true || this.hornetNestBuilt == true){
              this.hornets.addHornet((Hornet) insect);
              insect.setPosition(this);
              insectAdded = true;
          }
          else {
              insectAdded = false;
          }
      }
      return insectAdded;
    }

    public boolean removeInsect(Insect insect){
      if (insect instanceof HoneyBee){
          if (insect == this.bee) {
              this.bee = null;
              insect.setPosition(null);
              return true;
          }
      }
      else {
          if (this.hornets.removeHornet((Hornet) insect) == true){
              insect.setPosition(null);
              return true;
          }
      }
      return false;
    }


}

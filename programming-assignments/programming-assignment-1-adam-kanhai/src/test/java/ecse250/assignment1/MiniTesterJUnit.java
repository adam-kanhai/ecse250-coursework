
package ecse250.assignment1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class MiniTesterJUnit {
    @Test
    @Tag("score:0")
    @DisplayName("Test if the expected class names exist")
    void testClassNames() {
        String[] expectedClassNames = {"AngryBee", "BusyBee", "HoneyBee", "Hornet", "Insect", "SwarmOfHornets", "Tile"};
        boolean allClassesExist = true;
        for (String className : expectedClassNames) {
            try {
                Class.forName("ecse250.assignment1." + className);
            } catch (ClassNotFoundException e) {
                System.out.println("Missing class: " + className);
                allClassesExist = false;
            }
        }
        // Print that all classes exist
        assertTrue(allClassesExist, "Not all expected classes exist..");
        System.out.println("All expected class names exist..");

    }

    @Test
    @Tag("score:0")
    @DisplayName("Test if Insect and HoneyBee are abstract classes")
    void testAbstractClasses() {
        // Test if Unit and MilitaryUnit are abstract
        assertTrue(Modifier.isAbstract(HoneyBee.class.getModifiers()), "HoneyBee should be an abstract class..");
        assertTrue(Modifier.isAbstract(Insect.class.getModifiers()), "Insect should be an abstract class..");
    }

    @Test
    @Tag("score:0")
    @DisplayName("Testing inheritance for Insect and HoneyBee")
    void testInheritance() {
        boolean allInheritanceCorrect = true;
        allInheritanceCorrect &= isSubclass(AngryBee.class, HoneyBee.class);
        allInheritanceCorrect &= isSubclass(BusyBee.class, HoneyBee.class);
        allInheritanceCorrect &= isSubclass(HoneyBee.class, Insect.class);
        allInheritanceCorrect &= isSubclass(Hornet.class, Insect.class);

        assertTrue(allInheritanceCorrect, "Not all inheritances are correct..");
    }

    @Test
    @Tag("score:0")
    @DisplayName("Test if all expected classes have a constructor")
    void testIfAllClassesHaveAConstructor() {
        String[] expectedClassNames = {"AngryBee", "BusyBee", "HoneyBee", "Hornet", "Insect", "SwarmOfHornets", "Tile"};
        // Test if all classes have a constructor
        boolean allClassesHaveAConstructor = true;
        for (String className : expectedClassNames) {
            try {
                Constructor<?> constructor = Class.forName("ecse250.assignment1." + className).getDeclaredConstructors()[0];
                if (constructor.getParameterCount() == 0) {
                    if (className.equals("SwarmOfHornets") || className.equals("Tile")) {
                        continue;
                    }
                    System.out.println("Missing constructor for class: " + className);
                    allClassesHaveAConstructor = false;
                }
            } catch (ClassNotFoundException e) {
                System.out.println("Missing class: " + className);
                allClassesHaveAConstructor = false;
            }
        }
        // Print that all classes have a constructor
        assertTrue(allClassesHaveAConstructor, "Not all classes have a constructor..");
        System.out.println("All classes have a constructor..");
    }

    @Test
    @Tag("score:0")
    @DisplayName("Test expected method names for each class")
    void testMethodNamesForClasses() throws ClassNotFoundException {
        boolean allMethodsExist = true;
        //For Insect
        allMethodsExist &= testMethodNamesForClass("Insect", "getPosition", "getHealth", "setPosition", "takeDamage", "takeAction", "equals");
        //For AngryBee
        allMethodsExist &= testMethodNamesForClass("AngryBee", "takeAction");
        //For BusyBee
        allMethodsExist &= testMethodNamesForClass("BusyBee", "takeAction");
        //For HoneyBee
        allMethodsExist &= testMethodNamesForClass("HoneyBee", "getCost", "takeDamage");
        //For Hornet
        allMethodsExist &= testMethodNamesForClass("Hornet", "takeAction", "equals");
        //For Tile
        allMethodsExist &= testMethodNamesForClass("Tile", "isHive", "isNest", "buildHive", "buildNest", "isOnThePath", "towardTheHive", "towardTheNest", "createPath", "collectFood", "storeFood", "getNumOfHornets", "getBee", "getHornet", "getHornets", "addInsect", "removeInsect");
        //For SwarmOfHornets
        allMethodsExist &= testMethodNamesForClass("SwarmOfHornets", "sizeOfSwarm", "getHornets", "addHornet", "removeHornet", "getFirstHornet");

        assertTrue(allMethodsExist, "Not all expected methods exist..");
        System.out.println("All expected method names exist..");
    }

    @Test
    @Tag("score:0")
    @DisplayName("Test if any expected declared fields are missing")
    void testDeclaredFields() {
        boolean allFieldsExist = true;
        allFieldsExist &= checkFieldsForClass("AngryBee", int.class, int.class, int.class);
        allFieldsExist &= checkFieldsForClass("BusyBee", int.class, int.class, int.class);
        allFieldsExist &= checkFieldsForClass("HoneyBee", double.class, int.class);
        allFieldsExist &= checkFieldsForClass("Hornet", int.class, int.class);
        allFieldsExist &= checkFieldsForClass("SwarmOfHornets", Hornet[].class, int.class);
        allFieldsExist &= checkFieldsForClass("Insect", Tile.class, int.class);
        allFieldsExist &= checkFieldsForClass("Tile", int.class, boolean.class, boolean.class, boolean.class, Tile.class, Tile.class, SwarmOfHornets.class, HoneyBee.class);

        assertTrue(allFieldsExist, "Not all expected declared fields exist..");
        System.out.println("All expected declared fields exist..");
    }

    private boolean isSubclass(Class<?> childClass, Class<?> parentClass) {
        if (!parentClass.isAssignableFrom(childClass)) {
            System.out.println(childClass.getSimpleName() + " should be a subclass of " + parentClass.getSimpleName());
            return false;
        }
        return true;
    }

    private boolean testMethodNamesForClass(String className, String... expectedMethodNames) throws ClassNotFoundException {
        Class<?> clazz = Class.forName("ecse250.assignment1." + className);
        Method[] methods = clazz.getDeclaredMethods();
        Map<String, Method> methodMap = new HashMap<>();
        boolean allMethodsExist = true;
        // Add all declared methods to a map for quick lookup
        for (Method method : methods) {
            methodMap.put(method.getName(), method);
        }

        // Check if each expected method name exists and print those that are missing
        for (String methodName : expectedMethodNames) {
            if (!methodMap.containsKey(methodName)) {
                System.out.println("Missing expected method name in class " + className + ": " + methodName);
                allMethodsExist = false;
            }
        }
        return allMethodsExist;
    }

    public static boolean checkFieldsForClass(String className, Class<?>... expectedFieldTypes) {
        boolean classFieldsExist = true;
        try {
            Class<?> clazz = Class.forName("ecse250.assignment1." + className);
            Field[] fields = clazz.getDeclaredFields();

            Set<Class<?>> expectedTypesSet = new HashSet<>();
            for (Class<?> expectedFieldType : expectedFieldTypes) {
                expectedTypesSet.add(expectedFieldType);
            }

            for (Field field : fields) {
                if (expectedTypesSet.contains(field.getType())) {
                    expectedTypesSet.remove(field.getType());
                }
            }
            if (!expectedTypesSet.isEmpty()) {
                System.out.println("Missing expected declared field(s) in class " + className + ": " + expectedTypesSet);
                classFieldsExist = false;
            }
        } catch (ClassNotFoundException e) {
            // Handle class not found exception here if needed
            return false;
        }
        return classFieldsExist;
    }

    @Test
    @Tag("score:1")
    @DisplayName("Test Insect fields")
    void testInsectFields() {
        assertTrue(checkFieldsForClass("Insect", Tile.class, int.class), "Insect should have private fields Tile position and int health");
    }

    @Test
    @Tag("score:1")
    @DisplayName("Test Hornet fields")
    void testHornetFields() {
        assertTrue(checkFieldsForClass("Hornet", int.class), "Hornet should have private fields int attackDamage");
    }

    @Test
    @Tag("score:1")
    @DisplayName("Test HoneyBee fields")
    void testHoneyBeeFields() {
        assertTrue(checkFieldsForClass("HoneyBee", double.class, int.class), "HoneyBee should have private fields double cost and int health");
    }

    @Test
    @Tag("score:1")
    @DisplayName("Test presence of two public static fields BASE_HEALTH and BASE_COST")
    void testBusyBeeFields() throws NoSuchFieldException {
        // presence of the two public static fields BASE_HEALTH and BASE_COST 1pt
        Field baseHealth = BusyBee.class.getDeclaredField("BASE_HEALTH");
        assertTrue(Modifier.isPublic(baseHealth.getModifiers()));
        assertTrue(Modifier.isStatic(baseHealth.getModifiers()));
        assertEquals(int.class, baseHealth.getType());

        Field baseCost = BusyBee.class.getDeclaredField("BASE_COST");
        assertTrue(Modifier.isPublic(baseCost.getModifiers()));
        assertTrue(Modifier.isStatic(baseCost.getModifiers()));
        assertEquals(int.class, baseCost.getType());

    }

    // PRESENCE TESTS
    @Test
    @Tag("score:1")
    @DisplayName("Test presence of two public static fields BASE_HEALTH and BASE_COST and int")
    void testAngryBeeFields() throws NoSuchFieldException {
        // presence of the two public static fields BASE_HEALTH and BASE_COST 1pt
        Field baseHealth = AngryBee.class.getDeclaredField("BASE_HEALTH");
        assertTrue(Modifier.isPublic(baseHealth.getModifiers()));
        assertTrue(Modifier.isStatic(baseHealth.getModifiers()));
        assertEquals(int.class, baseHealth.getType());

        Field baseCost = AngryBee.class.getDeclaredField("BASE_COST");
        assertTrue(Modifier.isPublic(baseCost.getModifiers()));
        assertTrue(Modifier.isStatic(baseCost.getModifiers()));
        assertEquals(int.class, baseCost.getType());
    }

    @Test
    @Tag("score:1")
    @DisplayName("Test SwarmOfHornets fields")
    void testSwarmOfHornetsFields() throws NoSuchFieldException {
        assertTrue(checkFieldsForClass("SwarmOfHornets", Hornet[].class, int.class), "SwarmOfHornets should have private fields Hornet[] hornets, int numOfHornets");
    }

    @Test
    @Tag("score:1")
    @DisplayName("Test Tile fields")
    void testTileFields() throws NoSuchFieldException {
        assertTrue(checkFieldsForClass("Tile", int.class, boolean.class, boolean.class, boolean.class, Tile.class, Tile.class, SwarmOfHornets.class, HoneyBee.class), "Tile should have private fields int food, boolean isOnFire, boolean isHive, boolean isNest, Tile next, Tile previous, SwarmOfHornets swarm, HoneyBee bee");
    }

    @Test
    @Tag("score:1")
    @DisplayName("Test HoneyBee field HIVE DAMAGE REDUCTION")
    void testHoneyBeeFields2() throws NoSuchFieldException {
        // check that HIVE_DMG_REDUCTION is static
        Field hiveDmgReductionField = HoneyBee.class.getDeclaredField("HIVE_DMG_REDUCTION");
        assertTrue(Modifier.isPublic(hiveDmgReductionField.getModifiers()));
        assertTrue(Modifier.isStatic(hiveDmgReductionField.getModifiers()));
        assertEquals(double.class, hiveDmgReductionField.getType());
    }

    @Test
    @Tag("score:1")
    @DisplayName("Test BusyBee field AMOUNT COLLECTED")
    void testBusyBeeFields2() throws NoSuchFieldException {
        // check that BASE AMOUNT COLLECTED is static
        Field baseAmountCollected = BusyBee.class.getDeclaredField("BASE_AMOUNT_COLLECTED");
        assertTrue(Modifier.isPublic(baseAmountCollected.getModifiers()));
        assertTrue(Modifier.isStatic(baseAmountCollected.getModifiers()));
        assertEquals(int.class, baseAmountCollected.getType());
    }

    @Test
    @Tag("score:1")
    @DisplayName("Test Hornet fields")
    void testHornetFields2() throws NoSuchFieldException {
        assertTrue(checkFieldsForClass("Hornet", int.class, int.class), "Hornet should have private field int attackDamage");
    }

    @Test
    @Tag("score:1")
    @DisplayName("Test Insect getHealth()")
    void testInsectGetHealth() {
        Tile hive = new Tile();
        hive.buildHive();
        Tile nest = new Tile();
        nest.buildNest();
        Tile t = new Tile();
        t.createPath(hive, nest);
        Insect insect = new Hornet(t, 10, 2);
        assertEquals(10, insect.getHealth(), "Health should be 10");
    }

    @Test
    @Tag("score:1")
    @DisplayName("Test HoneyBee getCost()")
    void testHoneyBeeGetCost() {
        Tile hive = new Tile();
        hive.buildHive();
        Tile nest = new Tile();
        nest.buildNest();
        Tile t = new Tile();
        t.createPath(hive, nest);
        HoneyBee bee = new BusyBee(t);
        assertEquals(2, bee.getCost(), "Cost should be 2");
    }

    // BASIC GAME TEST

    @Test
    @Tag("score:1")
    @DisplayName("Test Insect takeDamage(): update hp")
    void testTakeDamage1() {
        Tile t = new Tile();
        t.buildHive();
        Insect bee = new BusyBee(t);
        bee.takeDamage(2);
        assertEquals(4, bee.getHealth(), "health points are not updated correctly");

    }

    @Test
    @Tag("score:1")
    @DisplayName("Test takeAction(): stings")
    void testHornetTakeAction1() {
        Tile hive = new Tile();
        hive.buildHive();
        Tile nest = new Tile();
        nest.buildNest();
        Tile t = new Tile();
        t.createPath(hive, nest);
        HoneyBee bee = new BusyBee(t);
        Hornet hornet = new Hornet(t, 10, 2);
        hornet.takeAction();

        assertEquals(3, bee.getHealth(), "Hornet: takeAction() does the wrong amount of damage to bee. Expected: 3, actual: " + bee.getHealth());
    }

    private static String[] getFieldsNames() {
        String[] names = new String[3]; // onPath, towH, towN
        Tile towH = new Tile();
        Tile towN = new Tile();
        Tile sample = new Tile(0, false, false, true, towH, towN, null, null);
        try {
            Field[] declaredFields = Tile.class.getDeclaredFields();
            for (Field f : declaredFields) {
                if (f.getType() == boolean.class) {
                    f.setAccessible(true);
                    boolean bValue = (boolean) f.get(sample);
                    if (bValue == true) {
                        names[0] = f.getName();
                    }
                } else if (f.getType() == Tile.class) {
                    f.setAccessible(true);
                    Tile t = (Tile) f.get(sample);
                    if (t == towH)
                        names[1] = f.getName();
                    else if (t == towN)
                        names[2] = f.getName();
                }
            }
            return names;
        } catch (ReflectiveOperationException e) {
            e.printStackTrace();
        }
        return names;
    }

    // SWARM OF HORNETS TEST

    @Test
    @Tag("score:1")
    @DisplayName("Test SwarmOfHornets constructor creates a SwarmOfHornets")
    void testSwarmOfHornetsConstructor() {
        SwarmOfHornets swarm = new SwarmOfHornets();
        assertNotNull(swarm);
    }

    @Test
    @Tag("score:1")
    @DisplayName("Test addHornet adds a Hornet to the swarm")
    void testAddHornet() {
        Tile hive = new Tile();
        hive.buildHive();
        Tile nest = new Tile();
        nest.buildNest();
        Tile t = new Tile();
        t.createPath(hive, nest);
        Hornet hornet = new Hornet(t, 10, 2);
        SwarmOfHornets swarm = new SwarmOfHornets();
        swarm.addHornet(hornet);

        assertEquals(1, swarm.sizeOfSwarm());
    }

    // TILE TEST

    /**
     * The test case to test the default constructor of Tile
     * It should not be a bee hive or a nest and it should not be on the path
     */
    @Test
    @Tag("score:1")
    @DisplayName("Testing the default constructor(no input) of Tile")
    public void testTileBasicConstructor() {
        Tile defaultTile = new Tile();
        //it should not be a hive
        assertFalse(defaultTile.isHive());
        //it should not be a nest
        assertFalse(defaultTile.isNest());
        //it should not on the path
        assertFalse(defaultTile.isOnThePath());
        //it should not contain bee
        assertNull(defaultTile.getBee());
        //it should not contain hornet
        assertNull(defaultTile.getHornet());
        //it should contain any food
        assertEquals(0, defaultTile.collectFood());


    }

    @Test
    @Tag("score:0")
    @DisplayName("Testing the basic method buildHive() of Tile")
    public void testTileBasicMethod_buildHive() {
        Tile a = new Tile();
        a.buildHive();
        assertTrue(a.isHive());

    }

    /**
     * This test case is used to test addInsect() method
     * We will create a tile that is on the path and add two hornet to it, which should be successful
     * We will add a bee to the same tile which should also be successful
     */

    @Test
    @Tag("score:1")
    @DisplayName("Testing the addInsect() of Tile in successful scenario  ")
    public void testAddInsect_success() {
        Tile t1 = new Tile();
        Tile t2 = new Tile(10, false, false, true, null, null, null, new SwarmOfHornets());
        Tile tile = new Tile(10, false, false, true, t1, t2, null, new SwarmOfHornets());

        Hornet h1 = new Hornet(t2, 10, 999);
        Hornet h2 = new Hornet(t2, 10, 999);
        HoneyBee bee1 = new BusyBee(t1);

        boolean addFirstHornet = tile.addInsect(h1);
        boolean addSecondHornet = tile.addInsect(h2);
        boolean addFirstBee = tile.addInsect(bee1);
        assertTrue(addFirstHornet && addFirstBee && addSecondHornet && (tile.getNumOfHornets() == 2), "The addInsect() method does not update the Tile correctly");


    }
}
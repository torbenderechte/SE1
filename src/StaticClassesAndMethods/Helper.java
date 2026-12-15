package StaticClassesAndMethods;

public class Helper {

    //= Static-block of a class (class constructor)

    static private int count;
    // works as a kind of class constructor
    // is activated before the first instance of a class is constructed
    static {
        count = 0;
    }


    //= static variables

    // Is always accessible without need for an object
    static public final int MAX_VALUE = 10;

    //= static Methods

    // additional static turns the instance method into a class method
    static public int maximum(int a, int b){
        if (a < b){
            return b;
        } else {
            return a;
        }
    }
}

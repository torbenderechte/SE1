package staticClasses;

public class Helper {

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

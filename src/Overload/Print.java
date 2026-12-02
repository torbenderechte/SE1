package Overload;

public class Print {


    //= Overloading Methods
    // Different methods but same names
    //! Method signatures = Input + Name

    public void print() {
        IO.println("No argument");
    }

    public void print(int i) {
        IO.println("int value " + i);
    }

    public void print(double d) {
        IO.println("double value " + d);
    }

    public void print(int i, int j) {
        IO.println("Two int values "+
                i + " and " + j);
    }
}

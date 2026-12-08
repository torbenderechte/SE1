package Overload;

public class Print {


    //= Overloading Methods
    // Different methods but same names
    //! Method signatures = Input + Name (NOT return Type)
    //! Compile Time Binding
    // := the methode print() will be bound while compiling to the corresponding method with the correct argument

    public void print() {
        IO.println("No argument");
    } // No Argument

    public void print(int i) {
        IO.println("int value " + i);
    } // Argument (int)

    public void print(double d) {
        IO.println("double value " + d);
    } // Argument (double)
    //! If there is not Print() function with int input,a number input will automatically be interpreted as Double

    public void print(int i, int j) {
        IO.println("Two int values "+
                i + " and " + j);
    } // Argument (int, int)
}

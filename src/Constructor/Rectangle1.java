package Constructor;

public class Rectangle1 {

    // Instance variables are visible on class level including all methods
    private int width;
    private int height;
    private final boolean hasSolidBorder;

    //+ Constructur structure

    // If no Constructor is implemented IntelliJ will use an empty default constructor

    //! Has to have the name of the class to be a constructor
    //! No return Type
    public Rectangle1(int width, int height, boolean hasSolidBorder){
        //; width = width;
        //! assigns a value to itself
        this.width = width;
        this.height = height;
        this.hasSolidBorder = hasSolidBorder;

        //= Implementing default inside Constructur



        //= this
        //; this.variable = variable;
        // := refers to a variable of this current object
        // resolves method scoped variables conflict with instance scoped variables
        // resolves conflicts between same variable names inside classes
    }

    //= Default Constructor
    //; public Rectangle1(){
    //;     width = height = 4;
    //;     hasSolidBorder = true;
    //; }
}

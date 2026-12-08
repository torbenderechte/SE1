package Constructor;

public class Rectangle1 {

    private int width;
    private int height;
    private boolean hasSolidBorder;

    //+ Constructur structure

    //! Has to have the name of the class to be a constructor
    //! No return Type
    public Rectangle1(int width, int height, boolean hasSolidBorder){
        //; width = width;
        //! assigns a value to itself
        this.width = width;
        this.height = height;
        this.hasSolidBorder = hasSolidBorder;

        //= this
        //; this.variable = variable;
        // := refers to a variable of this current object
        // resolves conflicts between same variable names inside classes
    }
}

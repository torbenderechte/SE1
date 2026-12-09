package Constructor;

public class RectangleUse {
    public static void main(String[] args) {

        //+ Constructor use
        // used to create an object of a class

        //= Default Constructor

        //; Rectangle1 rectangle = new Rectangle1();

        //= Not Default Constructor

        Rectangle1 square = new Rectangle1(2, 2, true);

        //= Constructor Overloading to differanciate between Constructors in the same class
        // Signature changes which Constructor is chosen
        //; Rectangle1 square = new Rectangle1(2);

        //; Rectangle1 square = new Rectangle1();

        //;  Rectangle1 square = new Rectangle1(2, 2, true);
    }
}

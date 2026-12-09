package Scope;

public class Circle {

    //! Instance variable is visible on class level
    private double radius;

    //! variable r is limited to methode scope
    public Circle(double r){
        radius = r;
    }

    public double getDiameter(){
        return 2*radius;
    }
}

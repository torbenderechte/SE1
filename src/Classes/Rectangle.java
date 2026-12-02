package Classes;
//+ Big Header
//= Header
// normal Text
//; out commented code
//! Important stuff
//? Open questions

// Recommended to install the plugin "Better Comments"
// go to settings search for better comments and add 2 new versions one //=(cyan, underlined) for headers and //+(orange, underlined) for big headers and //;(a bit lighter gray) for code


public class Rectangle {

    //+ Syntax to give classes variables
    private float width;
    private float height;

    private boolean hasSolidBorder;

    //+ Class method conventions

    //= Get - Methods for getting variables of an existing object
    // e.x.:
    public float GetWidth(){
        return width;
    }
    public float GetHeight(){
         return height;
    }

    //= Set - Methods for setting variables of an existing object

    public void SetWidth(float newWidth){
        width = newWidth;
    }

    public void SetHeight(float newHeight){
        height = newHeight;
    }

    //= Changing an Objects state
    // e.x.:
     public void ScaleChange(float factor){
        width *= factor;
        height *= factor;
    }

    //= Combined state change and Get methode
    // e.x.:
     public float GetArea(){
         return width * height;
    }

    public float GetPerimeter(){
        return 2 * (height + width) ;
    }

    //= Method definition syntax

    // [access modifier] return_type methodName ([argument(s)]){
    //      [statement(s)]
    // }

}

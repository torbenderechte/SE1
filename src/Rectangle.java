public class Rectangle {

    //= Syntax to give classes variables
    float width;
    float height;

    boolean hasSolidBorder;

    //= Class method conventions

    // Get - Methods for getting variables of an existing object
    // e.x.:
     float GetWidth(){
        return width;
    }
    float GetHeight(){
         return height;
    }

    // Changing an Objects state
    // e.x.:
     void ScaleChange(float factor){
        width *= factor;
        height *= factor;
    }

    // Combined state change and Get methode
    // e.x.:
     float GetArea(){
         return width * height;
    }
}

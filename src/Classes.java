
//= Import conventions

// import java.lang. classes don't have to be imported
// e.x.: import java.lang.io/String/Double/...

//; import java.lang.String;
// does not have to be imported
//; import java.util.Scanner;
//! must be imported from util

//; import java.util.*;
// imports all util classes
//! should not be used for readability


void main() {

    //= using imported classes

    //; java.util.Scanner scan = new java.util.Scanner().nextInt();
    // can be shortened if the package is imported
    //; Scanner scan = new Scanner().nextInt();
    // is the shortened version.

    //= Syntax to create an instance

    Rectangle instanceName = new Rectangle();

    //= Syntax to set the Class variables

    instanceName.width = 5;
    instanceName.height = 5;
    instanceName.hasSolidBorder = true;
    //; square = null;
    //! removes the object reference from square

    //= Syntax for using implemented methodes
    IO.println(instanceName.GetWidth());
    IO.println(instanceName.GetHeight());

    instanceName.ScaleChange(0.5f); // No need for print since there is no output

    IO.println(instanceName.GetArea());
}
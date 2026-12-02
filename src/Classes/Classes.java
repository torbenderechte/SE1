

//+ Head

//= Comment meanings

//+ Big Header
//= Header
// normal Text
//; out commented code
//! Important stuff
//? Open questions

// Recommended to install the plugin "Better Comments"
// go to settings search for better comments and add 2 new versions one //=(cyan, underlined) for headers and //+(orange, underlined) for big headers and //;(a bit lighter gray) for code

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


import Classes.Rectangle;

void main() {

    //+ Using Classes.Classes in your code

    //= using imported classes

    //; java.util.Scanner scan = new java.util.Scanner().nextInt();
    // can be shortened if the package is imported
    //; Scanner scan = new Scanner().nextInt();
    // is the shortened version.

    //= Syntax to create an instance

    Rectangle instanceName = new Rectangle();

    //= Syntax to set the Class variables

    //; instanceName.width = 20;
    //; instanceName.height = 30;
    //; instanceName.hasSolidBorder = true;
    //! Not possible with private variables

    //; square = null;
    //! removes the object reference from square

    instanceName.SetHeight(30f);
    instanceName.SetWidth(20f);
    // using setters to declare variables

    //= Syntax for using implemented Methods
    System.out.println(instanceName.GetWidth());
    System.out.println(instanceName.GetHeight());

    instanceName.ScaleChange(2f); // No need for print since there is no output

    System.out.println(instanceName.GetArea());
    System.out.println(instanceName.GetPerimeter());
}

//+ Methods

//= defining methods outside of classes
// used in C, is NOT object Oriented
//! Static is needed here
//; static float getArea(Classes.Rectangle r){
//;     return r.height * r.width;
//; }
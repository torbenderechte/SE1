
//+ Big Header
//= Header
// normal Text
//; out commented code
//! Important stuff
//? Open questions

// Recommended to install the plugin "Better Comments"
// go to settings search for better comments and add 2 new versions one //= (cyan, underlined) for headers and //+ (orange, underlined) for big headers and //; (a bit lighter gray) for code


import AccessModifier.DayTime;

void main() {

    DayTime t = new DayTime();

    //! Not accessible because of the modifier private
    //; IO.println(t.minutesSinceMidnight = 371);

    // proper way to output values with private variables
    IO.println(t.getMinute());
}

//+ access modifiers

//! Always choose as restrictive as possible
//! use with private, unless you have a good reason not to

//= public
// usable for Other packages
// usable for Child Classes
// Usable in the same Package
// Usable in the same class

//= protected
// usable for Child Classes
// Usable in the same Package
// Usable in the same class

//= omitted/Package Private(No access modifier)
// Usable in the same Package
// Usable in the same class

//= private
// Usable in the same class

//= static
// turn an instance method to a class method
// is the same for every instance in this class/opporates in class scope


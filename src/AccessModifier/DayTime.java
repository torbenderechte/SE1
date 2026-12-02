package AccessModifier;
//+ Big Header
//= Header
// normal Text
//; out commented code
//! Important stuff
//? Open questions

// Recommended to install the plugin "Better Comments"
// go to settings search for better comments and add 2 new versions one //=(cyan, underlined) for headers and //+(orange, underlined) for big headers and //;(a bit lighter gray) for code


public class DayTime {

    //+ Syntax to give classes modifiers

    //! private implementation for safety
    // can only be accessed with Get Methods
    private int minutesSinceMidnight;

    //+ Get Methods to access private variables

    public int getMinute() {
        return minutesSinceMidnight % 60;
    }

    public int getHour() {
        return minutesSinceMidnight / 60;
    }
}

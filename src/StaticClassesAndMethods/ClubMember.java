package StaticClassesAndMethods;

public class ClubMember {

    //= Using Get Methods to return static variables

    // count is set to private to prevent it from being set
    static private int count = 0;

    // used to get the private static variable
    static public int getMemberCount(){
        return count;
    }
}

import StaticClassesAndMethods.ClubMember;
import StaticClassesAndMethods.Helper;

void main() {

    // No need for an Object when using a static method
    IO.println(
            Helper.maximum(4,6)
    );

    //= Using Get Methods to return static variables

    IO.println(ClubMember.getMemberCount());
}
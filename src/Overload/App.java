import Overload.Print;

Package Overload;

void main() {

    Print p = new Print();

    //= using Overloaded Methods
    // same name But different methods

    p.print();

    p.print(5);

    p.print(5d);

    p.print(3,5);
}
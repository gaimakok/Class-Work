package Trials;

/*2. (a) Difference between a constructor, and how does it differ from an odinary method?
    A constructor automatically initializes an object when it is created.
    Example
    BankAccount account1 = new BankAccount(101, "Gai", 50000);

    An ordinary method is a function that can be called on an object to perform a specific action or return a value.
    Example
    account1.deposit(5000);

*/

/*2. (b) Write a class Rectangle with fields width and height (double), and three constructors: 
Rectangle() for a 1 x 1 rectangle, Rectangle(double side) for a square, and Rectangle(double width, double height).
The first two constructors must call the third constructor using this().
 (c) Add the methods area() and perimeter() and two overloaded versions of scale: scale(double factor) and scale
    and scale(double fx, double fy).
*/
public class Rectangle {
    double width;
    double height;

    // Constructor for a 1 x 1 rectangle
    public Rectangle() {
        this(1.0, 1.0);
    }

    // Constructor for a square
    public Rectangle(double side) {
        this(side, side);
    }

    // Third Constructor for a rectangle
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Method to calculate area;
    public double area() {
        return width * height;
    }

    // Method to calculate perimeter
    public double perimeter() {
        return 2 * (width + height);
    }

    // Overloaded scale method
    public void scale(double factor) {
        this.width *= factor;
        this.height *= factor;
    }

    // Overloaded scale method
    public void scale(double fx, double fy) {
        this.width *= fx;
        this.height *= fy;
    }
}

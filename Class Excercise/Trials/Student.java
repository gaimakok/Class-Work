package Trials;

/* 3. (a) Define encapsulation and state two benefits it brings to a program.
    Encapsulation is the practice of bundling data (fields) and methods that operate on that data into a single unit, typically a class, and restricting access to the internal representation of the object. It is achieved by using access modifiers (private, protected, public) to control access to the fields and methods.

    Benefits of encapsulation:
    1. Data Hiding: Encapsulation allows you to hide the internal state of an object and only expose what is necessary through public methods. This prevents external code from directly accessing and modifying the object's state, reducing the risk of unintended side effects.
    2. Improved Maintainability: By encapsulating the implementation details, you can change the internal workings of a class without affecting external code that relies on it. This makes it easier to maintain and update the codebase over time.
*/

/* 3. (b) Write a class Student with private fields name (String), age(int), and grade (double), a constructor, and public getters and setters.
    The setters must reject invalid vlaues by throwing an IllegalArgumentException, keeping the old value:
    - name cannot be null or blank.
    - age must be between 5 and 100.
    - grade must be between 0 and 20. 

    (c) Add a metthod isPassing() that returns true if the grade is 10 or more.


*/
public class Student {
    
    private String name;
    private int age;
    private double grade;

    // Constructor
    public Student(String name, int age, double grade) {
        setName(name);
        setAge(age);
        setGrade(grade);
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or blank.");
        }
        this.name = name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for age
    public void setAge(int age) {
        if (age < 5 || age > 100) {
            throw new IllegalArgumentException("Age must be between 5 and 100.");
        }
        this.age = age;
    }

    // Getter for grade
    public double getGrade() {
        return grade;
    }

    // Setter for grade
    public void setGrade(double grade) {
        if (grade < 0 || grade > 20) {
            throw new IllegalArgumentException("Grade must be between 0 and 20.");
        }
        this.grade = grade;
    }

    // Method to check if the student is passing
    public boolean isPassing() {
        return grade >= 10;
    }
}

/* (d) Explain why removing the setter for name could make the class safer.
    Removing the setter for name would make the class safer by preventing external code from modifying
    the student's name after the object is created. This ensures that the name remains consistent and
    valid throughout the object's lifecycle, reducing the risk of unintended side effects or data corruption.

*/
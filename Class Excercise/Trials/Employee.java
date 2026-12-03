package Trials;

/* 4. (a) Distinguish between a static field and an instance field.
    A static field is a variable that belongs to the class itself, rather than to any specific instance of the class.

    An instance field, on the other hand, is a variable that belongs to a specific instance of a class. 

    Example:
    public class Employee {
        // Static field
        public static int employeeCount = 0;

        // Instance field
        private String name;

        public Employee(String name) {
            this.name = name;
            employeeCount++;
        }
    } 

b) What does the keyword super do in a constructor and in a method? Give one example of each.
When used inside a constructor, super() calls the constructor of the parent class to initialize inherited fields.

Example

class Employee {
    Employee(String name) {
        System.out.println(name);
    }
}

class Manager extends Employee {
    Manager() {
        super("Gai");
    }
}

When used inside a method, super calls a method belonging to the parent class

Example

class Employee {
    void work() {
        System.out.println("Working");
    }
}

class Manager extends Employee {
    void work() {
        super.work();
        System.out.println("Managing");
    }
}

c) Write a class Employee with protected fields name and basSalary, a constructor, a method double monthlyPay() that returns basSalary, and a method describe() that prints name: pay.
d) Write Manager extends Employee with an extra field bonus. Its constructor must call the parent constructor, and monthlyPay() must return the parent's pay plus the bonus.
e) Write intern extends Employee, whose monthlyPay() returns half of baseSalary. Use @Override correctly and state why it is useful

*/
// Parent class
class Employee {

    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double monthlyPay() {
        return baseSalary;
    }

    public void describe() {
        System.out.println(name + ": " + monthlyPay());
    }
}

// Child class 1
class Manager extends Employee {

    double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double monthlyPay() {
        return super.monthlyPay() + bonus;
    }
}

// Child class 2
class Intern extends Employee {

    public Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double monthlyPay() {
        return baseSalary / 2;
    }
}


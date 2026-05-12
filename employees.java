import java.util.ArrayList;
import java.util.List;

// Department class
class Department {
    private int deptID;
    private String name;

    // Constructor
    public Department(int deptID, String name) {
        this.deptID = deptID;
        this.name = name;
    }

    // Getters
    public int getDeptID() {
        return deptID;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Department ID: " + deptID +
               ", Department Name: " + name;
    }
}

// Employee class
class Employee {
    private int id;
    private String name;
    private double salary;
    private Department department;

    // Constructor
    public Employee(int id, String name, double salary, Department department) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public Department getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Employee ID: " + id +
               ", Name: " + name +
               ", Salary: $" + salary +
               ", " + department;
    }
}


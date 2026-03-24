
class Employee {
    String name;
    String department;

    Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Department: " + department);
    }
}


class Manager extends Employee {
    int teamSize;
    String projectName;

    Manager(String name, String department, int teamSize, String projectName) {
        super(name, department);
        this.teamSize = teamSize;
        this.projectName = projectName;
    }

    
    void displayDetails() {
        super.displayDetails(); // call parent method
        System.out.println("Team Size: " + teamSize);
        System.out.println("Project: " + projectName);
    }
}


public class EmployeeMain {
    public static void main(String[] args) {


        Employee e1 = new Employee("Rahul", "HR");

       Manager m1 = new Manager("Jigar", "IT", 5, "AI Project");


        System.out.println("Employee Details:");
        e1.displayDetails();

        System.out.println("\nManager Details:");
        m1.displayDetails();

 
        System.out.println("\nUsing Parent Reference:");
        Employee ref = new Manager("Neha", "Finance", 3, "Banking App");
        ref.displayDetails(); 
	System.out.println("----------------------------------------");
	System.out.println("SHIVANK YADAV");
	System.out.println("ENrollment No:240390107057");

	}
}
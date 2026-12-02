
import java.io.*;

// Employee class
class Employee implements Serializable {

    int id;
    String name, department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
}

class Experiment3 {
    public static void main(String[] args) {

        try {
            // Create employee objects
            Employee e1 = new Employee(101, "Aman", "IT", 50000);
            Employee e2 = new Employee(102, "Riya", "HR", 40000);

            // Serialization
            ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream("employee.txt"));

            out.writeObject(e1);
            out.writeObject(e2);

            out.close();

            System.out.println("Objects serialized successfully!");

            // Deserialization
            ObjectInputStream in = new ObjectInputStream(
                new FileInputStream("employee.txt"));

            Employee a = (Employee) in.readObject();
            Employee b = (Employee) in.readObject();

            in.close();

            // Display employee details
            System.out.println("\nEmployee Details:");

            System.out.println(a.id + " " + a.name + " " +
                a.department + " " + a.salary);

            System.out.println(b.id + " " + b.name + " " +
                b.department + " " + b.salary);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

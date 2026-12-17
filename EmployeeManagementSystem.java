
import java.util.*;
import java.io.*;

class Employee {
    int id;
    String name, department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println(id + " " + name + " " + department + " " + salary);
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        ArrayList<Employee> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        try {
            File file = new File("employees.txt");

            if (file.exists()) {
                Scanner fs = new Scanner(file);
                while (fs.hasNextLine()) {
                    String[] data = fs.nextLine().split(",");
                    list.add(new Employee(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Double.parseDouble(data[3])
                    ));
                }
                
            }

            int choice;

            do {
                System.out.println("\n1. Add Employee");
                System.out.println("2. View Employees");
                System.out.println("3. Save Data");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();

                        list.add(new Employee(id, name, dept, salary));
                        System.out.println("Employee Added Successfully!");
                        break;

                    case 2:
                        for (Employee e : list) {
                            e.display();
                        }
                        break;

                    case 3:
                        PrintWriter pw = new PrintWriter("employees.txt");
                        for (Employee e : list) {
                            pw.println(e.id + "," + e.name + "," +
                                       e.department + "," + e.salary);
                        }
                        pw.close();
                        System.out.println("Data Saved Successfully!");
                        break;

                    case 4:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 4);

        } catch (Exception e) {
            System.out.println("Invalid Input! Please try again.");
        }

            }
}

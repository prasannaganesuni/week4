import java.io.*;
import java.time.LocalDate;
import java.util.*;


class Employee implements Serializable {
    private int id;
    private String name;
    private String department;
    private String position;
    private double salary;
    private LocalDate joinDate;

    public Employee(int id, String name, String department, String position,
                    double salary, LocalDate joinDate) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.position = position;
        this.salary = salary;
        this.joinDate = joinDate;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getPosition() { return position; }
    public double getSalary() { return salary; }
    public LocalDate getJoinDate() { return joinDate; }

    public void setName(String name) { this.name = name; }
    public void setDepartment(String department) { this.department = department; }
    public void setPosition(String position) { this.position = position; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Dept: " + department +
                ", Position: " + position +
                ", Salary: " + salary +
                ", Joined: " + joinDate;
    }
}

public class EmployeeManagementSystem {

    private static final String FILE_NAME = "employees.dat";

    private ArrayList<Employee> employeeList = new ArrayList<>();
    private HashMap<Integer, Employee> employeeMap = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        EmployeeManagementSystem system = new EmployeeManagementSystem();
        system.loadFromFile();
        system.menu();
        system.saveToFile();
    }



    private void menu() {
        int choice;
        do {
            System.out.println("\n==== Employee Management System ====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search by Name");
            System.out.println("6. Search by Department");
            System.out.println("7. Salary Report");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = getIntInput();

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewEmployees();
                case 3 -> updateEmployee();
                case 4 -> deleteEmployee();
                case 5 -> searchByName();
                case 6 -> searchByDepartment();
                case 7 -> salaryReport();
                case 0 -> System.out.println("Exiting system...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }



    private void addEmployee() {
        try {
            System.out.print("ID: ");
            int id = getIntInput();

            if (employeeMap.containsKey(id)) {
                System.out.println("Employee ID already exists!");
                return;
            }

            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("Department: ");
            String dept = scanner.nextLine();

            System.out.print("Position: ");
            String pos = scanner.nextLine();

            System.out.print("Salary: ");
            double salary = getDoubleInput();

            Employee emp = new Employee(id, name, dept, pos, salary, LocalDate.now());
            employeeList.add(emp);
            employeeMap.put(id, emp);

            System.out.println("Employee added successfully.");

        } catch (Exception e) {
            System.out.println("Error adding employee.");
        }
    }

    private void viewEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        employeeList.forEach(System.out::println);
    }

    private void updateEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = getIntInput();

        Employee emp = employeeMap.get(id);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.print("New Name: ");
        emp.setName(scanner.nextLine());

        System.out.print("New Department: ");
        emp.setDepartment(scanner.nextLine());

        System.out.print("New Position: ");
        emp.setPosition(scanner.nextLine());

        System.out.print("New Salary: ");
        emp.setSalary(getDoubleInput());

        System.out.println("Employee updated successfully.");
    }

    private void deleteEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = getIntInput();

        Employee emp = employeeMap.remove(id);
        if (emp != null) {
            employeeList.remove(emp);
            System.out.println("Employee deleted.");
        } else {
            System.out.println("Employee not found.");
        }
    }



    private void searchByName() {
        System.out.print("Enter name keyword: ");
        String keyword = scanner.nextLine().toLowerCase();

        employeeList.stream()
                .filter(e -> e.getName().toLowerCase().contains(keyword))
                .forEach(System.out::println);
    }

    private void searchByDepartment() {
        System.out.print("Enter department: ");
        String dept = scanner.nextLine().toLowerCase();

        employeeList.stream()
                .filter(e -> e.getDepartment().toLowerCase().equals(dept))
                .forEach(System.out::println);
    }



    private void salaryReport() {
        if (employeeList.isEmpty()) {
            System.out.println("No data available.");
            return;
        }

        double total = employeeList.stream().mapToDouble(Employee::getSalary).sum();
        double avg = total / employeeList.size();

        System.out.println("Total Salary: " + total);
        System.out.println("Average Salary: " + avg);
    }



    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            employeeList = (ArrayList<Employee>) ois.readObject();
            employeeMap.clear();

            for (Employee e : employeeList) {
                employeeMap.put(e.getId(), e);
            }

            System.out.println("Employee data loaded.");

        } catch (FileNotFoundException e) {
            System.out.println("No existing data file found.");
        } catch (Exception e) {
            System.out.println("Error loading data.");
        }
    }

    private void saveToFile() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            oos.writeObject(employeeList);
            System.out.println("Employee data saved.");

        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }



    private int getIntInput() {
        while (true) {
            try {
                int val = Integer.parseInt(scanner.nextLine());
                return val;
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private double getDoubleInput() {
        while (true) {
            try {
                double val = Double.parseDouble(scanner.nextLine());
                return val;
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid salary: ");
            }
        }
    }
}

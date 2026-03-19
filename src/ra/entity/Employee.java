package ra.entity;
import java.util.Scanner;

public class Employee {
    private String empID;
    private String empName;
    private int age;
    private double salary;

    public Employee() {
    }

    public Employee(String empID, String empName, int age, double salary) {
        this.empID = empID;
        this.empName = empName;
        this.age = age;
        this.salary = salary;
    }

    public String getEmpID() {
        return empID;
    }

    public void setEmpID(String empID) {
        this.empID = empID;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }


    public void inputData(Scanner scanner) {
        this.empID = inputEmpId(scanner);
        this.empName = inputEmpName(scanner);
        this.age = inputAge(scanner);
        this.salary = Double.parseDouble(inputSalary(scanner));
    }

    public void displayData() {
        System.out.printf("| %-8s | %-15s | %-6s | %-15.2f |%n", empID, empName, age, salary);
    }

    private String inputEmpId(Scanner scanner) {
        while (true) {
            System.out.print("Nhập mã nhân viên (VD: NV001): ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.matches("NV\\d{3,}")) {
                return input;
            }
            System.err.println("Mã nhân viên không hợp lệ. Định dạng đúng: NV001, NV002,...");
        }
    }

    private String inputEmpName(Scanner scanner) {
        while (true) {
            System.out.print("Nhập tên nhân viên: ");
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.err.println("Tên nhân viên không được để trống.");
        }
    }

    private int inputAge(Scanner scanner) {
        while (true) {
            System.out.print("Nhập tuổi (>= 18): ");
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= 18) {
                    return value;
                }
                System.err.println("Tuổi phải từ 18 trở lên.");
            } catch (NumberFormatException e) {
                System.err.println("Tuổi phải là số nguyên hợp lệ.");
            }
        }
    }

    private String inputSalary(Scanner scanner) {
        while (true) {
            System.out.print("Nhập lương (>= 0): ");
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (value >= 0) {
                    return input;
                }
                System.err.println("Lương phải là số dương hoặc bằng 0.");
            } catch (NumberFormatException e) {
                System.err.println("Lương phải là số hợp lệ.");
            }
        }
    }
}

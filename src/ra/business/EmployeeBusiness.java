package ra.business;
import ra.entity.Employee;

import java.util.*;

public class EmployeeBusiness {
    private final List<Employee> employeeList;

    private static final EmployeeBusiness INSTANCE = new EmployeeBusiness();

    private EmployeeBusiness() {
        this.employeeList = new ArrayList<>();
    }

    public static EmployeeBusiness getInstance() {
        return INSTANCE;
    }

    // hiển thị dánh sách nhân viên
    public void displayEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("Chưa có nhân viên");
        }else {
            System.out.println("---------------------DANH SÁCH NHÂN VIÊN------------------");
            System.out.printf("| %-8s | %-15s | %-6s | %-15s |%n", "Mã NV", "Tên NV", "Tuổi", "Lương");
            System.out.println("----------------------------------------------------------");
            employeeList.forEach(Employee::displayData);
            System.out.println("----------------------------------------------------------");
        }

    }

    //  thêm nhân viên mới vào danh sách, nếu trùng id báo lỗi
    public void addEmployee(Employee employee) {
        Optional<Employee> existingEmployee = findEmpById(employee.getEmpID());
        if (existingEmployee.isPresent()) {
            System.err.println("Mã nhân viên đã tồn tại. Vui lòng nhập mã khác.");
            return;
        }
        employeeList.add(employee);
        System.out.println("Thêm nhân viên thành công.");
    }

    private Optional<Employee> findEmpById(String EmpId) {
        return employeeList.stream()
                .filter(Emp -> Emp.getEmpID().equalsIgnoreCase(EmpId))
                .findFirst();
    }
    // Cập nhật thông tin nhân viên, cho người dùng lựa chọn thông tin muốn cập nhật
    public void updateEmpById(Scanner scanner, String EmpId) {
        Optional<Employee> optionalEmployee = findEmpById(EmpId);
        if (optionalEmployee.isEmpty()) {
            System.err.println("Mã nhân viên không tồn tại trong hệ thống");
            return;
        }

        Employee employee = optionalEmployee.get();
        while (true) {
            System.out.println("\n----- CẬP NHẬT NHÂN VIÊN " + employee.getEmpID() + " -----");
            System.out.println("1. Cập nhật tên");
            System.out.println("2. Cập nhật tuổi");
            System.out.println("3. Cập nhật lương");
            System.out.println("4. Thoát cập nhật");
            System.out.print("Lựa chọn của bạn: ");

            int choice = readInt(scanner);
            switch (choice) {
                case 1:
                    System.out.print("Nhập tên mới: ");
                    String newName = scanner.nextLine().trim();
                    if (!newName.isEmpty()) {
                        employee.setEmpName(newName);
                        System.out.println("Cập nhật tên thành công.");
                    } else {
                        System.err.println("Tên không được để trống.");
                    }
                    break;
                case 2:
                    System.out.print("Nhập tuổi mới: ");
                    int newAge = readInt(scanner);
                    if (newAge >= 18) {
                        employee.setAge(newAge);
                        System.out.println("Cập nhật tuổi thành công.");
                    } else {
                        System.err.println("Tuổi phải từ 18 trở lên.");
                    }
                    break;
                case 3:
                    System.out.print("Nhập lương mới: ");
                    double newSalary = readDouble(scanner);
                    if (newSalary >= 0) {
                        employee.setSalary(newSalary);
                        System.out.println("Cập nhật lương thành công.");
                    } else {
                        System.err.println("Lương phải là số dương hoặc bằng 0.");
                    }
                    break;
                case 4:
                    System.out.println("Thoát");
                    return;
                default:
                    System.err.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        }
    }

    private double readDouble(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.err.print("Vui lòng nhập số nguyên hợp lệ: ");
            }
        }
    }

    private int readInt(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.err.print("Vui lòng nhập số nguyên hợp lệ: ");
            }
        }
    }

    // xóa nhân viên theo ID, nếu danh sách không đổi sau khi thực hiện xóa thì in ra lỗi
    public void deleteEmployeeById(String empId) {
        Optional<Employee> optionalEmployee = findEmpById(empId);
        if (optionalEmployee.isEmpty()) {
            System.err.println("Mã nhân viên không tồn tại trong hệ thống");
            return;
        }
        employeeList.remove(optionalEmployee.get());
        System.out.println("Xóa nhân viên thành công.");
    }

    // tìm kiếm theo tên
    public void searchByName(String keyword) {
        List<Employee> result = employeeList.stream()
                .filter(Emp -> Emp.getEmpName().toLowerCase().contains(keyword.toLowerCase()))
                .toList();

        if (result.isEmpty()) {
            System.err.println("Không tìm thấy người dùng phù hợp.");
        } else {
            // in ra kết quả tìm kiếm
            System.out.println("---------------------DANH SÁCH NHÂN VIÊN---------------------");
            System.out.printf("| %-8s | %-15s | %-6s | %-15s |%n", "Mã NV", "Tên NV", "Tuổi", "Lương");
            System.out.println("-------------------------------------------------------------");
            result.forEach(Employee::displayData);
            System.out.println("-------------------------------------------------------------");
            System.out.println("Tổng số kết quả: " + result.size());
        }
    }

    // sắp xếp theo mức lương giảm dần, trả về danh sách kết quả và hiển thị danh sách đó lên màn hình
    public void sortBySalary (){
        List<Employee> sortedEmployee = employeeList.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .toList();

        if (sortedEmployee.isEmpty()) {
            System.err.println("Danh sách người dùng đang rỗng.");
        }
        employeeList.clear();
        employeeList.addAll(sortedEmployee);
        System.out.println("Danh sách sau khi sắp xếp theo lương giảm dần:");
        System.out.println("-------------------------------------------------------------");
        System.out.printf("| %-8s | %-15s | %-6s | %-15s |%n", "Mã NV", "Tên NV", "Tuổi", "Lương");
        employeeList.forEach(Employee::displayData);
        System.out.println("-------------------------------------------------------------");
    }

    // Lọc: Lọc danh sách nhân viên có salary >= 15000000, để đưa vào danh sách nhân viên xuất sắc
    public void filterExcellentEmp() {
        List<Employee> ExcellentEmp = employeeList.stream()
                .filter(emp -> emp.getSalary() >= 15000000)
                .toList();

        if (ExcellentEmp.isEmpty()) {
            System.err.println("Không có nhân viên xuất sắc trong danh sách.");
        } else {
            System.out.println("---------------------DANH SÁCH NHÂN VIÊN XUẤT SẮC-----------------");
            System.out.printf("| %-8s | %-15s | %-6s | %-15s |%n", "Mã NV", "Tên NV", "Tuổi", "Lương");
            System.out.println("------------------------------------------------------------------");
            ExcellentEmp.forEach(Employee::displayData);
            System.out.println("------------------------------------------------------------------");

        }
    }
}

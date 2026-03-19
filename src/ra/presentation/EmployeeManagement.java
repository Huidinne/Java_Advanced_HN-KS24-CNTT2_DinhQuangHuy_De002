package ra.presentation;

import ra.business.EmployeeBusiness;
import ra.entity.Employee;

import java.util.Scanner;

public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeBusiness empBusiness = EmployeeBusiness.getInstance();

        while (true) {
            showMenu();
            System.out.print("Lựa chọn của bạn: ");
            int choice = readMenuChoice(scanner);

            switch (choice) {
                case 1:
                    empBusiness.displayEmployees();
                    break;
                case 2:
                    EmployeeManagement.addEmpsLoop(scanner, empBusiness);
                    break;
                case 3:
                    System.out.print("Nhập mã nhân viên cần cập nhật: ");
                    String updateId = scanner.nextLine().trim();
                    empBusiness.updateEmpById(scanner, updateId);
                    break;
                case 4:
                    System.out.print("Nhập mã nhân viên cần xóa: ");
                    String deleteId = scanner.nextLine().trim();
                    empBusiness.deleteEmployeeById(deleteId);
                    break;
                case 5:
                    System.out.print("Nhập tên nhân viên cần tìm: ");
                    String keyword = scanner.nextLine().trim();
                    empBusiness.searchByName(keyword);
                    break;
                case 6:
                    empBusiness.filterExcellentEmp();
                    break;
                case 7:
                    empBusiness.sortBySalary();
                    break;
                case 8:
                    System.out.println("Thoát chương trình.");
                    scanner.close();
                    return;
                default:
                    System.err.println("Lựa chọn không hợp lệ.Vui lòng chọn từ 1 đến 8.");
            }
        }
    }

    private static void addEmpsLoop(Scanner scanner,  EmployeeBusiness empBusiness) {
        while (true) {
            Employee newEmployee = new Employee();
            newEmployee.inputData(scanner);
            empBusiness.addEmployee(newEmployee);

            System.out.print("Bạn có muốn thêm tiếp không? (Y/N): ");
            String answer = scanner.nextLine().trim();
            if (!"Y".equalsIgnoreCase(answer)) {
                break;
            }
        }
    }
    private static int readMenuChoice(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.err.print("Lựa chọn phải là số nguyên. Nhập lại: ");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n********************* QUẢN LÝ NHÂN VIÊN*********************");
        System.out.println("1. Hiển thị danh sách toàn bộ nhân viên");
        System.out.println("2. Thêm mới nhân viên");
        System.out.println("3. Cập nhật thông tin nhân viên theo mã");
        System.out.println("4. Xóa nhân viên theo mã");
        System.out.println("5. Tìm kiếm nhân viên theo tên");
        System.out.println("6. Lọc danh sách nhân viên xuất sắc");
        System.out.println("7. Sắp xếp danh sách theo lương giảm dần");
        System.out.println("8. Thoát");
    }
}

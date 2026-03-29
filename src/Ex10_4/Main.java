package Ex10_4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        AttendanceManager manager = new AttendanceManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("\n===== MENU =====");
                System.out.println("1. Thêm sinh viên");
                System.out.println("2. Sửa sinh viên");
                System.out.println("3. Xóa sinh viên");
                System.out.println("4. Hiển thị");
                System.out.println("5. Thoát");
                System.out.print("Chọn: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Nhập tên: ");
                        String name = sc.nextLine();
                        manager.add(new Student(name));
                        break;

                    case 2:
                        manager.display();
                        System.out.print("Nhập index: ");
                        int updateIndex = Integer.parseInt(sc.nextLine());

                        System.out.print("Nhập tên mới: ");
                        String newName = sc.nextLine();

                        manager.update(updateIndex, new Student(newName));
                        break;

                    case 3:
                        manager.display();
                        System.out.print("Nhập index: ");
                        int deleteIndex = Integer.parseInt(sc.nextLine());

                        manager.delete(String.valueOf(deleteIndex));
                        break;

                    case 4:
                        manager.display();
                        break;

                    case 5:
                        System.out.println("Thoát!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Sai lựa chọn!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Lỗi nhập số!");
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }
}
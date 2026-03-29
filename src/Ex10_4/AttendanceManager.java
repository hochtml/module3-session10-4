package Ex10_4;

import java.util.ArrayList;
import java.util.List;

public class AttendanceManager extends ManageT {

    private List<Student> students = new ArrayList<>();

    @Override
    public void add(Student item) {
        students.add(item);
    }

    @Override
    public void update(int index, Student item) {
        if (index >= 0 && index < students.size()) {
            students.set(index, item);
        } else {
            System.out.println("Index không hợp lệ!");
        }
    }

    @Override
    public void delete(String email) {
        boolean found = false;

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getEmail().equals(email)) {
                students.remove(i);
                found = true;
                System.out.println("Đã xoá user có email: " + email);
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy email!");
        }
    }

    @Override
    public void display() {
        if (students.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }

        for (int i = 0; i < students.size(); i++) {
            System.out.println(i + " - " + students.get(i));
        }
    }
}
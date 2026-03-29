package Ex10_4;

public class Student {
    private int id;
    private String name;
    private String email;

    public Student() {
    }

    public Student(String name) {
        this.name = name;
    }

    public Student(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    @Override
    public String toString() {
        return "Mã sinh viên : " + id + " Tên Sinh Viên :" + name + "Email :" +email;
    }
}

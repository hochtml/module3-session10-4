package Ex10_4;

public abstract class ManageT {
    public abstract void add(Student item);

    public abstract void update(int index, Student item);

    public abstract void delete(String email);

    public abstract void display();

    public interface Manage<T> {
        void add(T item);
        void update(int index, T item);
        void delete(int index);
        void display();
    }
}

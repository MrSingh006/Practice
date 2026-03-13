package DeepAndShallowCopy.shallow;

import java.util.ArrayList;
import java.util.List;

public class Student implements Cloneable{
    private int id;
    private String name;
    private List<String> subjects = new ArrayList<>();;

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

    public List<String> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<String> subjects) {
        this.subjects = subjects;
    }

    public Student(int id, String name, List<String> subjects) {
        this.id = id;
        this.name = name;
        this.subjects = subjects;
    }
    public Student() {
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", subjects=" + subjects +
                '}';
    }

    public List<String> allSubjects()
    {
        // subjects = new ArrayList<>();
        subjects.add("maths");
        subjects.add("science");
        subjects.add("computer");
        return subjects;
    }

    @Override
    public Student clone() {
        try {
            Student clone = (Student) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}

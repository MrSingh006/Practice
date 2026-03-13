package DeepAndShallowCopy.shallow;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        Student student = new Student();
        student.setId(1);
        student.setName("Kelly");
        student.setSubjects(student.allSubjects());
        System.out.println(student+ "its hash code : "+student.hashCode());

        Student student1 = student.clone();
        student1.setId(2);
        student1.setName("John");
        String remove = student1.allSubjects().remove(1);
        System.out.println("remove "+ remove);
        System.out.println(student1+ "its hash code : "+student1.hashCode());

        System.out.println(student+ "its hash code : "+student.hashCode());
    }
}

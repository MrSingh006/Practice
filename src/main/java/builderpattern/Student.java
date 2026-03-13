package builderpattern;

import java.util.List;

public class Student {

    /*We have a class Student that have many fields out of these fields only "rollNo" is mandatory
    rest all are optional. Now if we want to make student class object we need to give value to each and
    every field whether we need it or not*/
    int rollNo;
    int age;
    String name;
    String fatherName;
    String motherName;
    List<String> subjects;

    public Student(StudentBuilder builder) {
        this.motherName = builder.motherName;
        this.rollNo = builder.rollNo;
        this.age = builder.age;
        this.name = builder.name;
        this.fatherName = builder.fatherName;
        this.subjects = builder.subjects;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNo=" + rollNo +
                ", age=" + age +
                ", name='" + name + '\'' +
                ", fatherName='" + fatherName + '\'' +
                ", motherName='" + motherName + '\'' +
                ", subjects=" + subjects +
                '}';
    }
}

package builderpattern;

public class Client {

    static StudentBuilder studentBuilder = new StudentBuilder() {
        @Override
        public StudentBuilder setSubjects() {
            return null;
        }
    };
    public static void main(String[] args) {
        Director directorObj1 = new Director(new EngineeringStudentBuilder());
        Director directorObj2 = new Director(new MBAStudentBuilder());

        Student engineeringStudent = directorObj1.createStudent();
        Student mbaStudent = directorObj2.createStudent();

        System.out.println(engineeringStudent.toString());
        System.out.println(mbaStudent.toString());

        Student student  = studentBuilder.setRollNo(2).setAge(10).build();
        System.out.println(student);
    }
}

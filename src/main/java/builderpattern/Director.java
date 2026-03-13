package builderpattern;

public class Director {
    StudentBuilder studentBuilder;

    public Director(StudentBuilder studentBuilder)
    {
        this.studentBuilder = studentBuilder;
    }

    public Student createStudent()
    {
        if(studentBuilder instanceof EngineeringStudentBuilder)
        {
            return createEngineeringStudent();
        }
        else if (studentBuilder instanceof MBAStudentBuilder)
        {
            return createMBAStudent();
        }
        return null;
    }

    private Student createEngineeringStudent() {
        return studentBuilder.setRollNo(1).setAge(25).setName("Paurav").setSubjects().build();
    }

    private Student createMBAStudent() {
        return studentBuilder.setRollNo(2).setAge(26).setName("Anuj")
                .setFatherName("FatherName").setMotherName("MotherName").setSubjects().build();
    }
}

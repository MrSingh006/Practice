package designpattern.singelton;

public class Driver {
    public static void main(String[] args) {
        Employee employee1 = Employee.getEmployee();
        Employee employee2 = Employee.getEmployee();
        System.out.println(employee1.hashCode());
        System.out.println(employee2.hashCode());
    }
}

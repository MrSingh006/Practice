package designpattern.prototype;

public class Driver {
    public static void main(String[] args) throws InterruptedException {
        Employee employee = new Employee();
        employee.setId(1);
        employee.setName("John");
        System.out.println(employee+" Its hashcode : "+employee.hashCode());

        Employee employee1 = new Employee();
        employee1.setId(2);
        employee1.setName("Ken");
        System.out.println(employee1+" Its hashcode : "+employee1.hashCode());

        Employee employee2 = employee.clone();
        employee2.setId(3);
        employee2.setName("Ruby");
        System.out.println(employee2+" Its hashcode : "+employee2.hashCode());


    }
}

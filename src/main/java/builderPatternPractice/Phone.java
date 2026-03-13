package builderPatternPractice;

public class Phone {

    private String os;
    private int ramSize;
    private int batterySize;
    private String processor;

    public Phone(String os, int ramSize, int batterySize, String processor)
    {
        super();
        this.os = os;
        this.ramSize = ramSize;
        this.batterySize = batterySize;
        this.processor = processor;
    }

    // this static method is so that we do not have to write "new" keyword in shop class
    public static PhoneBuilder phoneBuilder()
    {
        return new PhoneBuilder();
    }

    @Override
    public String toString() {
        return "Phone{" +
                "os='" + os + '\'' +
                ", ramSize=" + ramSize +
                ", batterySize=" + batterySize +
                ", processor='" + processor + '\'' +
                '}';
    }
}

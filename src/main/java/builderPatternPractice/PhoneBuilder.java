package builderPatternPractice;

public class PhoneBuilder {

    private String os;
    private int ramSize;
    private int batterySize;
    private String processor;

    public PhoneBuilder setOs(String os)
    {
        this.os = os;
        return this;
    }
    public PhoneBuilder setRamSize(int ramSize)
    {
        this.ramSize = ramSize;
        return this;
    }
    public PhoneBuilder setBatterySize(int batterySize)
    {
        this.batterySize = batterySize;
        return this;
    }
    public PhoneBuilder setProcessor(String processor)
    {
        this.processor = processor;
        return this;
    }

    public Phone build()
    {
        return new Phone(os,ramSize,batterySize,processor);
    }
}

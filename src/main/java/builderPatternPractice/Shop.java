package builderPatternPractice;

public class Shop {
    public static void main(String[] args) {

        // normal type: mandatory to write all parameters
        Phone p = new Phone("Android",8,5000,"Qualcomm");
        System.out.println(p);

        //builder type
        Phone p1 = new PhoneBuilder().setOs("Linux").setRamSize(12).build();
        System.out.println(p1);

        //builder type with static method inside phone class
        Phone p2  = Phone.phoneBuilder().setOs("IOS").setRamSize(16).build();
        System.out.println(p2);

    }
}

abstract class SmartDevice {
    private String deviceName;
    private boolean isOn;

    SmartDevice(String name){
        this.deviceName = name;
        this.isOn = false;
        System.out.println("parent class constructor called");
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void turnOn() {
        isOn = true;
        System.out.println(deviceName + " is now On");
    }

    abstract void operate();
}

class CeilingFan extends SmartDevice {
    CeilingFan (String name){
        super(name);
    }

    @Override
    void operate() {
        System.out.println(getDeviceName() + " is turned on");
    }
}

class SmartLight extends SmartDevice {
    SmartLight (String name){
        super(name);
    }

    @Override
    void operate() {
        System.out.println(getDeviceName() + " is glowing on");
    }
}

public class fourOOP {
    public static void main(String[] args) {
       SmartDevice fan = new CeilingFan("Havells Fan"); 
       SmartDevice light = new SmartLight("Philips light"); 

       fan.turnOn();
       fan.operate();

       System.out.println("--------------");

       light.turnOn();
       light.operate();
    }
}

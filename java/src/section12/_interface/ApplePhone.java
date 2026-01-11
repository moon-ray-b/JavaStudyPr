package section12._interface;

public class ApplePhone implements Phone {

  int batteryCapcity = 40;
  boolean isOn = false;

  // 인터페이스의 메서드는 접근 제한자가 무조건 public이기 때문에 오버라이딩할 때 public를 반드시 붙여야 함
  @Override
  public void powerOn() {
    if (batteryCapcity > 30) {
      System.out.println("Power On!");
      isOn = true;
    } else {
      System.out.println("Low Battery...");
    }
  }

  @Override
  public void powerOff() {
    System.out.println("Power Off!");
    isOn = false;
  }

  @Override
  public boolean isOn() {
    if (isOn) {
      return true;
    } else {
      return false;
    }
  }

  @Override
  public void watchUtube() {
    if (batteryCapcity > 10) {
      System.out.println("--- watching Utube ---");
      batteryCapcity -= 10;
      System.out.println("battery is..." + batteryCapcity);
    } else {
      System.out.println("Low battery...");
      powerOff();
    }
  }

  @Override
  public void charge() {
    if (batteryCapcity < MAX_BATTERY_CAPACITY) {
      // if (batteryCapcity < 100) {
      System.out.println("--- charging ---");
      batteryCapcity += 5;
      System.out.println("Charged... " + batteryCapcity);
    } else {
      System.out.println("You don't have to charge...");
      System.out.println("It's enough..." + batteryCapcity);
    }
  }
}

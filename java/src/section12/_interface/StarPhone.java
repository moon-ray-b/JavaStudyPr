package section12._interface;

public class StarPhone implements Phone {

  int batteryCapcity = 40;
  boolean isOn = false;

  @Override
  public void powerOn() {
    if (batteryCapcity > 30) {
      System.out.println("폰이 켜졌습니다!");
      isOn = true;
    } else {
      System.out.println("배터리가 부족합니다...");
    }
  }

  @Override
  public void powerOff() {
    System.out.println("폰이 꺼졌습니다!");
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
      System.out.println("--- U튜브 시청 중 ---");
      batteryCapcity -= 10;
      System.out.println("잔여 배터리..." + batteryCapcity);
    } else {
      System.out.println("배터리가 부족합니다...");
      powerOff();
    }
  }

  // @Override
  public void charge() {
    if (batteryCapcity < MAX_BATTERY_CAPACITY) {
      System.out.println("--- 충전 중 ---");
      batteryCapcity += 5;
      System.out.println("잔여 배터리... " + batteryCapcity);
    } else {
      System.out.println("충전할 필요가 없습니다...");
      System.out.println("잔여 배터리..." + batteryCapcity);
    }
  }
}

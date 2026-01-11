package section12.multi_extends;

interface Microphone {
  void sing();
}

interface Speaker {
  void music();
}

// 인터페이스 다중 상속
interface BluetoothMIC extends Microphone, Speaker {

}

class TJmic implements BluetoothMIC {
  @Override
  public void sing() {
    System.out.println("마이크에 대고 노래를 부릅니다.");
  }

  @Override
  public void music() {
    System.out.println("마이크에 장착된 스피커로 반주가 나옵니다.");
  }
}

public class Ex12_23 {
  public static void main(String[] args) {
    BluetoothMIC bluetoothMIC = new TJmic();
    bluetoothMIC.sing();
    bluetoothMIC.music();

    TJmic tjmic = new TJmic();
    tjmic.sing();
    tjmic.music();
  }
}

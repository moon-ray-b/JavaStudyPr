package section12.multi_interface;

interface Microphone {
  void sing();
}

interface Speaker {
  void music();
}

// 인터페이스 다중 구현 가능
class BluetoothMIC implements Microphone, Speaker {
  @Override
  public void sing() {
    System.out.println("마이크에 대고 노래를 부릅니다.");
  }

  @Override
  public void music() {
    System.out.println("마이크에 장착된 스피커로 반주가 나옵니다.");
  }
}

public class Ex12_18 {
  public static void main(String[] args) {
    // Microphone microphone = new Microphone(); // 인터페이스는 객체 생성 불가
    BluetoothMIC bluetoothMIC = new BluetoothMIC();
    bluetoothMIC.sing();
    bluetoothMIC.music();

    Microphone microphone = new BluetoothMIC();
    microphone.sing();
    // microphone.music(); // 사용 불가!

    Speaker speaker = new BluetoothMIC();
    // speaker.sing(); // 사용 불가!
    speaker.music();

  }
}

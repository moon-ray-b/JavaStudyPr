package section10;

public class Bus extends Car {
  int peopleNum;

  Bus(int peopleNum) {
    this.peopleNum = peopleNum;
  }

  void takePerson() {
    System.out.println("승객이 버스에 탑니다.");
    peopleNum++;
    System.out.println("승객: " + peopleNum + "명");
  }
}

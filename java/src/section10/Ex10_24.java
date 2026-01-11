package section10;

public class Ex10_24 {
  public static void main(String[] args) {
    Bus bus = new Bus(0);
    bus.takePerson();
    bus.ride();

    SchoolBus schoolBus = new SchoolBus(0);
    schoolBus.takePerson();
    schoolBus.ride();

  }
}

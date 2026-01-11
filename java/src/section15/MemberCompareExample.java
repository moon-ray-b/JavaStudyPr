package section15;

import java.util.HashSet;

public class MemberCompareExample {
  public static void main(String[] args) {
    Member mem1 = new Member();
    Member mem2 = new Member();
    Member mem3 = new Member();

    // System.out.println(mem1);
    // System.out.println(mem2);

    mem1.setMemberId(1);
    mem2.setMemberId(1);
    mem3.setMemberId(1);

    mem1.setMemName("김일남");
    mem2.setMemName("김일남");
    mem3.setMemName("김일남");

    // Member 클래스에서 hashCode() 메서드를 오버라이딩하여 논리적 해시 코드를 1로 변경함
    System.out.println(mem1.hashCode()); // 746292446 -> 1
    System.out.println(mem2.hashCode()); // 1072591677 -> 1
    System.out.println(mem3.hashCode()); // 1523554304 -> 1

    // HashSet은 데이터, 객체의 중복을 허용하지 않음!
    HashSet<Member> list = new HashSet<>();
    list.add(mem1);
    list.add(mem2);
    list.add(mem3);

    System.out.println(list.size());
  }
}

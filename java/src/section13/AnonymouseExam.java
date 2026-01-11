package section13;

interface ButtonClickListener {
  void click();
}

public class AnonymouseExam {
  class Button {
    private ButtonClickListener listener;

    void setButtonListner(ButtonClickListener listener) {
      this.listener = listener;
    }

    void click() {
      if (listener != null) {
        listener.click();
      }
    }
  }

  public static void main(String[] args) {
    AnonymouseExam exam = new AnonymouseExam();
    AnonymouseExam.Button button = exam.new Button();

    // 인터페이스는 객체를 생성할 수 없지만 익명 클래스를 이용해 객체 생성 가능
    button.setButtonListner(new ButtonClickListener() {
      @Override
      public void click() {
        System.out.println("버튼 클릭함!");
      }
    });

    button.click();
  }
}

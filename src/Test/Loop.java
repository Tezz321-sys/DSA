package Test;

public class Loop {
    public static void main(String[] args) {
      for (int i = 0; i < 5; i++)
      {
        for (int j = 0; j < 5-1-i; j++) {
          System.out.println(j);

        }
        System.out.println();

      }
    }
}

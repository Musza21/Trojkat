import java.util.Scanner;

public class Main{
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Podaj dlugosc boku: ");
    int dlugosc = scanner.nextInt();
    for (int i = 0; i < dlugosc; i++) {
      for (int j = 0; j <= i; j++) {
        System.out.print("+");
      }
      System.out.print("\n");
    }

    scanner.close();
  }
}
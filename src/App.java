import java.util.InputMismatchException;
import java.util.Scanner;

public class App {

  public static void main(String[] args) throws Exception {

    System.out.println(
        "Deta är en miniräknare! Du väljer ett räkne sätt och sedan skriver du in två tal som sedan exikveras.");

    while (true) {
      Scanner Input = new Scanner(System.in);
      int Räknesätt = VäljRäkneMetod();
      System.out.print("Ange tal 1: ");
      double Tal1 = InputNumber();
      System.out.print("Ange tal 2: ");
      double Tal2 = InputNumber();

      switch (Räknesätt) {
        case 1:
          Adition(Tal1, Tal2);
          break;
        case 2:
          Subtraktion(Tal1, Tal2);
          break;
        case 3:
          Multiplikation(Tal1, Tal2);
          break;
        case 4:
          Divition(Tal1, Tal2);
          break;

        default:
      }

      System.out.println("Tryck på någon knapp för att fortsätta..");
      Input.nextLine();
    }

  }

  static int VäljRäkneMetod() {
    Scanner Input = new Scanner(System.in);
    boolean Klarat = false;
    int Output = 0;
    System.out.println("Välj räkne sätt: \n1. Adition\n2. Subtraktion\n3. Multiplikation\n4. Divition");
    while (!Klarat && Output < 1 || Output > 4) {
      System.out.print("Ange Val: ");
      try {
        Output = Input.nextInt();
        Klarat = true;
        if (Output < 1 || Output > 4) {
          System.out.println("Välj en av metoderna från 1-4");
          Klarat = false;
        }
      } catch (InputMismatchException e) {
        System.out.println("Skriv bara in sifror.");
        Klarat = false;
        if (Input.hasNext())
          Input.nextLine();
      }
    }
    Klarat = false;
  
    return Output;
  }

  static double InputNumber() {
    Scanner Input = new Scanner(System.in);
    boolean Klarat = false;
    int Output = 0;

    while (!Klarat) {
      try {
        Output = Input.nextInt();
        Klarat = true;
        if (Output <= 0) {
          System.out.println("Skriv järna ett tal som är större än noll.");
          Klarat = false;
          System.out.print("Ange tal: ");
          if (Input.hasNext())
          Input.nextLine();
        }
      } catch (InputMismatchException e) {
        System.out.println("Skriv bara in sifror.");
        Klarat = false;
        if (Input.hasNext())
          Input.nextLine();
        System.out.print("Ange tal: ");
      }
    }
    Klarat = false;

    return Output;
  }

  static void Adition(double Tal1, double Tal2) {
    double Summa = Tal1 + Tal2;
    System.out.println(Tal1 + " + " + Tal2 + " = " + Summa);
  }

  static void Subtraktion(double Tal1, double Tal2) {
    double Summa = Tal1 - Tal2;
    System.out.println(Tal1 + " - " + Tal2 + " = " + Summa);
  }

  static void Multiplikation(double Tal1, double Tal2) {
    double Summa = Tal1 * Tal2;
    System.out.println(Tal1 + " * " + Tal2 + " = " + Summa);
  }

  static void Divition(double Tal1, double Tal2) {
    double Summa = Tal1 / Tal2;
    System.out.println(Tal1 + " / " + Tal2 + " = " + Summa);
  }

}

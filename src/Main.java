import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      double temp;
      double newTemp;
      String unit;
        System.out.println("Enter the temperature :");
        temp = in.nextDouble();
        System.out.println("Enter the unit in celsius or Fahrenheit (C or F) :");
        unit = in.next().toUpperCase();
        newTemp = (unit.equals("C") ? (temp-32)* 5 / 9: (temp * 5 / 9) + 32);
        System.out.println("The new Temperature is : " +newTemp +"°" + unit);
        System.out.printf("%.1f°%s", newTemp, unit);
        in.close();
        
    }
}
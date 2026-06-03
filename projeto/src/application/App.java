package application;
import java.util.Locale;
import java.util.Scanner;
import entities.Rectangle;

public class App {
    public static void main(String[] args) throws Exception {
        
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        Rectangle rectangle = new Rectangle();

        System.out.println("Enter rectangle width and height: ");
        rectangle.largura = sc.nextDouble();
        rectangle.altura = sc.nextDouble();

        System.out.print("\nArea : ");
        System.out.println(rectangle);

        
        sc.close();
    }
}

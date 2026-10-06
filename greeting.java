import java.util.Scanner;

public class greeting  {
    public static void main(String[] args) {  

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = sc.next();
        sc.close();
        System.out.println("Hello, " + name + "!");
    }
}
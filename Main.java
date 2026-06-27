
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = sc.next();
        System.out.println("Enter age: ");
        int age = sc.nextInt();
        if (age > 10) {
            System.out.println("Your name is " + name + "and your age is" + age);
        } else if (age < 0) {
            System.out.println("Age cannot be negative");
        } else {
            System.out.println("Age cannot less than 10");

        }

    }

}

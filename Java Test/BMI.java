import java.util.Scanner;

public class BMI {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to BMI Program");

        System.out.println("Enter your height in meters:");
        double height = input.nextDouble();

        System.out.println("Enter your weight in kg:");
        double weight = input.nextDouble();

        Person person = new Person(height, weight);

        System.out.println(person.calculateBMI());
        System.out.println(person.getHealthStatus());
        input.close(); // عشان تحل warning بتاع resource leak
    }
}
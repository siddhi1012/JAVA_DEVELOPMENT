import java.util.Scanner;

public class Circle {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radius :");
        double radius = sc.nextDouble();

        double diameter = 2 * radius;
        double circumferance = 2*Math.PI*radius;
        double area = Math.PI*radius*radius;

        System.out.println("diameter:"+diameter);
        System.out.println("Circumferance:"+circumferance);
        System.out.println("Area:"+area);
    }
}

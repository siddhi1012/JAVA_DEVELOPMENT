import java.util.*;
public class Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.println("Enter first angle");
        int f = sc.nextInt();

        System.out.println("Enter Second angle");
        int s = sc.nextInt();

        int t = 180 -(f + s);
        System.out.println("Third Angle is:"+t);

    }
    
}

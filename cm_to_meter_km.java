import java.util.*; 
public class cm_to_meter_km {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter length in cm");
        int cm = sc.nextInt();

        int meter = cm / 100;
        int km = cm / 100000;

        System.out.println("Length in meter:"+ meter);
        System.out.println("Length in Kilometer:"+km);
    }
     
}


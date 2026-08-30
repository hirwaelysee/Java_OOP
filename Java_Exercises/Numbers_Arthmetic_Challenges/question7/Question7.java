/*
Convert days into years, months, and days (assume 365 days/year, 30 days/month).
*/

package Numbers_Arthmetic_Challenges.question7;
import java.util.Scanner;

class Converter{
    private final int days;

    public Converter(int days)
    {
        this.days = days;
    }

    public void getDays()
    {
        int years =  Math.floorDiv(this.days,365);
        int months = Math.floorDiv(Math.floorMod(this.days,365),30);
        int days = Math.floorMod(Math.floorMod(this.days,365),30);

        System.out.println(years == 0
                ?"Number of years are: 0"
                :"Number of years are: "+ years
        );
        System.out.println(months == 0
                ?"Number of months are: 0"
                :"Number of months are: "+ months
        );
        System.out.println(days == 0
                ?"Number of days are: 0"
                :"Number of days are: "+ days
        );
    }
}


public class Question7 {
    public static void main(String[] args) {
        //creation of objects
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number of days you want to convert: ");
        int days  = input.nextInt();

        Converter converter = new Converter(days);
        converter.getDays();
    }
}
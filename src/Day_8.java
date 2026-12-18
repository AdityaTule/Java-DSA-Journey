import java.sql.SQLOutput;
import java.util.Locale;

public class Day_8 {
    static void main() {
     String name = "Aditya";
        int value = name.length();
//        System.out.println(value);
//        String lstring = name.toLowerCase();
//        System.out.println(lstring);
//
//        String adii = name.toUpperCase();
//        System.out.println(adii);
//
//      String nonTrimmedString = "     Aditya  ";
//        System.out.println(nonTrimmedString);
//
//        String trimmedString = nonTrimmedString.trim();
//        System.out.println(nonTrimmedString.trim());
        System.out.println(name.substring(1));
        System.out.println(name.substring(1,5));

        System.out.println(name.replace('a','e'));
        System.out.println(name.replace("Adi","Aad"));
    }
}

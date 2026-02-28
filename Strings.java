import java.util.*;
public class Strings{
    public static void main(String []args)
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter  str value:");
        String t=sc.nextLine();
        System.out.println("Length: "+t.length());
        System.out.println("UpperCase: "+t.toUpperCase());
        System.out.println("LowerCase:"+t.toLowerCase());
        System.out.println("CharAt:"+t.charAt(3));
        System.out.println("equalsIgnoreCase:"+t.equalsIgnoreCase("tommy"));
        
    }
}

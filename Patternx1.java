/*
    rtsp: Right Triangle Star Pattern
          *
          * *
          * * *
          * * * *
          * * * * *
*/
import java.util.*;
public class Patternx1
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        int n;
        System.out.println("Enter the size n: ");
        n=in.nextInt();
        rtsp(n);
    }
    public static void rtsp(int n)
    {
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<=i;j++)
                System.out.print("*"+" ");
            System.out.println();
        }
    }
}
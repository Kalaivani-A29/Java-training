import java.util.*;
public class unitdi
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int sum;
        while(num>0)
        {
            sum=0;
            while(num>0)
            {
            int un=num%10;
            sum=sum+un;
            num=num/10;
            }
        if(sum>9)
        {
            num=sum;
        }
        }
        System.out.println(sum);
    }
}

import java.util.*;
public class sumrec
{
    static int sum=0;
    static void recsum(int n,int m)
    {
        if(m==0)
        {
            System.out.println(sum);
            return;
        }
        sum=0;
        for(int i=n;i>0;i--)
        {
            sum+=i;
        }
        recsum(sum,m-1);
    }

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        recsum(n,m);
    }
}
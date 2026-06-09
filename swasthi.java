import java.util.*; 
public class swasthi
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length");
        int a=sc.nextInt();
        for (int i=0;i<a;i++)
        {
            for(int j=0;j<a;j++)
            {
                if(i==a/2 || j==a/2 || (i==0 && j==0) ||(i==a-1 && j==a-1) || (i==0 && j==a-1) || (i==a-1 && j==0)|| (j==0 && i<a/2) || (j==a-1 && i>a/2) || (i==0 && j>a/2) || (i==a-1 && j<a/2)    )
                {
                    System.out.print("Dhivya ");
                }
                else
                {
                    System.out.print("       ");
                }
            }
            System.out.println();
        }
    }
}
import java.util.*; 
public class amst
{
    public static void main(String[] args)
    {
        for(int i=100;i<=999;i++)
        {
            int sum=0;
            int temp=i;
            while(temp!=0)
            {
                int un=temp%10;
                int cub=un*un*un;
                sum=sum+cub;
                temp=temp/10;
            }
            if(i==sum)
               System.out.print(sum+" ");
            
        }
    }
}
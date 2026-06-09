import java.util.*; 
public class max1
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter matrix length");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int arr[][]=new int[a][b];
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                arr[i][j]=sc.nextInt();
            }
        }
        int max=0,maxi=0,count=0;
        for(int i=0;i<arr.length;i++)
        {
            count=0;
            for(int j=0;j<arr[i].length;j++)
            {
                if(arr[i][j]==1)
                {
                    count++;
                }
            }
            if(count>max)
            {
                max=count;
                maxi=i+1;
            }
        }
        System.out.println("Maximum: "+maxi);
        System.out.println(max);

    }
}
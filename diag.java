import java.util.*; 
public class diag
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter matrix length");
        int a=sc.nextInt();
        int arr[][]=new int[a][a];
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                arr[i][j]=sc.nextInt();
            }
        }
        boolean isdiag=true;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if((i!=j) && (arr[i][j]!=0))
                {
                    isdiag=false;
                }
            }
        }
        if(isdiag)
        {
            System.out.print("Diaginal matrix");
        }
        else
        {
            System.out.print("Not a Diaginal matrix");
        }
    }
}
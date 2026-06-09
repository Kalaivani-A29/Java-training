import java.util.*; 
public class recur{ 
    static int sum;
    static void rec(int arr[],int n)
    {
        if(n<0)
        {
            System.out.print(sum+" ");
            return;
        }
        sum=sum+arr[n];
        rec(arr,n-1);
    }
    public static void main(String[] args)
    { 
        Scanner sc = new Scanner(System.in); 
        intn=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        rec(arr,n-1);
    }
}
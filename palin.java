import java.util.*; 
public class palin { 
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
        int arr[]={1,2,3,5,4,2,1};
        int len=arr.length;
        int st=0,en=len-1;
        boolean pal=true;
        while(st<en)
        {
            if(arr[st]!=arr[en])
            {
                pal=false;
                break;
            }
            st++;
            en--;
        }
        System.out.println(pal);
    } 
}

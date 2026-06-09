import java.util.*; 
public class vowel
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string");
        String s=sc.nextLine();
        String vow ="aeiouAEIOU";
        
        for(int i=0;i<s.length();i++)
        {   
            char c=s.charAt(i);
            if(vow.contains(c+""))
            {
                s=s.replace(c+"","");
            }
        }
        System.out.println(s);
    }
}
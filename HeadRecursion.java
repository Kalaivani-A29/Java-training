	public class HeadRecursion 
	{ 
		static void rec(int n) 
		{ 
		if (n == 0) 
		return; 
			rec(n - 1); 
			System.out.print(n + " "); 
		} 
		public static void main(String[] args) { 
			rec(4); 
		}
	}
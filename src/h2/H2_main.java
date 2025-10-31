package h2;

public class H2_main {
 public static void main(String[] args) {
	 int i = 7, j = 12, k = 17; 
	   int max = Math.min(i, Math.min (j,k)); 
	   int min = Math.max(i, Math.max (j,k)); 
System.out.println ("Maximum:" + min);
System.out.println ("Minimum:" + max);  
}
} 
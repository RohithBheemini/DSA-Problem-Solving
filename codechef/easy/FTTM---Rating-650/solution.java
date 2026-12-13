import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		boolean flag=false;
		Scanner sc = new Scanner(System.in);
		String S=sc.nextLine();
		String T=sc.nextLine();
		for(int i=0;i<=S.length()-T.length();i++){
		    if(S.substring(i,i+T.length()).equals(T)){
		        flag=true;
		        break;
		    }
		}
		if(flag==true) System.out.println("YES");
		else System.out.println("NO");

	}
}

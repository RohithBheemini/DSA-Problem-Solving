# FAVOURITENUM - Rating 420

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T17:26:04.092Z  

```cpp
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
		int num=sc.nextInt();
		int sum=0;
		while(num>0){
		    int n=num%10;
		    sum+=n;
		    n/=10;
		}
		System.out.println(sum);
		}

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/FAVOURITENUM)
 public static String findLargestOddSubstring(String num) {
     //write your code here...
     int l=0;
     int r=0;
     boolean flag=false;
     if(num.length()==0) return "-1";
     while(r<num.length()){
         if((num.charAt(r)-'0')%2!=0){
             l=r;
             flag=true;
         }
         r++;
     }
     if(flag==false) return "-1";
     return num.substring(0,l+1);
 }
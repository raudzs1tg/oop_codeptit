import java.util.Scanner;
public class J03039{
    public static String trimZero(String s){
        int i=0;
        while (i<s.length()-1 && s.charAt(i)=='0') {
            i++;
        }
        return s.substring(i);   
    }
    public static int compare(String a,String b){
        a=trimZero(a);
        b=trimZero(b);
        if (a.length()!=b.length()){
            return a.length()>b.length() ? 1 : -1;
        }
        int cmp=a.compareTo(b);
        if(cmp>0) return 1;
        if(cmp<0) return -1;
        return 0;
    }
    public static String subtract(String a,String b){
        a=trimZero(a);
        b=trimZero(b);
        StringBuilder res=new StringBuilder();
        int i=a.length()-1;
        int j=b.length()-1;
        int borrow=0;

        while(i>=0){
            int digitA=a.charAt(i)-'0';
            int digitB=(j>=0)?(b.charAt(j)-'0'):0;
            int sub=digitA-digitB-borrow;
            if(sub<0){
                sub+=10;
                borrow=1;
            }else{
                borrow=0;
            }
            res.append(sub);
            i--;
            j--;
        }
        return trimZero(res.reverse().toString());
    }
    public static boolean isDivisible(String a,String b){
        String rem="0";
        for (int i=0;i<a.length();i++){
            rem=trimZero(rem+a.charAt(i));
            while(compare(rem,b)>=0){
                rem=subtract(rem,b);
            }
        }
        return rem.equals("0");
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        if (sc.hasNextInt()){
            int t=sc.nextInt();
            while(t-- >0){
                String a=trimZero(sc.next());
                String b=trimZero(sc.next());
                if(compare(a,b)<0){
                    String temp=a;
                    a=b;
                    b=temp;
                }
                if (isDivisible(a, b)){
                    System.out.println("YES");
                }else{
                    System.out.println("NO");
                }

            }
        }
        sc.close();
    }
}
import java.util.*;
public class Main3 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            long n=sc.nextLong();
            if (n==0){
                System.out.println("Impossible");
                continue;                
            }
            Set<Character>set=new HashSet<>();
            long k=0;
            while(set.size()<10){
                k+=n;
                for(char c:String.valueOf(k).toCharArray()){
                    set.add(c);
                }
            }
            System.out.println(k);
        }
    }
}

import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();
        while(sc.hasNextLine()){
            sb.append(sc.nextLine()).append(".");}
        String[] sentences=sb.toString().split("[.?!]");
        for (String s:sentences){
            s=s.trim();
            boolean isValid=false;
            for (int i=0;i<s.length();i++){
                if(Character.isLetterOrDigit(s.charAt(i))){
                    isValid=true;
                    break;
                }
            }
            if (isValid){
                String[] words=s.split("\\s+");
                String normalized=String.join(" ",words).toLowerCase();
                System.out.println(Character.toUpperCase(normalized.charAt(0))+normalized.substring(1));
            }
        }
        sc.close();
    }
}
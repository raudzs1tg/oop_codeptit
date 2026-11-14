import java.util.*;
class CuaRo{
    String ma="", ten, donVi;
    int phut;
    long vanToc;
    CuaRo(String ten,String donVi,String gio){
        this.ten=ten;
        this.donVi=donVi;
        for (String w:(donVi+" "+ten).split("\\s+")){
            ma+=w.charAt(0);
        }
        String[]t=gio.split(":");
        phut=Integer.parseInt(t[0])*60+Integer.parseInt(t[1])-360;
        vanToc=Math.round(120.0*60 / phut);
    }
}

public class Main2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=Integer.parseInt(sc.nextLine());
        CuaRo[] ds=new CuaRo[n];
        for (int i=0;i<n;i++){
            ds[i]=new CuaRo(sc.nextLine(),sc.nextLine(),sc.nextLine());
        }
        Arrays.sort(ds,(a,b)->a.phut-b.phut);
        for (CuaRo c:ds){
            System.out.println(c.ma+" "+c.ten+" "+c.donVi+" "+c.vanToc+" Km/h");
        }
    }
}

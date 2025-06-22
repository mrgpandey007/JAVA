package Fuction;
public class SringPie
{
    public static void main(String[] args) {
        String p="abababaa";
        int[] pie=new int[p.length()];
        pie[1]=0;
        int k=0;
        for(int q=2;q<=p.length();q++)
        {
            while (k>0 && p.charAt(k+1)!=p.charAt(q))
            {
                k=pie[k];
                if (p.charAt(k+1)==p.charAt(q)) {
                    k++;
                }
                pie[q]=k;
                System.out.println("hell");
            }
            
        }
        
        System.out.println(pie);
    }
}

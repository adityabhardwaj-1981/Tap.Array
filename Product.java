import java.util.*;
public class Product {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ar []= new int[n];
        for(int i = 0; i<ar.length;i++){
            ar[i]= sc.nextInt();
        }
        int P = 1;
        for(int i = 0; i<ar.length;i++){
            P = P * ar[i];

        }
        System.out.println(P);
    
}}

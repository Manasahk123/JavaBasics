import java.util.*;
public class sumOfTwo{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        int a=sc.nextInt();
        int b= sc.nextInt();
        if(a>=b){
            System.out.println("largest number is a ="+" "+a);
        }else{
            System.out.println("largest number is b = "+" "+ b);
        }
    }
}
import java.util.*; 
public class sumof3{
    public static void main(String args[]){
        int A=10, B=5,C=6;
        if((A>=B) && (A>=C)){
            System.out.println("largest is A");
        }else if(B>=C){
            System.out.println("largest is B");
        }
        else{
             System.out.println("largest is C");
        }
    }
}
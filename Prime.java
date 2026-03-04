import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter n");
        int n=sc.nextInt();
        int count=0;
        for(int i=1;i<=100;i++){
            if(n%i==0){
                count++;
                break;
            }
        }
        if(count<=2){
            System.out.println("it is prime");
        }
        else{
            System.out.println("it is not prime");
        }
    }
}

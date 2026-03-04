import java.util.Scanner;
class Decision
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a: ");
        int a=sc.nextInt();
        if(a>0)
        {
            System.out.println("it is positive");
        }
        else if (a<0) {
            System.out.println("it is negative");
        }
        else {
            System.out.println("it is zero");
        }
    }
}
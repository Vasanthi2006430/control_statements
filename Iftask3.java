import java.util.Scanner;
class Iftask3
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number: ");
        int n=sc.nextInt();
        if(n%3==0 && n%5==0)
        {
            System.out.println("it is divisible by both");
        }
        else {
            System.out.println("not divisible by both");
        }
    }
}

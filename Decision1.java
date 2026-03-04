import java.util.Scanner;
class Decision1
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter age: ");
        int a=sc.nextInt();
        System.out.println("enter citizenship: ");
        String c=sc.next();
        if(a>=18 && c.equals("india"))
        {
            System.out.println("eligible for vote");
        }
        else
        {
            System.out.println("not eligible for vote");
        }
    }
}

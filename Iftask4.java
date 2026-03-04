import java.util.Scanner;
class Iftask4
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 5 sub marks: ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        int e=sc.nextInt();
        int sum=a+b+c+d+e;
        int average=sum/5;
        System.out.println("sum: "+sum);
        System.out.println("average: "+average);
        if(average<35)
        {
            System.out.println("additional class is required");
        }
        else
        {
            System.out.println("good to go");
        }

    }
}

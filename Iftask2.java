import java.util.Scanner;
class Iftask2
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter income: ");
        int i=sc.nextInt();
        if(i>70000){
            System.out.println("not eligible for scholorship");
        }
        else{
            System.out.println("eligible for scholorship");
        }
    }
}

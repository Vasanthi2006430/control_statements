import java.util.Scanner;
class Iftask1
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter marks: ");
        int m=sc.nextInt();
        if(m>35){
            System.out.println("pass");
        }
        else{
            System.out.println("fail");
        }
    }
}
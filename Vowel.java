import java.util.Scanner;
class Vowel
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter char: ");
        char x=sc.next().charAt(0);
        if(x=='a'||x=='e'||x=='i'||x=='o'||x=='u')
        {
            System.out.println("it is vowel");
        }
        else {
            System.out.println("it is consonente");
        }
        }

    }


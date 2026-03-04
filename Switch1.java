import java.util.Scanner;
class Switch1
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int month=sc.nextInt();
        switch(month){
            case 1:
                System.out.println("january=31 days");
                break;
            case 2:
                System.out.println("february=28 days");
                break;
            case 3:
                System.out.println("march=31 days");
                break;
            case 4:
                System.out.println("april=30 days");
                break;
            case 5:
                System.out.println("may=31 days");
                break;
            case 6:
                System.out.println("june=30 days");
                break;
            case 7:
                System.out.println("july=31 days");
                break;
            case 8:
                System.out.println("august=31 days");
                break;
            case 9:
                System.out.println("september=30 days");
                break;
            case 10:
                System.out.println("october=31 days");
                break;
            case 11:
                System.out.println("november=30 days");
                break;
            case 12:
                System.out.println("december=31 days");
                break;
            default:
                System.out.println("happy new year");
                break;
        }
    }
}

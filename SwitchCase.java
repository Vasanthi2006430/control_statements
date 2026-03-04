import java.util.Scanner;
class SwitchCase
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String weather=sc.nextLine();
        switch (weather){
            case "rainny":
                System.out.println("take umbrella");
                break;
            case "summer":
                System.out.println("wear sun glass");
                break;
            default:
                System.out.println("lets go");
                break;
        }
    }
}

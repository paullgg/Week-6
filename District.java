import java.util.Scanner;

public class District{
    public static void main(String [] args){
        String[] districts= {"Morang","Jumla","Makwanpur","Kathmandu"};
        
        System.out.println("District list:");
        for (int i = 0; i < districts.length; i++) {
            System.out.println((i + 1) + ". " + districts[i]);
        }
        Scanner scan = new Scanner(System.in);
        System.out.print("How many districts do you want to add? ");
        int n = scan.nextInt();
        scan.nextLine();
        
        String[] Dynamicdistricts= new String[n];
        System.out.println("Enter " + n + " district names:");
        for (int i = 0; i < n; i++) {
            Dynamicdistricts[i] = scan.nextLine();
        }
        
        System.out.println("Updated Distric List");
        for (int i = 0; i < Dynamicdistricts.length; i++) {
            System.out.println((i + 1) + ". " + Dynamicdistricts[i]);
        }

        scan.close();
    }
}

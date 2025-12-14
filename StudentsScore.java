import java.util.Scanner;

public class StudentsScore{
    public static void main (String[] args){
        int[]score = {10,20,30,40,50};
        
        System.out.println("Static scores:");
        for(int s :score){
            System.out.println(s);
        }
        int sum = 0;//sum
        for (int s : score){
            sum += s; 
            System.out.println("Sum" + sum);
        }
        double avg = sum/(double) score.length;//Average
        System.out.println("Average=" + avg);
        
        int highest= score[0];//high to low
        int lowest= score[0];
        for (int s : score) {
            if (s > highest) highest = s;
            if (s < lowest) lowest = s;
        }
        System.out.println("Highest Score = " + highest);
        System.out.println("Lowest Score = " + lowest);
        
        Scanner scan= new Scanner(System.in);//dynamic elements
        
        System.out.println("Enter number of subjects");
        int n = scan.nextInt();
        
        int[] dynamicScore = new int[n];

        System.out.println("Enter " + n + " scores:");
        for (int i = 0; i < n; i++) {
            dynamicScore[i] = scan.nextInt();
        }
        System.out.println("Updated Dynamic Scores:");
        
        for (int s : dynamicScore) {
            System.out.println(s);
        }

        scan.close();
    }
}
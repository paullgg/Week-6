public class SeatingChart {
    public static void main(String[] args) {
        String[][] seats = new String[2][3];
        
        seats[0][0] = "Ram";
        seats[0][1] = "Sita";
        seats[0][2] = "Hari";

        seats[1][0] = null;  
        seats[1][1] = null;  
        seats[1][2] = null;  

        System.out.println("Seating Chart:");
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {

                if (seats[i][j] == null || seats[i][j].isEmpty()) {
                    System.out.print(" [empty] ");
                } else {
                    System.out.print("[" + seats[i][j] + "]  ");
                }
            }
            System.out.println(); 
        }
    }
}

public class MiniBookCorner {
    public static void main(String[] args) {

        
        String[] categories = {"Fiction", "Nepali"};

        
        String[][] titles = new String[2][1];
        double[][] prices = new double[2][1];

        
        titles[0][0] = "Monst";
        prices[0][0] = 750.0;

        titles[1][0] = "The Art Of War --By Sun Tzu--";
        prices[1][0] = 550.0;
        
        System.out.println("---- Mini Book Corner ----");

        for (int i = 0; i < categories.length; i++) {
            System.out.println("Category: " + categories[i]);
            System.out.println("Title: " + titles[i][0]);
            System.out.printf("Price: Rs %.2f\n", prices[i][0]);
            System.out.println();
        }
    }
}
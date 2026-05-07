import java.util.Random;

public class FootballTeamHeights {

    // Method to find sum
    public static int findSum(int[] heights) {

        int sum = 0;

        for (int height : heights) {
            sum += height;
        }

        return sum;
    }

    // Method to find mean
    public static double findMean(int[] heights) {

        int sum = findSum(heights);

        return (double) sum / heights.length;
    }

    // Method to find shortest height
    public static int findShortest(int[] heights) {

        int shortest = heights[0];

        for (int height : heights) {
            if (height < shortest) {
                shortest = height;
            }
        }

        return shortest;
    }

    // Method to find tallest height
    public static int findTallest(int[] heights) {

        int tallest = heights[0];

        for (int height : heights) {
            if (height > tallest) {
                tallest = height;
            }
        }

        return tallest;
    }

    public static void main(String[] args) {

        Random random = new Random();

        // Array of size 11
        int[] heights = new int[11];

        // Generate random heights between 150 and 250
        for (int i = 0; i < heights.length; i++) {
            heights[i] = random.nextInt(101) + 150;
        }

        // Display heights
        System.out.println("Player Heights:");

        for (int height : heights) {
            System.out.print(height + " ");
        }

        System.out.println();

        // Display results
        System.out.println("Sum of Heights: " + findSum(heights));

        System.out.println("Mean Height: " + findMean(heights));

        System.out.println("Shortest Height: " + findShortest(heights));

        System.out.println("Tallest Height: " + findTallest(heights));
    }
}

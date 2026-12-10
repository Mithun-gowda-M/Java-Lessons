public class Main {
    public static void main(String[] args) {

        int[] scores = {80, 90, 85};

        try {
            System.out.println("Scores:");

            for (int i = 0; i < scores.length; i++) {
                System.out.println(scores[i]);
            }

            // Accessing an invalid index
            System.out.println(scores[5]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out of Bounds Exception");
        }
    }
}

public class AppTest {

    public static void main(String[] args) {
        String result = App.getMessage();

        if (!"Hello World from Jenkins Java App".equals(result)) {
            throw new RuntimeException("TEST FAILED");
        }

        System.out.println("TEST PASSED");
    }
}

public class Apptest {

    public static void main(String[] args) {

        int result = App.add(5, 10);

        if (result == 15) {
            System.out.println("TEST PASSED");
        } else {
            System.out.println("TEST FAILED");
        }
    }
}

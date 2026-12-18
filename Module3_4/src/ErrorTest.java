public class ErrorTest {
    public static void recurse() {
        recurse();
    }
    public static void main(String[] args) {
        //int[] arr = new int[999999999];
        //int[] arr2 = new int[999999999];
        //recurse();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("Interrupted Exception" + e.getMessage());
        } catch (Exception e) {
            System.out.println("General Exception" + e.getMessage());
        } finally {
            System.out.println("Finally block.");
        }
    }
}

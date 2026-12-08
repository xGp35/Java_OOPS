public class SimpleStartupMyTest {
    // This forces me think about what do in this class. Should I write the test code in the main method or create another method that will be just used for testing.

    // let me create a method that will be just used for testing and then call that method from main

    public void testCheckYourself() {
        SimpleStartup oneStartup = new SimpleStartup();
        int[] locations = {2, 3, 4};
        oneStartup.setLocationCells(locations);

        oneStartup.checkYourself(2);
        oneStartup.checkYourself(2);
        oneStartup.checkYourself(2);
        oneStartup.checkYourself(4);
        oneStartup.checkYourself(5);
        oneStartup.checkYourself(5);
        oneStartup.checkYourself(3);
    }

    public static void main() {
        SimpleStartupMyTest simpleTest = new SimpleStartupMyTest();
        simpleTest.testCheckYourself();
    }
}
package se.martin.iths.uppgift1;

public class Main {
    public static void main(String[] args) {

        String[] arr1 = {"Hello", "World", "!"};
        arrayMethod(arr1);

        int[] arr2 = {4, 7, 2, 5};
        System.out.println("Highest number is: " + maxInt(arr2));

        System.out.println("Highest double is: " + maxDouble(5.24, 7.21));

        System.out.println("Your name: " + fullName("Martin", "Grüter"));
    }

    public static void arrayMethod(String arr1[]) {
        for (int i = 0; i < arr1.length; i++) {
            System.out.println("Index " + i + ": " + arr1[i]);
        }

    }

    public static int maxInt(int[] arr2) {
        int maxNum = 0;
        for (int i = 0; i < arr2.length; i++) {
            maxNum = Math.max(maxNum, arr2[i]);
        }
        return maxNum;
    }

    public static double maxDouble(double x, double y) {
        return Math.max(x, y);
    }

    public static String fullName(String firstName, String lastName) {
        return firstName + " " + lastName;
    }
}

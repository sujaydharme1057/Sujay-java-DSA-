public class palindromeArray {
    public static void main(String[] args) {
        System.out.println(" wecome to the palindrome cheker");
        int[] numarr = utilityA.inputArray();
        boolean ispal = isPalin(numarr);
        if (ispal) {
            System.out.print(" your array is palindrome");
        } else {
            System.out.print(" your array is not palindrome");
        }

    }

    public static boolean isPalin(int[] arr) {
        int i = 0;
        while (i < arr.length / 2) {
            if (arr[i] != arr[arr.length - 1 - i]) {

                return false;
            }
            i++;
        }

        return true;
    }
}

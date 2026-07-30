import java.util.Scanner;

public class occrancesArray {
    public static void main(String[] args) {
        System.out.println("welcome to no of occrances ");
        int[] numArray = utilityA.inputArray();
        Scanner input = new Scanner(System.in);
        System.out.print("enter the number you want to search in the array : ");
        int num = input.nextInt();
        int occrances = noOfOccurrences(numArray, num);
        System.out.println("the number was found  " + occrances + " times in the array");
        input.close();
    }

    public static int noOfOccurrences(int[] numArray, int num) {
        int occ = 0;
        int i = 0;
        while (i < numArray.length) {
            if (numArray[i] == num) {
                occ++;
            }
            i++;
        }
        return occ;

    }

}

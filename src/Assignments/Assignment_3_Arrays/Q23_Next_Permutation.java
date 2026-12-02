package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q23_Next_Permutation {
    static void main() {
        // what is the next permutation
        // permutation is just the shuffling the digits and get the answer.
        // lexicographically next jo bada hain wo batana hain.
        // maine uss place ke liye just bigger number dhunda aur swap kar diya aur baaki remaining digits ko humne swap kar diya.
        // ab mai uss element ko chununga jab hum right to left aa rahe hain aur wo ye condition satisfy kar raha hain which is arr[i-1]<arr[i]
        // baaki bache hue right numbers ko hume reverse karna hain.
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] inputArray = new int[size];
        for (int i = 0; i < inputArray.length; i++) {
            inputArray[i] = sc.nextInt();
        }
        nextPermutation(inputArray);
    }

    private static void nextPermutation(int[] inputArray) {
        // first we will find the number which will satisfy the condition which is arr[i-1]<arr[i]
        // we will traverse the loop from right to left.
        int golaIndex = -1;
        for (int i = inputArray.length - 1; i > 0; i--) {
            if (inputArray[i] > inputArray[i - 1]) {
                golaIndex = i - 1;
                break;
            }
        }
        if (golaIndex != -1) {
            int swapIndex = golaIndex;
            for (int j = inputArray.length - 1; j > golaIndex; j--) {
                if (inputArray[j] > inputArray[golaIndex]) {
                    swapIndex = j;
                    break;
                }
            }
            swapTheNumbers(golaIndex, swapIndex, inputArray);
        }
        reverseTheIndex(golaIndex + 1, inputArray);
        for (int finalElement : inputArray) {
            System.out.print(finalElement + " ");
        }
    }

    private static void reverseTheIndex(int index, int[] inputArray) {
        int i = index;
        int j = inputArray.length - 1;
        while (i <= j) {
            int temp = inputArray[i];
            inputArray[i] = inputArray[j];
            inputArray[j] = temp;
            i++;
            j--;
        }
    }

    private static void swapTheNumbers(int golaIndex, int swapIndex, int[] inputArray) {
        int temp = inputArray[golaIndex];
        inputArray[golaIndex] = inputArray[swapIndex];
        inputArray[swapIndex] = temp;
    }
}

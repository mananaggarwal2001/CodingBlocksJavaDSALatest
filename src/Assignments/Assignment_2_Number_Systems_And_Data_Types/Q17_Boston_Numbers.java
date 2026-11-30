package Assignments.Assignment_2_Number_Systems_And_Data_Types;

import java.util.Scanner;

public class Q17_Boston_Numbers {
    static void main() {
        Scanner sc = new Scanner(System.in);
        long inputNumber = sc.nextLong();
        checkBostonNumber(inputNumber);
    }

    private static void checkBostonNumber(long inputNumber) {
        long sumOfDigits = findSumOfDigits(inputNumber);
        long primeFactorsSum = findSumOfPrimeFactors(inputNumber);
        if (sumOfDigits == primeFactorsSum) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }
    }

    private static long findSumOfPrimeFactors(long inputNumber) {
        long sum = 0;
        long primeNumber = 2;
        while (inputNumber != 1) {
            if (inputNumber % primeNumber == 0) {
                if (checkPrime(primeNumber)) {
                    sum += findSumOfDigits(primeNumber);
                    inputNumber /= primeNumber;
                }
            } else {
                primeNumber++;
            }
        }
        return sum;
    }

    private static boolean checkPrime(long number) {
        for (long i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    private static long findSumOfDigits(long inputNumber) {
        long sum = 0;
        while (inputNumber != 0) {
            long remainder = inputNumber % 10;
            sum += remainder;
            inputNumber /= 10;
        }
        return sum;
    }
}

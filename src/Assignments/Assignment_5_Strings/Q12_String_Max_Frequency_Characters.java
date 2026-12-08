package Assignments.Assignment_5_Strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Q12_String_Max_Frequency_Characters {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.next();
        char[] charArray = inputString.toCharArray();
        Arrays.sort(charArray);
        stringMaxFrequencyCharacters(charArray);
    }

    private static void stringMaxFrequencyCharacters(char[] inputString) {
        Map<Character, Integer> frequencyMap = new HashMap<>();
        for (char c : inputString) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }
        char finalAnswer = '#';
        int frequencyMaxValue = Integer.MIN_VALUE;
        for (char ch : frequencyMap.keySet()) {
            if (frequencyMaxValue < frequencyMap.get(ch)) {
                frequencyMaxValue = frequencyMap.get(ch);
                finalAnswer = ch;
            }
        }
        System.out.println(finalAnswer);
    }
}
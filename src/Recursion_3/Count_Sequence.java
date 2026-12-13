package Recursion_3;

public class Count_Sequence {
    // first method is using the static variable for counting the possiblity of the subsequence.
    static void main() {
        // all subStrings are subsequences but not all subsequences are subString.
        // code likhte waqt hum pehli level ke baare me hi sochte hain aur kuch nhi sochte hain baaki saara kaam recursion kar deta hain.
        String inputString = "abc";
        // blank String pass karne ke liye aise pass karte hain "".
        System.out.println(countSubSequence(inputString, ""));
    }

    private static int countSubSequence(String question, String ans) {
        if (question.isEmpty()) {
            // when the String is empty then count that result which is 1.
            return 1;
        }
        // choice 1 not picking the character.
        int number1 = countSubSequence(question.substring(1), ans); // tu bata kitne subsequence bana sakta hain.
        // choice 2 picking the character and adding to the answer string.
        int number2 = countSubSequence(question.substring(1), ans + question.charAt(0));
        // isse puchenge tu bata kitne bana sakta hain.
        return number1 + number2;
    }
}

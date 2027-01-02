
class Solution {

    public int secondHighest(String s) {

        int largest = -1;
        int secondLargest = -1;

        // Traverse every character in the string
        for (char ch : s.toCharArray()) {

            // Check whether character is a digit
            if (Character.isDigit(ch)) {

                // Convert character into integer
                int digit = ch - '0';

                // Check largest digit
                if (digit > largest) {

                    secondLargest = largest;
                    largest = digit;

                }
                // Check second largest distinct digit
                else if (digit < largest &&
                         digit > secondLargest) {

                    secondLargest = digit;
                }
            }
        }

        return secondLargest;
    }
}

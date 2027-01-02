class Solution {
    public int secondHighest(String s) {
        int largest = -1, SecondLargest = -1;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(Character.isDigit(ch)) {
                int num = ch - '0';

                if(num > largest) {
                    SecondLargest = largest;
                    largest = num;
                } else if(num < largest && num > SecondLargest) {
                    SecondLargest = num;
                }
            }
        }

        return SecondLargest;
    }
}
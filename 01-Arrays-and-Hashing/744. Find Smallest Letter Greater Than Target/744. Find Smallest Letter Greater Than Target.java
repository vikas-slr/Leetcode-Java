1class Solution {
2    public char nextGreatestLetter(char[] letters, char target) {
3        int start = 0;
4        int end = letters.length - 1;
5
6        while (start <= end) {
7            int middle = (start) + (end - start) / 2;
8            if (letters[middle] > target)  end = middle - 1;
9            else   start = middle + 1;   
10        }
11
12        return letters[start%letters.length];
13    }
14}
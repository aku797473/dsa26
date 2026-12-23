class Solution {
    public String shiftingLetters(String s, int[] shifts) {

        char[] arr = s.toCharArray();

        long totalShift = 0;

        for (int i = shifts.length - 1; i >= 0; i--) {

            totalShift += shifts[i];
            totalShift %= 26;

            int ch = arr[i] - 'a';
            ch = (int)((ch + totalShift) % 26);

            arr[i] = (char)(ch + 'a');
        }

        return new String(arr);
    }
}
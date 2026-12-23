class Solution {
    public int countStudents(int[] students, int[] sandwiches) {

        int[] count = new int[2];

        // Count students who want 0 and 1
        for (int student : students) {
            count[student]++;
        }

        for (int sandwich : sandwiches) {

            // No student wants this type of sandwich
            if (count[sandwich] == 0) {
                break;
            }

            // One student takes the sandwich
            count[sandwich]--;
        }

        return count[0] + count[1];
    }
}
class Solution {

    public List<String> restoreIpAddresses(String s) {

        List<String> result = new ArrayList<>();

        backtrack(s, 0, 0, "", result);

        return result;
    }

    private void backtrack(String s,
                           int index,
                           int parts,
                           String current,
                           List<String> result) {

        // valid IP found
        if (parts == 4 && index == s.length()) {

            // remove last dot
            result.add(current.substring(0,
                       current.length() - 1));

            return;
        }

        // invalid case
        if (parts > 4) {
            return;
        }

        // try length 1 to 3
        for (int len = 1; len <= 3; len++) {

            if (index + len > s.length()) {
                break;
            }

            String part =
                    s.substring(index, index + len);

            // leading zero invalid
            if (part.length() > 1 &&
                part.charAt(0) == '0') {
                continue;
            }

            int value = Integer.parseInt(part);

            // valid range
            if (value <= 255) {

                backtrack(s,
                          index + len,
                          parts + 1,
                          current + part + ".",
                          result);
            }
        }
    }
}
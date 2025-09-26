public class StringCompression {
    public static void main(String[] args) {
        String input = "aaabbccdcddd";
        StringBuilder output = new StringBuilder();

        int count = 1;
        for (int i = 1; i <= input.length(); i++) {
            if (i < input.length() && input.charAt(i) == input.charAt(i - 1)) {
                count++;
            } else {
                output.append(input.charAt(i - 1)).append(count);
                count = 1;
            }
        }

        System.out.println(output.toString());
    }
}
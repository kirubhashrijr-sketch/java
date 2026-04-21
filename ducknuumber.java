public class ducknuumber {
    public static void main(String[] args) {
        int num = 12345; // Example number
        boolean isDuckNumber = false;

        String numStr = Integer.toString(num);
        for (char digit : numStr.toCharArray()) {
            if (digit == '0') {
                isDuckNumber = true;
                break;
            }
        }
        if (isDuckNumber) {
            System.out.println(num + " is a Duck Number.");
        } else {
            System.out.println(num + " is not a Duck Number.");
        }
    }
}
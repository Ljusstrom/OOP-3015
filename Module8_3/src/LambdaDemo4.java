interface StringFunction {
    String run(String str);
}

public class LambdaDemo4 {
    public static void main(String[] args) {
        StringFunction exclaim = (s) -> s + "!";
        StringFunction ask = (s) -> s + "?";

        printFormatted("Hello", exclaim);
        printFormatted("Hello", ask);
        printFormatted("Hello", (s) -> {
            StringBuilder sb = new StringBuilder(s);
            sb.reverse();
            return sb.toString();
        });
        printFormatted("Hello", (s) -> "***Info: "+s);
        printFormatted("Hello", (s) -> "\033[31;1;4m"+s+"\033[0m"); // red, bold, underlined
    }

    public static void printFormatted(String str, StringFunction format) {
        String result = format.run(str);
        System.out.println(result);
    }
}
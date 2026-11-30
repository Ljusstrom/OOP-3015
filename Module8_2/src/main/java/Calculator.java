class InvalidParameterException extends RuntimeException {

}

public class Calculator {
    private int result;

    public void clear() {
        result = 0;
    }
    public void add(int n) {
        result += n;
    }
    public void sub(int n) {
        // not yet implemented
    }
    public void mul(int n) {
        // not yet implemented
    }
    public void div(int n) throws InvalidParameterException {
        if (n == 0) throw new InvalidParameterException();
        result /= n;
    }
    public int giveResult() {
        return result;
    }
}
package CodingPractice;

public class FizzBuzz {

    public static void fizzBuzz(int n) {
        StringBuilder output = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) {
                output.append("FizzBuzz\n");
            } else if (i % 3 == 0) {
                output.append("Fizz\n");
            } else if (i % 5 == 0) {
                output.append("Buzz\n");
            } else {
                output.append(i).append('\n');
            }
        }
        System.out.print(output);
    }
//Done
    public static void main(String[] args) {
        fizzBuzz(15);
    }
}

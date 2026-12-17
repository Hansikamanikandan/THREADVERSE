class PrimeNumberThread extends Thread {
    private final int number;

    PrimeNumberThread(int number) {
        this.number = number;
    }

    public void run() {
        boolean isPrime = number > 1;
        for (int i = 2; i <= number / 2 && isPrime; i++) {
            if (number % i == 0) {
                isPrime = false;
            }
        }
        System.out.println("Prime Thread: " + number +
                (isPrime ? " is a prime number." : " is not a prime number."));
    }
}

class FactorialThread extends Thread {
    private final int number;

    FactorialThread(int number) {
        this.number = number;
    }

    public void run() {
        if (number < 0 || number > 20) {
            System.out.println("Factorial Thread: Enter a number from 0 to 20.");
            return;
        }

        long factorial = 1;
        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }
        System.out.println("Factorial Thread: " + number + "! = " + factorial);
    }
}

public class PrimeFactorialThreads {
    public static void main(String[] args) {
        int number = 5;

        Thread primeThread = new PrimeNumberThread(number);
        Thread factorialThread = new FactorialThread(number);

        primeThread.start();
        factorialThread.start();
    }
}

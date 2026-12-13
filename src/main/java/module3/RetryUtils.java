package module3;

import java.util.function.Supplier;

import static module3.DataFetcher.fetchTestData;

public class RetryUtils {
    //Task: Write a reusable, framework-level retry helper using Java's functional interface Supplier<T>.
    //
    //Requirements: Create a utility method:
    //public static <T> T retry(Supplier<T> action, int maxAttempts, long delayMs)
    //- Executes action.get() up to maxAttempts times.
    //- If action.get() succeeds, returns the result immediately.
    //- If an exception occurs, catches it, logs the attempt number, waits Thread.sleep(delayMs), and retries.
    //- If all attempts fail, throws a RuntimeException("Action failed after " + maxAttempts + " attempts", lastException).
    //
    //Usage Example:
    //
    //
    //Reflection (1-2 sentences): A retry utility makes an unstable action pass.
    // In which situation is retrying a legitimate tool, and in which situation does it hide a real problem in
    // the test or in the product?

    public static <T> T retry(Supplier<T> action, int maxAttempts, long delayMs){
        Exception lastException=null;
        for(int i=1; i<=maxAttempts; i++)
        {
            try{
                return action.get();
            }
            catch (RuntimeException e){
                lastException = e;
                System.out.printf("Attempt number: %d%n", i);
                try {Thread.sleep(delayMs);} catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        throw new RuntimeException("Action failed after " + maxAttempts + " attempts", lastException);
    }
    public static void main(String[] args){
        for(int i=0; i<5; i++) {
            String data = retry(() -> fetchTestData(), 5, 1000);
            System.out.println(data);
        }
    }

    // Retrying is useful when failures are outside our control, like a network timeout or
    // a service still starting up. It can hide a real problem when the failure comes from the test itself
    // ( like bad waits, fragile locators) or from a bug in the product,
    // and it is dangerous for actions like payments, which could run twice.

}

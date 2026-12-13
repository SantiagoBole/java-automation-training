package module4;

import java.util.Arrays;
import java.util.List;

public class TestRunner {
    public static void main (String[] args){
        /*
         *  Prediction:
         *   [PASS] Login test (1200ms)                     passedTest.getSummary()
         *   [FAIL] Search test - Error: Element not found  FailedTest.getSummary()
         *   [PASS] Checkout test (3200ms)                  PassedTest.getSummary()
         *   Details of failure: Element not found          getErrorMessage()y
         *   Total failures: 1
         */

        List<IReportable> results = Arrays.asList(
                new PassedTest("Login test", 1200),
                new FailedTest("Search test", 8500, "Element not found"),
                new PassedTest("Checkout test", 3200)
        );


        for (IReportable result : results) {
            System.out.println(result.getSummary());
        }


        int failureCount = 0;
        for (IReportable result : results) {
            if (result instanceof FailedTest) {
                FailedTest failed = (FailedTest) result; // Explicit object type casting
                System.out.println("Details of failure: " + failed.getErrorMessage());
                failureCount++;
            }
        }
        System.out.println("Total failures: " + failureCount);

        /*
         * Qualification Reflection: In 1-2 sentences, answer:
         *  Why can a class implement multiple interfaces (e.g., IReportable, Serializable), but can only extend one abstract class?
         * A class can extend only one class because classes carry variables and methods, and
         * two parents could define the same field or method differently, leaving Java unable to
         * choose which one to choose from.
         * Interfaces only define a contract with no state or method bodies, so a class can
         * implement many of them and provide a single implementation that satisfies both.
         */
    }
}

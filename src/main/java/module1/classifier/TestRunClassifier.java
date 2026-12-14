package module1.classifier;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TestRunClassifier {
    public static void main(String[] args) {
        // Assume a TestRun class with name(String), duration(int), and status(String) exists
        List<TestRun> testResults = Arrays.asList(
                new TestRun("Login test", 1200, "passed"),
                new TestRun("Search test", 8500, "failed"),
                new TestRun("Checkout test", 3200, "passed"),
                new TestRun("Password reset", 7200, "skipped"),
                new TestRun("Registration test", 15000, "failed"),
                new TestRun("Profile update", 950, "passed")
        );

        /*Part 1 - Group by Status

        Create a Map<String, List<String>> that groups the test names by their status.
                Hint: Standard groupingBy() will group the entire TestRun object. Use a downstream collector (Collectors.mapping(...)) to extract just the test names into the list.

                Target:
        {
            passed=[Login test, Checkout test, Profile update],
            failed=[Search test, Registration test]
        }*/
        Stream<TestRun> groupTestNamesStream = testResults.stream();
        Map<String, List<String>> groupTestNames = groupTestNamesStream.collect(
                Collectors.groupingBy(
                        t -> t.getStatus(),
                        Collectors.mapping(t -> t.getName(), Collectors.toList())
                )
        );
        System.out.println(groupTestNames);

        //Using .filter():
        //- Extract only failed tests.
        //- Extract tests that took longer than 5000ms (flag as "slow tests").

        List<String> failedTests = testResults.stream()
                .filter(test -> "failed".equals(test.getStatus()))
                .map(test-> test.getName())
                .collect(Collectors.toList());
        System.out.println("Failed tests: " + failedTests);

        List<String> slowTest = testResults.stream()
                .filter(test-> test.getDuration()>5000)
                .map(test-> test.getName())
                .collect(Collectors.toList());
        System.out.println("Slow tests: " + slowTest);



        //Part 3 - Transform with Ternary Operator
        //
        //Using .map() and a ternary operator, create a list of strings where each test has an added speed badge: "fast" if duration < 5000ms, "slow" otherwise.
        //Format: "Login test (1200ms) - [fast]"
        //
        Stream<TestRun> streamTernaryOperator = testResults.stream();
        List<String> classifyBySpeed = streamTernaryOperator
                .map(test -> String.format("%s (%dms) - [%s]", test.getName(), test.getDuration(), test.getDuration() < 5000 ? "fast":"slow"))
                .collect(Collectors.toList());

        classifyBySpeed.forEach(string-> System.out.println(string));

        //Part 4 - Statistics
        //
        //Using .reduce():
        //- Find the slowest test.
        //
        Stream<TestRun> streamForSlowest = testResults.stream();
        Optional<TestRun> slowestTest = streamForSlowest
                .reduce((a, b) -> a.getDuration()< b.getDuration() ? b: a);
        TestRun test = slowestTest.get();
        System.out.printf("%s [%dms]%n", test.getName(), test.getDuration());

        //Part 5 - Unique Statuses (Set vs. List)
        //
        //Using Collectors.toSet(), extract all unique statuses present in testResults.
        //Explain in 1 sentence why a Set is preferred over a List when collecting unique categories.
        //Target Output: [passed, failed, skipped]

        Stream<TestRun> streamForSet = testResults.stream();
        Set<String> uniqueStatus = streamForSet
                .map(t-> t.getStatus())
                .collect(Collectors.toSet());
        // A Set is preferred because it automatically removes duplicates, so each category appears only once.


        System.out.println(uniqueStatus);


    }
}

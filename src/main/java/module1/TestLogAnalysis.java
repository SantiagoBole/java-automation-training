package module1;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class TestLogAnalysis {
    public static void main(String[] args){
       /* Input:

        String testLog = "PASS FAIL PASS PASS FAIL ERROR PASS FAIL ERROR FAIL PASS TIMEOUT ERROR PASS FAIL";

        Requirements:
        - Use .split(" ") to convert the string into an Array.
                - Convert the array into a Stream using Arrays.stream().
                - Use Collectors.groupingBy() and Collectors.counting() to build the frequency map.
                - Do not use any for or while loops.

                Target Output: {PASS=5, FAIL=5, ERROR=3, TIMEOUT=1}
    */
        String testLog = "PASS FAIL PASS PASS FAIL ERROR PASS FAIL ERROR FAIL PASS TIMEOUT ERROR PASS FAIL";
        String[] testLogArray = testLog.split(" ");
        Stream<String> testLogStream =  Arrays.stream(testLogArray);
        Map<String, Long> testLogMap = testLogStream.collect(Collectors.groupingBy(
                key -> key, Collectors.counting()
        ));


        //Se lee así. de testLogStream, crea -> Un map (groupingBy) -> Clave: Por cada String su contenido, valor conta cuantos hay
        System.out.println(testLogMap);

        //Vuelvo a crear un stream
        Stream<Map.Entry<String, Long>> testLogExtensionStream = testLogMap.entrySet().stream();
        testLogExtensionStream.
                sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
                .forEach(entry -> System.out.printf("%s: %d occurrences%n", entry.getKey(), entry.getValue()));
    }



}

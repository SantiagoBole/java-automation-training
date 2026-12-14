package module2;

import java.util.Objects;

public class NullSafeExceptions {

    public static void main(String[] args) {
        String actualStatus = null; // Simulated missing field from API

        // Statement A:
        /*
        What we are doing here is trying to access the method 'equals' inside 'actualstatus'
        However, actualStatus is null, there is no such object nor function to access, so the
        program triggers 'NullPointerException', a way to say 'I used a reference that points to
        no Object'
        */
        // actualStatus.equals("PASSED"); // Why does this crash with NullPointerException?

        // Statement B (Literal first / Yoda condition):
        /*
         * This time, we are telling the program to access "PASSED", a direct String which
         * does exist and has .equals function on it. When the method is called null is used
         * as an argument. Comparing with null is possible and as such it returns false without
         * breaking
         */
        System.out.println("PASSED".equals(actualStatus)); // What does this return?

        // Statement C (Objects utility):
        /*
         * Objects.equals is used when both variables can be null, what it does is checking before
         * making a .equals of the object. Since only one is null, it will return false without doing
         * actualStatus.equals() so it does not crash.
         */
        System.out.println(Objects.equals(actualStatus, "PASSED")); // What does this return?
    }
}

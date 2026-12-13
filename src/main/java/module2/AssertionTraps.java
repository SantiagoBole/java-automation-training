package module2;

public class AssertionTraps {

    public static void main(String[] args) {
        // Java creates a new String with content "staging"
        String env1 = "staging";
        // Since Java already has the exact data in the string pool, the new variable env2 points to the same String "staging"
        String env2 = "staging";
        // new String forces Java to create a new String different from the one it already has, even if it has the same content
        String env3 = new String("staging");

        // == in Java compares the reference in memory, meaning that the "staging" in both env has to be the same within the String pool, not only content
        System.out.println(env1 == env2);
        // since we forced env3 to be a new string, it is not the same one in memory, which means == fails
        System.out.println(env1 == env3);
        // equals does not compare the objects in memory, but its content. Since both have "staging" it does not matter if they are different in memory
        System.out.println(env1.equals(env3));

        //In objects, .equals has to be overriden by the class as the method .equals in Object
        //does the same as ==. String overrides that comapring letter by letter
    }
}

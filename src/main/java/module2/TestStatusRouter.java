package module2;

public class TestStatusRouter {

    public static String getTestVerdict(int statusCode){
        switch (statusCode){

            case 0:
                return "NOT RUN";

            case 1:
                return "PASSED";

            case 2:
                return "FAILED";

            case 3:
                return "SKIPPED";

            case 4:
                return "BLOCKED";

            default:
                return "UNKNOWN STATUS";

        }


    }

    public static boolean isCritical(int statusCode){
        String result = getTestVerdict(statusCode);
        return ("FAILED".equals(result) || "BLOCKED".equals(result)) ? true : false;
    }

    public static String formatVerdict(int statusCode){
        String status = getTestVerdict(statusCode);
        String critical ="";
        if (isCritical(statusCode))
            critical= " [CRITICAL]";
        return String.format("Status Code %d: %s%s", statusCode, status, critical);
    }

    public static void main(String[] args){
        System.out.println(formatVerdict(2));
        // "Status Code 2: FAILED [CRITICAL]"

        System.out.println(formatVerdict(1));
        // "Status Code 1: PASSED"
    }
}

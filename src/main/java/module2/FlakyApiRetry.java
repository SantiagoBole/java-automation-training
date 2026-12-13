package module2;

public class FlakyApiRetry {

    public static void main(String[] args){
        /*
        *    Requirements:
        - Write a classic for loop to iterate through the array.
        - If the response is 503 or 500, use the continue keyword to skip to the next iteration.
        - If the response is 404, use the break keyword to stop the loop entirely.
        - If the response is 200 print "Success: request passed on attempt #{numberOfAttempt}" and break out of the loop
        * */

        int[] apiResponses = {503, 500, 503, 200, 404, 500};

        for(int i=0;i < apiResponses.length ;i++){
            if(apiResponses[i] == 503 || apiResponses[i] == 500){ continue; }
            if(apiResponses[i]== 404){ break;}
            if(apiResponses[i] == 200)
                {
                System.out.println(String.format("Success: request passed on attempt #%d", i+1));
                break;
                }
            }
        }



}

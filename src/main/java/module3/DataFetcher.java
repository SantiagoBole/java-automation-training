package module3;



public class DataFetcher {

    public static void runDataFetch(){
        try{System.out.println(fetchTestData());}
        catch (FlakyApiException e) {
            System.err.println(e.getMessage());
        }finally{
            System.out.println("Fetch attempt finished.");
        }
    }

    public static String fetchTestData(){
        Double randomDouble = Math.random();
        if(randomDouble<0.5)
            throw new FlakyApiException("Connection timeout: 5000ms");
        else
            return "{\"testId\": \"TC-101\", \"status\": \"READY\"}";
    }


    public static void main(String[] args){
        for(int i=0; i<10 ; i++)
        runDataFetch();
    }


}
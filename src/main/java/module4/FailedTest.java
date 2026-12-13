package module4;

public class FailedTest extends BaseTestResult{
    private final String errorMessage;
    public FailedTest(String name, int duration, String errorMessage){
        super(name, duration);
        this.errorMessage = errorMessage;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    @Override
    public String getSummary(){
        return String.format("[FAIL] %s - Error: %s", this.name, errorMessage);
    }
}

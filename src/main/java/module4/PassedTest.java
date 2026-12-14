package module4;

public class PassedTest extends BaseTestResult{
    public PassedTest(String name, int duration){
        super(name, duration);
    }

    @Override
    public String getSummary(){
        return String.format("[PASS] %s (%s)", this.name, formatDuration());
    }
}

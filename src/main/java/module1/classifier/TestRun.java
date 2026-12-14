package module1.classifier;

public class TestRun {
    // Assume a TestRun class with name(String), duration(int), and status(String) exists
    private final String name;
    private final int duration;
    private final String status;

    public TestRun(String name, int duration, String status){
        this.name= name;
        this.duration= duration;
        this.status= status;
    }

    public int getDuration() {
        return duration;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }
}

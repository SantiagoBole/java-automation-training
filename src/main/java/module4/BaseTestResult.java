package module4;

public abstract class BaseTestResult implements IReportable{
    protected String name;
    protected int duration;
    public static final String DEFAULT_ENVIRONMENT = "Staging";

    public BaseTestResult(String name, int duration){
        this.name = name;
        this.duration = duration;
    }

    public String formatDuration() {
        return this.duration + "ms";
    }

    public String formatDuration(boolean inSeconds){
        return String.format("%.1fs", this.duration / 1000.0);
    }

    public abstract String getSummary();
}

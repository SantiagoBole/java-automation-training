package models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EnvData {
    private String protocol;
    private String domain;
    private int wait;

    public String getHost() {
        return protocol + "://" + domain;
    }

    public String getHostName() {
        return domain.split(":")[0];
    }
}

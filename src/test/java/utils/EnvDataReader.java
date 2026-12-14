package utils;

import aquality.selenium.core.utilities.ISettingsFile;
import aquality.selenium.core.utilities.JsonSettingsFile;
import lombok.experimental.UtilityClass;
import models.EnvData;

@UtilityClass
public class EnvDataReader {
    private final String ENVIRONMENT_PATH = JsonUtils.RESOURCES_PATH + "environment/";
    private final ISettingsFile ENVIRONMENT_CONFIG = new JsonSettingsFile("env.json");
    private final String BASE_URL = "BASE_URL";
    private final String PROTOCOL_SEPARATOR = "://";

    private String getCurrentEnvironment() {
        return ENVIRONMENT_CONFIG.getValue("/env").toString();
    }

    public EnvData getEnvData() {
        String envConfigPath = "%s%s.json".formatted(ENVIRONMENT_PATH, getCurrentEnvironment());
        EnvData envData = JsonUtils.deserializeJson(envConfigPath, EnvData.class);
        String baseUrl = System.getenv(BASE_URL);
        if (baseUrl != null && baseUrl.contains(PROTOCOL_SEPARATOR)) {
            envData.setProtocol(baseUrl.split(PROTOCOL_SEPARATOR)[0]);
            envData.setDomain(baseUrl.split(PROTOCOL_SEPARATOR)[1]);
        }
        return envData;
    }
}

package utils;

import models.*;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TestDataReader {
    public final String TEST_DATA_PATH = JsonUtils.RESOURCES_PATH + "testdata/";
    private final String DATA_TABLE_FILE_PATH = TEST_DATA_PATH + "dataTableData.json";
    private final String FILE_DATA_PATH = TEST_DATA_PATH + "fileData.json";
    private final String LOGIN_USERNAME = "LOGIN_USERNAME";
    private final String LOGIN_PASSWORD = "LOGIN_PASSWORD";
    private final String BASIC_AUTH_USERNAME = "BASIC_AUTH_USERNAME";
    private final String BASIC_AUTH_PASSWORD = "BASIC_AUTH_PASSWORD";

    public UserData getUserData() {
        return new UserData(System.getenv(LOGIN_USERNAME), System.getenv(LOGIN_PASSWORD));
    }

    public FileData getFileData() {
        return JsonUtils.deserializeJson(FILE_DATA_PATH, FileData.class);
    }

    public UserData getBasicAuthData() {
        return new UserData(System.getenv(BASIC_AUTH_USERNAME), System.getenv(BASIC_AUTH_PASSWORD));
    }

    public DataTableData getDataTableData() {
        return JsonUtils.deserializeJson(DATA_TABLE_FILE_PATH, DataTableData.class);
    }
}

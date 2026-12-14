package utils;

import lombok.experimental.UtilityClass;
import models.SearchData;

@UtilityClass
public class TestDataReader {
    private final String TEST_DATA_PATH = JsonUtils.RESOURCES_PATH + "testdata/";
    private final String SEARCH_DATA_FILE_PATH = TEST_DATA_PATH + "searchData.json";

    public SearchData[] getSearchData() {
        return JsonUtils.deserializeJson(SEARCH_DATA_FILE_PATH, SearchData[].class);
    }
}

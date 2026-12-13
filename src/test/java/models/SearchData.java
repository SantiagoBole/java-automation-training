package models;

import lombok.Getter;

@Getter
public class SearchData {
    private String testCase;
    private String searchText;
    private String osFilter;
    private String playersFilter;
    private String sortOption;
    private boolean ascending;
    private int gamesCount;
}

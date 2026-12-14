package stepdefinitions;

import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.DataTablesPage;
import utils.StringUtils;
import utils.TestDataReader;

public class DataTableSteps {
    private final DataTablesPage dataTablesPage = new DataTablesPage();

    @Then("The values match expected ones")
    public void theValuesMatch(){
        Double total = 0.0;
        for(String due : dataTablesPage.getFirstDueList()){
            total += StringUtils.getDoubleFromString(due);
        }
        Assert.assertEquals(total, TestDataReader.getDataTableData().getExpectedDueSum(), "Values don't match");
    }
}

package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class DataTableTests extends BaseTest {
    private final By SORTABLE_DATA_TABLES = By.linkText("Sortable Data Tables");
    private final By oneDueCollumn = By.xpath("//table[@id='table1']//td[4]");
    @Test
    public void dataTableTest() {
        driver.findElement(SORTABLE_DATA_TABLES).click();

        List<WebElement> dues = driver.findElements(oneDueCollumn);
        Double total =0.0;
        for(WebElement due : dues){
            Double number= Double.parseDouble(due.getText().replace("$", ""));
            total+=number;
        }
        Assert.assertEquals(total, 251.00);

    }
}

package test.regression;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;
import pages.BaseClass;
import pages.Common;
import utils.LocatorUtil;

public class SearchTest extends BaseClass {

    @Test
    public void googleSearch() throws InterruptedException {
        driver.get("https://www.google.com");
        
       String locatorValue = "xpath";
       String searchBox = Common.googleSearchBox(true);
       
       By search = LocatorUtil.getBy(locatorValue, searchBox);
       driver.findElement(search).click();
       wait(15000);
       driver.findElement(search).sendKeys("Automation Tools");
       driver.findElement(search).sendKeys(Keys.ENTER);
    }
}

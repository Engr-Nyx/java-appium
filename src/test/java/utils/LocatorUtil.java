package utils;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;

public class LocatorUtil {

    public static By getBy(String strategy, String value) {
        switch (strategy.toLowerCase()) {
            case "id":
                return By.id(value);
            case "name":
                return By.name(value);
            case "xpath":
                return By.xpath(value);
            case "css":
            case "cssselector":
                return By.cssSelector(value);
            case "classname":
                return By.className(value);
            case "tagname":
                return By.tagName(value);
            case "linktext":
                return By.linkText(value);
            case "partiallinktext":
                return By.partialLinkText(value);
            case "accessibilityid":
                return AppiumBy.accessibilityId(value); 
            default:
                throw new IllegalArgumentException("Unsupported locator strategy: " + strategy);
        }
    }
}

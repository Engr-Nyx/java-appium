package pages;

public class Common {

	public static String googleSearchBox(boolean isAndroid) {
        if (isAndroid) {
            return "//android.widget.SearchView[@resource-id=\"tsf\"]/android.view.View[1]";
        } else {
            return "//XCUIElementTypeSearchField[@name=\"Search\"]";
        }
    }

    public static String loginButton(boolean isAndroid) {
        if (isAndroid) {
            return "com.example:id/login_button";
        } else {
            return "login_button_ios_accessibility_id";
        }
    }
}

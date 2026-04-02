package tests;

public enum BrowserType {
    CHROME("chrome"),
    FIREFOX("firefox"),
    EDGE("edge"),
    SAFARI("safari");

    private final String browserName;

    BrowserType(String browserName) {
        this.browserName = browserName;
    }

    public String getBrowserName() {
        return browserName;
    }

    public static BrowserType fromString(String browserName) {
        if (browserName == null) {
            return CHROME;
        }
        for (BrowserType browser : BrowserType.values()) {
            if (browser.browserName.equalsIgnoreCase(browserName)) {
                return browser;
            }
        }
        return CHROME;
    }
}

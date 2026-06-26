package com.company.training.factory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public final class PlaywrightManager {
    private PlaywrightManager() {}

    private static final ThreadLocal<Playwright> PLAYWRIGHT = new ThreadLocal<>();
    private static final ThreadLocal<Browser> BROWSER = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> CONTEXT = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE = new ThreadLocal<>();

    public static Playwright playwright() { return PLAYWRIGHT.get(); }
    public static Browser browser() { return BROWSER.get(); }
    public static BrowserContext context() { return CONTEXT.get(); }
    public static Page page() { return PAGE.get(); }

    public static void setPlaywright(Playwright value) { PLAYWRIGHT.set(value); }
    public static void setBrowser(Browser value) { BROWSER.set(value); }
    public static void setContext(BrowserContext value) { CONTEXT.set(value); }
    public static void setPage(Page value) { PAGE.set(value); }

    public static void removePageAndContext() { PAGE.remove(); CONTEXT.remove(); }
    public static void removeBrowserAndPlaywright() { BROWSER.remove(); PLAYWRIGHT.remove(); }
}

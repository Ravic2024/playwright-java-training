package com.company.training.base;

import com.company.training.factory.BrowserFactory;
import com.company.training.factory.PlaywrightManager;
import com.company.training.utils.ConfigLoader;
import com.company.training.utils.AllureUtils;
import com.microsoft.playwright.*;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public abstract class BaseTest {
    private static final Path TRACE_DIR = Paths.get("target", "traces");
    private static final Path VIDEO_DIR = Paths.get("target", "videos");

    @BeforeClass(alwaysRun = true)
    public void startThreadPlaywright() {
        Playwright playwright = Playwright.create();
        Browser browser = BrowserFactory.create(playwright,
                ConfigLoader.getInstance().getBrowser(),
                ConfigLoader.getInstance().isHeadless());
        PlaywrightManager.setPlaywright(playwright);
        PlaywrightManager.setBrowser(browser);
    }

    @BeforeMethod(alwaysRun = true)
    public void createIsolatedTestContext() throws Exception {
        Files.createDirectories(TRACE_DIR);
        Files.createDirectories(VIDEO_DIR);

        Browser.NewContextOptions options = new Browser.NewContextOptions()
                .setViewportSize(1440, 900)
                .setIgnoreHTTPSErrors(true);
        if (ConfigLoader.getInstance().isVideoEnabled()) {
            options.setRecordVideoDir(VIDEO_DIR).setRecordVideoSize(1280, 720);
        }

        BrowserContext context = PlaywrightManager.browser().newContext(options);
        Page page = context.newPage();
        page.setDefaultTimeout(ConfigLoader.getInstance().getDefaultTimeout());
        page.setDefaultNavigationTimeout(ConfigLoader.getInstance().getNavigationTimeout());
        page.onConsoleMessage(msg -> System.out.printf("[%s] %s%n", msg.type(), msg.text()));
        page.onPageError(error -> System.err.println("[PAGE ERROR] " + error));
        page.onRequestFailed(request -> System.err.println("[REQUEST FAILED] " + request.url()));

        if (ConfigLoader.getInstance().isTraceEnabled()) {
            context.tracing().start(new Tracing.StartOptions()
                    .setScreenshots(true).setSnapshots(true).setSources(true));
        }

        PlaywrightManager.setContext(context);
        PlaywrightManager.setPage(page);
    }

    @AfterMethod(alwaysRun = true)
    public void closeIsolatedTestContext(ITestResult result) {
        BrowserContext context = PlaywrightManager.context();
        if (context == null) return;
        String safeName = result.getMethod().getMethodName().replaceAll("[^a-zA-Z0-9._-]", "_");
        try {
            if (ConfigLoader.getInstance().isTraceEnabled()) {
                Path tracePath = TRACE_DIR.resolve(safeName + "-thread-" + Thread.currentThread().getId() + ".zip");
                context.tracing().stop(new Tracing.StopOptions().setPath(tracePath));
                if (result.getStatus() == ITestResult.FAILURE) {
                    AllureUtils.attachFile("Playwright trace", tracePath, "application/zip", ".zip");
                }
            }
        } catch (Exception e) {
            System.err.println("Trace save failed: " + e.getMessage());
        } finally {
            context.close();
            PlaywrightManager.removePageAndContext();
        }
    }

    @AfterClass(alwaysRun = true)
    public void stopThreadPlaywright() {
        try {
            if (PlaywrightManager.browser() != null) PlaywrightManager.browser().close();
        } finally {
            if (PlaywrightManager.playwright() != null) PlaywrightManager.playwright().close();
            PlaywrightManager.removeBrowserAndPlaywright();
        }
    }

    protected Page page() { return PlaywrightManager.page(); }
    protected BrowserContext context() { return PlaywrightManager.context(); }
    protected void open(String path) { page().navigate(ConfigLoader.getInstance().getBaseUrl() + path); }
}

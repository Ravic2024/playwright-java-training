package com.company.training.listeners;

import com.company.training.factory.PlaywrightManager;
import com.company.training.utils.AllureUtils;
import com.microsoft.playwright.Page;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Path;

public class AllureAttachmentListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        Page page = PlaywrightManager.page();
        if (page != null) {
            try {
                AllureUtils.attachPng("Failure screenshot", page.screenshot(
                        new Page.ScreenshotOptions().setFullPage(true)));
            } catch (Exception e) {
                System.err.println("Screenshot attachment failed: " + e.getMessage());
            }
        }
        String safeName = result.getMethod().getMethodName().replaceAll("[^a-zA-Z0-9._-]", "_");
        Path trace = Path.of("target", "traces", safeName + "-thread-" + Thread.currentThread().getId() + ".zip");
        AllureUtils.attachFile("Playwright trace", trace, "application/zip", ".zip");
    }
}

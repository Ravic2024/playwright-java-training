package com.company.training.tests;

import com.company.training.base.BaseTest;
import com.company.training.pages.DynamicElementsPage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Playwright Java Training")
@Feature("Module 2 - Fundamentals")
public class Module2FundamentalsTest extends BaseTest {

    @Test(description = "Demonstrate Playwright, Browser, BrowserContext and Page lifecycle")
    @Story("Object lifecycle and isolated BrowserContext")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyObjectLifecycleAndIsolation() {
        Allure.step("Open the home page", () -> open("/"));
        assertThat(page()).hasTitle("The Internet");
        Assert.assertNotNull(context(), "A BrowserContext must exist for this test");
        Assert.assertEquals(context().pages().size(), 1);
    }

    @Test(description = "Demonstrate locator identification, filtering and collection methods")
    @Story("Locator identification techniques")
    public void demonstrateLocatorTechniques() {
        open("/");

        Locator byText = page().getByText("Checkboxes", new Page.GetByTextOptions().setExact(true));
        Locator byRole = page().getByRole(com.microsoft.playwright.options.AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Dropdown"));
        Locator byCss = page().locator("a[href='/tables']");
        Locator byXpath = page().locator("xpath=//a[normalize-space()='Frames']");
        Locator allLinks = page().locator("ul li a");
        Locator filtered = allLinks.filter(new Locator.FilterOptions().setHasText("Dynamic"));

        assertThat(byText).isVisible();
        assertThat(byRole).isVisible();
        assertThat(byCss).hasText("Sortable Data Tables");
        assertThat(byXpath).isVisible();
        Assert.assertTrue(allLinks.count() > 30);
        Assert.assertTrue(filtered.count() >= 2);
        Assert.assertFalse(allLinks.first().innerText().isBlank());
        Assert.assertFalse(allLinks.last().innerText().isBlank());
        Assert.assertFalse(allLinks.nth(5).innerText().isBlank());
    }

    @Test(description = "Demonstrate Playwright auto-waiting and web-first assertions")
    @Story("Auto-waiting and assertions")
    @Severity(SeverityLevel.BLOCKER)
    public void verifyAutoWaitingAndAssertions() {
        open("/dynamic_loading/2");
        DynamicElementsPage dynamic = new DynamicElementsPage(page());

        dynamic.startButton().click();

        // No Thread.sleep: assertThat retries until the dynamically added element is visible.
        assertThat(dynamic.loadedText()).isVisible();
        assertThat(dynamic.loadedText()).hasText("Hello World!");
        assertThat(page()).hasURL("https://the-internet.herokuapp.com/dynamic_loading/2");
    }
}

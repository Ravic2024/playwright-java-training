package com.company.training.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class DynamicElementsPage {
    private final Page page;
    public DynamicElementsPage(Page page) { this.page = page; }

    public Locator startButton() { return page.getByRole(com.microsoft.playwright.options.AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Start")); }
    public Locator loadedText() { return page.locator("#finish h4"); }

    public Locator dynamicCheckbox() { return page.locator("#checkbox input"); }
    public Locator removeAddButton() { return page.locator("#checkbox-example button"); }
    public Locator message() { return page.locator("#message"); }
    public Locator dynamicInput() { return page.locator("#input-example input"); }
    public Locator enableDisableButton() { return page.locator("#input-example button"); }
}

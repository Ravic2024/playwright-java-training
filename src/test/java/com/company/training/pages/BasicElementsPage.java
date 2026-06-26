package com.company.training.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

import java.nio.file.Path;
import java.util.List;

public class BasicElementsPage {
    private final Page page;
    public BasicElementsPage(Page page) { this.page = page; }

    public Locator checkboxes() { return page.locator("#checkboxes input[type='checkbox']"); }
    public void setCheckbox(int index, boolean checked) {
        Locator box = checkboxes().nth(index);
        if (checked) box.check(); else box.uncheck();
    }

    public Locator dropdown() { return page.locator("#dropdown"); }
    public void selectDropdownByValue(String value) { dropdown().selectOption(value); }
    public void selectDropdownByLabel(String label) { dropdown().selectOption(new SelectOption().setLabel(label)); }

    public Locator numberInput() { return page.locator("input[type='number']"); }
    public void enterNumber(String value) { numberInput().fill(value); }

    public Locator addButton() { return page.getByText("Add Element"); }
    public Locator deleteButtons() { return page.locator("button.added-manually"); }
    public void addElements(int count) { for (int i = 0; i < count; i++) addButton().click(); }

    public Locator fileInput() { return page.locator("#file-upload"); }
    public Locator uploadButton() { return page.locator("#file-submit"); }
    public void upload(Path file) { fileInput().setInputFiles(file); uploadButton().click(); }

    public List<String> allLinkTexts() { return page.locator("a").allTextContents(); }
}

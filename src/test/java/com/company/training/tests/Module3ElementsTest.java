package com.company.training.tests;

import com.company.training.base.BaseTest;
import com.company.training.pages.BasicElementsPage;
import com.company.training.pages.DynamicElementsPage;
import com.company.training.pages.TablePage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Playwright Java Training")
@Feature("Module 3 - Standard and Dynamic Web Elements")
public class Module3ElementsTest extends BaseTest {

    @Test
    @Story("Checkboxes")
    public void handleCheckboxes() {
        open("/checkboxes");
        BasicElementsPage elements = new BasicElementsPage(page());

        elements.setCheckbox(0, true);
        elements.setCheckbox(1, false);

        assertThat(elements.checkboxes().nth(0)).isChecked();
        assertThat(elements.checkboxes().nth(1)).not().isChecked();
    }

    @Test
    @Story("Dropdown")
    public void handleDropdown() {
        open("/dropdown");
        BasicElementsPage elements = new BasicElementsPage(page());

        elements.selectDropdownByLabel("Option 2");
        assertThat(elements.dropdown()).hasValue("2");
    }

    @Test
    @Story("Number input and keyboard")
    public void handleInputField() {
        open("/inputs");
        BasicElementsPage elements = new BasicElementsPage(page());

        elements.enterNumber("25");
        assertThat(elements.numberInput()).hasValue("25");
        elements.numberInput().press("ArrowUp");
        assertThat(elements.numberInput()).hasValue("26");
    }

    @Test
    @Story("Dynamic add and remove elements")
    public void handleDynamicElementCollection() {
        open("/add_remove_elements/");
        BasicElementsPage elements = new BasicElementsPage(page());

        elements.addElements(3);
        assertThat(elements.deleteButtons()).hasCount(3);
        elements.deleteButtons().nth(1).click();
        assertThat(elements.deleteButtons()).hasCount(2);
    }

    @Test
    @Story("Dynamic controls")
    public void handleAsynchronousControls() {
        open("/dynamic_controls");
        DynamicElementsPage dynamic = new DynamicElementsPage(page());

        dynamic.removeAddButton().click();
        assertThat(dynamic.message()).hasText("It's gone!");
        assertThat(dynamic.dynamicCheckbox()).not().isAttached();

        assertThat(dynamic.dynamicInput()).isDisabled();
        dynamic.enableDisableButton().click();
        assertThat(dynamic.dynamicInput()).isEnabled();
        dynamic.dynamicInput().fill("Playwright Java");
        assertThat(dynamic.dynamicInput()).hasValue("Playwright Java");
    }

    @Test
    @Story("File upload")
    public void uploadAFile() {
        open("/upload");
        BasicElementsPage elements = new BasicElementsPage(page());
        Path file = Path.of("src", "test", "resources", "files", "sample-upload.txt");

        elements.upload(file);
        assertThat(page().locator("#uploaded-files")).hasText("sample-upload.txt");
    }

    @Test
    @Story("WebTable")
    @Severity(SeverityLevel.CRITICAL)
    public void handleSortableWebTable() {
        open("/tables");
        TablePage table = new TablePage(page());

        Assert.assertEquals(table.rowCount(), 4);
        Assert.assertEquals(table.columnCount(), 6);
        Assert.assertTrue(table.headerTexts().contains("Email"));
        Assert.assertEquals(table.cellText(0, 1), "John");

        assertThat(table.rowContaining("jdoe@hotmail.com")).hasCount(1);
        Assert.assertEquals(table.rowContaining("jdoe@hotmail.com").locator("td").nth(0).innerText(), "Doe");

        List<String> emails = table.columnValues(2);
        Assert.assertTrue(emails.contains("jdoe@hotmail.com"));
    }
}

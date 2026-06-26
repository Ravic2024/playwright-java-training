package com.company.training.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

public class TablePage {
    private final Page page;
    private final Locator table;
    public TablePage(Page page) {
        this.page = page;
        this.table = page.locator("#table1");
    }

    public Locator headers() { return table.locator("thead th"); }
    public Locator rows() { return table.locator("tbody tr"); }
    public int rowCount() { return rows().count(); }
    public int columnCount() { return headers().count(); }
    public List<String> headerTexts() { return headers().allTextContents(); }
    public String cellText(int rowIndex, int columnIndex) {
        return rows().nth(rowIndex).locator("td").nth(columnIndex).innerText().trim();
    }
    public Locator rowContaining(String uniqueText) {
        return rows().filter(new Locator.FilterOptions().setHasText(uniqueText));
    }
    public void clickActionInRow(String uniqueText, String actionText) {
        rowContaining(uniqueText).getByText(actionText, new Locator.GetByTextOptions().setExact(true)).click();
    }
    public List<String> columnValues(int zeroBasedColumn) {
        return rows().locator("td:nth-child(" + (zeroBasedColumn + 1) + ")").allTextContents();
    }
}

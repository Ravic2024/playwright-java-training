package com.company.training.pages;

import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.MouseButton;

import java.nio.file.Path;

public class AdvancedInteractionsPage {
    private final Page page;
    public AdvancedInteractionsPage(Page page) { this.page = page; }

    public Locator alertButton(String text) { return page.getByText(text, new Page.GetByTextOptions().setExact(true)); }
    public Locator result() { return page.locator("#result"); }

    public Page openNewWindow() {
        return page.waitForPopup(() -> page.getByText("Click Here").click());
    }

    public Locator hoverFigure(int index) { return page.locator(".figure").nth(index); }
    public Locator hoverCaption(int index) { return hoverFigure(index).locator(".figcaption"); }

    public void dragSourceToTarget() { page.locator("#column-a").dragTo(page.locator("#column-b")); }
    public void rightClickContextArea() { page.locator("#hot-spot").click(new Locator.ClickOptions().setButton(MouseButton.RIGHT)); }
    public void pressKey(String key) { page.locator("body").press(key); }
    public Locator keyResult() { return page.locator("#result"); }

    public Locator slider() { return page.locator("input[type='range']"); }
    public Locator sliderValue() { return page.locator("#range"); }
    public void moveSliderRight(int times) { slider().focus(); for (int i = 0; i < times; i++) slider().press("ArrowRight"); }

    public Download downloadFirstFile() {
        return page.waitForDownload(() -> page.locator(".example a").first().click());
    }
    public Path saveDownload(Download download, Path target) { download.saveAs(target); return target; }
}

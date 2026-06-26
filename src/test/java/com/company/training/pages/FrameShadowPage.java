package com.company.training.pages;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class FrameShadowPage {
    private final Page page;
    public FrameShadowPage(Page page) { this.page = page; }

    public FrameLocator editorFrame() { return page.frameLocator("#mce_0_ifr"); }
    public Locator editorBody() { return editorFrame().locator("#tinymce"); }
    public void replaceEditorText(String text) { editorBody().fill(text); }

    public Locator nestedFrameText(String frameName) {
        return page.frameLocator("frame[name='frame-top']")
                .frameLocator("frame[name='frame-" + frameName + "']")
                .locator("body");
    }

    // Playwright CSS/text locators pierce open shadow roots automatically.
    public Locator shadowParagraphs() { return page.locator("my-paragraph").locator("p"); }
}

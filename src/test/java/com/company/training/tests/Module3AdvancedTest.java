package com.company.training.tests;

import com.company.training.base.BaseTest;
import com.company.training.pages.AdvancedInteractionsPage;
import com.company.training.pages.FrameShadowPage;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Playwright Java Training")
@Feature("Module 3 - Frames, Shadow DOM and Advanced Interactions")
public class Module3AdvancedTest extends BaseTest {

    @Test
    @Story("iFrame")
    public void handleWysiwygIframe() {
        open("/iframe");
        FrameShadowPage frames = new FrameShadowPage(page());
        frames.replaceEditorText("Playwright Java inside an iframe");
        assertThat(frames.editorBody()).hasText("Playwright Java inside an iframe");
    }

    @Test
    @Story("Nested frames")
    public void handleNestedFrames() {
        open("/nested_frames");
        FrameShadowPage frames = new FrameShadowPage(page());
        assertThat(frames.nestedFrameText("left")).containsText("LEFT");
        assertThat(frames.nestedFrameText("middle")).containsText("MIDDLE");
        assertThat(frames.nestedFrameText("right")).containsText("RIGHT");
    }

    @Test
    @Story("Open Shadow DOM")
    public void handleOpenShadowDom() {
        open("/shadowdom");
        FrameShadowPage shadow = new FrameShadowPage(page());
        assertThat(shadow.shadowParagraphs()).hasCount(2);
        Assert.assertTrue(shadow.shadowParagraphs().first().innerText().contains("Let's have some different text!"));
    }

    @Test
    @Story("JavaScript dialogs")
    public void handleAlertConfirmAndPrompt() {
        open("/javascript_alerts");
        AdvancedInteractionsPage advanced = new AdvancedInteractionsPage(page());

        page().onceDialog(dialog -> dialog.accept());
        advanced.alertButton("Click for JS Alert").click();
        assertThat(advanced.result()).hasText("You successfully clicked an alert");

        page().onceDialog(dialog -> dialog.dismiss());
        advanced.alertButton("Click for JS Confirm").click();
        assertThat(advanced.result()).hasText("You clicked: Cancel");

        page().onceDialog(dialog -> dialog.accept("Playwright Java"));
        advanced.alertButton("Click for JS Prompt").click();
        assertThat(advanced.result()).hasText("You entered: Playwright Java");
    }

    @Test
    @Story("New window and popup")
    public void handleNewWindow() {
        open("/windows");
        AdvancedInteractionsPage advanced = new AdvancedInteractionsPage(page());
        Page child = advanced.openNewWindow();
        child.waitForLoadState();
        assertThat(child.locator("h3")).hasText("New Window");
        child.close();
        assertThat(page().locator("h3")).hasText("Opening a new window");
    }

    @Test
    @Story("Hover")
    public void handleHoverMenu() {
        open("/hovers");
        AdvancedInteractionsPage advanced = new AdvancedInteractionsPage(page());
        advanced.hoverFigure(0).hover();
        assertThat(advanced.hoverCaption(0)).isVisible();
        assertThat(advanced.hoverCaption(0)).containsText("user1");
    }

    @Test
    @Story("Context click and dialog")
    public void handleRightClick() {
        open("/context_menu");
        AdvancedInteractionsPage advanced = new AdvancedInteractionsPage(page());
        final String[] message = new String[1];
        page().onceDialog(dialog -> { message[0] = dialog.message(); dialog.accept(); });
        advanced.rightClickContextArea();
        Assert.assertEquals(message[0], "You selected a context menu");
    }

    @Test
    @Story("Keyboard")
    public void handleKeyboardPress() {
        open("/key_presses");
        AdvancedInteractionsPage advanced = new AdvancedInteractionsPage(page());
        advanced.pressKey("Escape");
        assertThat(advanced.keyResult()).hasText("You entered: ESCAPE");
    }

    @Test
    @Story("Slider")
    public void handleSlider() {
        open("/horizontal_slider");
        AdvancedInteractionsPage advanced = new AdvancedInteractionsPage(page());
        advanced.moveSliderRight(3);
        assertThat(advanced.sliderValue()).hasText("1.5");
    }

    @Test
    @Story("Drag and drop")
    public void handleDragAndDrop() {
        open("/drag_and_drop");
        AdvancedInteractionsPage advanced = new AdvancedInteractionsPage(page());
        advanced.dragSourceToTarget();
        assertThat(page().locator("#column-a header")).hasText("B");
    }

    @Test
    @Story("File download")
    public void handleFileDownload() throws Exception {
        open("/download");
        AdvancedInteractionsPage advanced = new AdvancedInteractionsPage(page());
        Download download = advanced.downloadFirstFile();
        Files.createDirectories(Path.of("target", "downloads"));
        Path saved = advanced.saveDownload(download, Path.of("target", "downloads", download.suggestedFilename()));
        Assert.assertTrue(Files.exists(saved));
    }
}

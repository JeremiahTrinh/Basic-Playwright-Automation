package com.cognizant.pw;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckboxPage {
    private final Page page;

    // Locators
    private Locator heading() {
        return page.getByRole(AriaRole.HEADING);
    }

    private List<Locator> checkboxes() {
        return page.locator(".form#checkboxes").locator("input[type=checkbox]").all();
    }

    public CheckboxPage(Page page) {
        this.page = page;
    }

    public void checkAllBoxes() {
        for(Locator checkbox : checkboxes()) {
            if (!checkbox.isChecked()) {
                checkbox.check();
            }
        }
    }

    public void uncheckAllBoxes() {
        for(Locator checkbox : checkboxes()) {
            if (checkbox.isChecked()) {
                checkbox.uncheck();
            }
        }
    }

    public void assertIsDisplayed() {
        assertThat(heading()).hasText("Checkboxes");
        for(Locator checkbox : checkboxes()) {
            assertThat(checkbox).isVisible();
        }
    }

    public void assertAllBoxesChecked() {
        for(Locator checkbox : checkboxes()) {
           assertThat(checkbox).isChecked();
        }
    }

    public void assertAllBoxesUnchecked() {
        for(Locator checkbox : checkboxes()) {
            assertThat(checkbox).not().isChecked();
        }
    }
}

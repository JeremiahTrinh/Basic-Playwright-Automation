package com.cognizant.pw;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DynamicPage {
	private final Page page;

	// Locators
    private Locator heading() {
        return page.getByRole(AriaRole.HEADING);
    }

	private Locator dynamicExample1() {
		return page.getByText("Example 1: Element on page that is hidden");
	}

	private Locator dynamicExample2() {
        return page.getByText("Example 2: Element rendered after the fact");
	}

	public DynamicPage(Page page) {
        this.page = page;
    }

    public DynamicPageExample1 navigate1() {
        dynamicExample1().click();
        return new DynamicPageExample1(page);
    }

    public DynamicPageExample2 navigate2() {
        dynamicExample2().click();
        return new DynamicPageExample2(page);
    }

    public void assertIsDisplayed() {
        assertThat(heading()).containsText("Dynamically Loaded Page Elements");
        assertThat(heading()).isVisible();
        assertThat(dynamicExample1()).isVisible();
        assertThat(dynamicExample2()).isVisible();
    }
}
package com.cognizant.pw;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CheckboxTest extends BaseTest {

    private CheckboxPage checkboxPage;

    @BeforeEach
    void setupPage() {
        navigateTo("/checkboxes");
        checkboxPage = new CheckboxPage(page);
    }

    @Test
    @DisplayName("Check All Boxes")
    void testCheckBoxes() {
        checkboxPage.assertIsDisplayed();
        checkboxPage.checkAllBoxes();
        checkboxPage.assertAllBoxesChecked();
    }

    @Test
    @DisplayName("Uncheck All Boxes")
    void testUncheckBoxes() {
        checkboxPage.assertIsDisplayed();
        checkboxPage.uncheckAllBoxes();
        checkboxPage.assertAllBoxesUnchecked();
    }
}

package com.example.unit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ToastTests {

    private Toast toast;

    @BeforeAll
    public static void initAll() {
        // Initialization before all tests, if needed
    }

    @AfterAll
    public static void tearDownAll() {
        // Cleanup after all tests, if needed
    }

    @BeforeEach
    public void setUp() {
        toast = new Toast("Test Message");
    }

    @AfterEach
    public void tearDown() {
        toast = null;
    }

    @Test
    public void testToastCreation() {
        assertEquals("Test Message", toast.getMessage());
        assertNotEquals("Test asdf", toast.getMessage());
    }

    @Test
    public void testToastMessageChange() {
        assertEquals("Test Method", toast.testMethod());
        Toast mockToast = org.mockito.Mockito.mock(Toast.class);
        when(mockToast.testMethod()).thenReturn("Hello");
        assertEquals("Hello", mockToast.testMethod());
    }

    @Test
    public void testSetMessage() {
        toast.setMessage("New Message");
        assertEquals("New Message", toast.getMessage());
    }
}

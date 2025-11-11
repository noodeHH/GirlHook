package com.lynnette.girlhook.constants;

/**
 * Constants for UI configuration and animation settings.
 */
public final class UIConstants {
    
    // Animation constants
    public static final int MOVE_STEP_PIXELS = 1;
    public static final int MOVE_INTERVAL_MS = 20;
    public static final int MAX_OFFSET_PIXELS = 1250;
    public static final int MIN_OFFSET_PIXELS = -300;
    
    // Interval settings
    public static final int DEFAULT_INTERVAL_MS = 200;
    public static final int MIN_INTERVAL_MS = 1;
    
    // Test data constants
    public static final int INNER_STRUCT_TEST_VALUE = 99999;
    public static final char TEST_CHAR_A = 'A';
    public static final char TEST_CHAR_B = 'B';
    public static final char TEST_CHAR_C = 'C';
    public static final short TEST_SHORT = 30000;
    public static final byte TEST_BYTE = 127;
    public static final long TEST_LONG = 11111111111L;
    public static final int TEST_INT = 1;
    public static final float TEST_FLOAT = 2.1F;
    public static final double TEST_DOUBLE = 3.3;
    
    private UIConstants() {
        // Prevent instantiation
        throw new AssertionError("Cannot instantiate constants class");
    }
}

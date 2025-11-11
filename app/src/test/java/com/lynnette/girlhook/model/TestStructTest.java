package com.lynnette.girlhook.model;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for TestStruct model class.
 */
public class TestStructTest {
    
    @Test
    public void testConstructorInitializesAllFields() {
        InnerStruct innerStruct = new InnerStruct(999);
        TestStruct struct = new TestStruct(
            1, 2.5f, 3.7, 'X', (short) 100, (byte) 10,
            123456L, true, innerStruct, "str1", "str2"
        );
        
        assertEquals(1, struct.tint);
        assertEquals(2.5f, struct.tfloat, 0.001f);
        assertEquals(3.7, struct.tdouble, 0.001);
        assertEquals('X', struct.tchar);
        assertEquals((short) 100, struct.tshort);
        assertEquals((byte) 10, struct.tbyte);
        assertEquals(123456L, struct.tlong);
        assertTrue(struct.tboolean);
        assertNotNull(struct.innerStruct);
        assertEquals(999, struct.innerStruct.getValue());
    }
    
    @Test
    public void testStringArrayInitialization() {
        InnerStruct innerStruct = new InnerStruct(1);
        TestStruct struct = new TestStruct(
            0, 0f, 0.0, 'A', (short) 0, (byte) 0,
            0L, false, innerStruct, "first", "second"
        );
        
        assertNotNull(struct.stringArray);
        assertEquals(2, struct.stringArray.length);
        assertEquals("first", struct.stringArray[0]);
        assertEquals("second", struct.stringArray[1]);
    }
    
    @Test
    public void testBooleanFalse() {
        InnerStruct innerStruct = new InnerStruct(1);
        TestStruct struct = new TestStruct(
            0, 0f, 0.0, 'A', (short) 0, (byte) 0,
            0L, false, innerStruct, "a", "b"
        );
        
        assertFalse(struct.tboolean);
    }
}

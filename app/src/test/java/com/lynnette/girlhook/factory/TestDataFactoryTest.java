package com.lynnette.girlhook.factory;

import com.lynnette.girlhook.constants.UIConstants;
import com.lynnette.girlhook.model.InnerStruct;
import com.lynnette.girlhook.model.TestStruct;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

/**
 * Unit tests for TestDataFactory.
 */
public class TestDataFactoryTest {
    
    @Test
    public void testCreateInnerStruct() {
        InnerStruct struct = TestDataFactory.createInnerStruct();
        assertNotNull(struct);
        assertEquals(UIConstants.INNER_STRUCT_TEST_VALUE, struct.getValue());
    }
    
    @Test
    public void testCreateTestStruct() {
        TestStruct struct = TestDataFactory.createTestStruct(UIConstants.TEST_CHAR_A);
        assertNotNull(struct);
        assertEquals(UIConstants.TEST_CHAR_A, struct.tchar);
        assertEquals(UIConstants.TEST_INT, struct.tint);
        assertEquals(UIConstants.TEST_FLOAT, struct.tfloat, 0.001f);
        assertEquals(UIConstants.TEST_DOUBLE, struct.tdouble, 0.001);
        assertNotNull(struct.innerStruct);
    }
    
    @Test
    public void testCreateTestStructArray() {
        TestStruct[] array = TestDataFactory.createTestStructArray();
        assertNotNull(array);
        assertEquals(2, array.length);
        assertEquals(UIConstants.TEST_CHAR_B, array[0].tchar);
        assertEquals(UIConstants.TEST_CHAR_C, array[1].tchar);
    }
    
    @Test
    public void testCreateDoubleArray() {
        double[] array = TestDataFactory.createDoubleArray();
        assertNotNull(array);
        assertEquals(2, array.length);
        assertEquals(2.2, array[0], 0.001);
        assertEquals(3.3, array[1], 0.001);
    }
    
    @Test
    public void testCreateStringArray() {
        String[] array = TestDataFactory.createStringArray();
        assertNotNull(array);
        assertEquals(2, array.length);
        assertEquals("测试用例1", array[0]);
        assertEquals("测试用例2", array[1]);
    }
    
    @Test
    public void testCreateStringList() {
        List<String> list = TestDataFactory.createStringList();
        assertNotNull(list);
        assertEquals(2, list.size());
        assertEquals("列表测试1", list.get(0));
        assertEquals("列表测试2", list.get(1));
    }
}

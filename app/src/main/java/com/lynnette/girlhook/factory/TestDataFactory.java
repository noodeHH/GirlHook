package com.lynnette.girlhook.factory;

import com.lynnette.girlhook.constants.UIConstants;
import com.lynnette.girlhook.model.InnerStruct;
import com.lynnette.girlhook.model.TestStruct;

import java.util.ArrayList;
import java.util.List;

/**
 * Factory class for creating test data objects.
 * Centralizes test data creation for better maintainability.
 */
public class TestDataFactory {
    
    /**
     * Create a test InnerStruct with default value.
     */
    public static InnerStruct createInnerStruct() {
        return new InnerStruct(UIConstants.INNER_STRUCT_TEST_VALUE);
    }
    
    /**
     * Create a test TestStruct with specified character.
     */
    public static TestStruct createTestStruct(char testChar) {
        InnerStruct innerStruct = createInnerStruct();
        return new TestStruct(
            UIConstants.TEST_INT,
            UIConstants.TEST_FLOAT,
            UIConstants.TEST_DOUBLE,
            testChar,
            UIConstants.TEST_SHORT,
            UIConstants.TEST_BYTE,
            UIConstants.TEST_LONG,
            false,
            innerStruct,
            "测试str1",
            "测试str2"
        );
    }
    
    /**
     * Create an array of test TestStruct objects.
     */
    public static TestStruct[] createTestStructArray() {
        TestStruct struct1 = createTestStruct(UIConstants.TEST_CHAR_B);
        TestStruct struct2 = createTestStruct(UIConstants.TEST_CHAR_C);
        return new TestStruct[]{struct1, struct2};
    }
    
    /**
     * Create a test double array.
     */
    public static double[] createDoubleArray() {
        return new double[]{2.2, 3.3};
    }
    
    /**
     * Create a test string array.
     */
    public static String[] createStringArray() {
        return new String[]{"测试用例1", "测试用例2"};
    }
    
    /**
     * Create a test list of strings.
     */
    public static List<String> createStringList() {
        List<String> list = new ArrayList<>();
        list.add("列表测试1");
        list.add("列表测试2");
        return list;
    }
}

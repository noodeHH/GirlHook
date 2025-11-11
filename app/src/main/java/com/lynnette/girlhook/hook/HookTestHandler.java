package com.lynnette.girlhook.hook;

import android.util.Log;
import com.lynnette.girlhook.model.InnerStruct;
import com.lynnette.girlhook.model.TestStruct;

import java.util.List;

/**
 * Handler for hooking and testing Java methods.
 * Provides both instance and static method examples for the GirlHook framework.
 */
public class HookTestHandler {
    
    private static final String TAG = "HookTestHandler";
    
    private int instanceCallCount = 0;
    private static int staticCallCount = 0;
    
    /**
     * Test method for dynamic hooking with complex parameters.
     * 
     * @param structTest Test structure containing various primitive types
     * @param doubleArrayTest Array of doubles
     * @param stringArrayTest Array of strings
     * @param structArray Array of TestStruct objects
     * @param listTest List of strings
     * @param modTest Modification test string
     * @return The modified test structure
     */
    public TestStruct loopFunction(TestStruct structTest, double[] doubleArrayTest, 
                                   String[] stringArrayTest, TestStruct[] structArray, 
                                   List<String> listTest, String modTest) {
        instanceCallCount++;
        
        logArrayContent(doubleArrayTest, stringArrayTest);
        logListContent(listTest);
        logStructContent(structTest);
        logStructArrayContent(structArray);
        Log.d(TAG, "Modification test string: " + modTest);
        
        return structTest;
    }
    
    /**
     * Test method for static hooking with multiple parameters.
     * 
     * @param x2 Long parameter in x2 register
     * @param x3 Int parameter in x3 register
     * @param x4 Int parameter in x4 register
     * @param x5 Int parameter in x5 register
     * @param x6 Int parameter in x6 register
     * @param x7 Int parameter in x7 register
     * @param v0 Double parameter in v0 register
     * @param v1 Double parameter in v1 register
     * @param v2 Double parameter in v2 register
     * @param v3 Double parameter in v3 register
     * @param v4 Double parameter in v4 register
     * @param v5 Double parameter in v5 register
     * @param v6 Double parameter in v6 register
     * @param v7 Double parameter in v7 register
     * @param stackV1 Long parameter on stack
     * @param stackV2 Long parameter on stack
     * @return false by default
     */
    public static boolean loopFunctionStatic(long x2, int x3, int x4, int x5, int x6, int x7,
                                             double v0, double v1, double v2, double v3,
                                             double v4, double v5, double v6, double v7,
                                             long stackV1, long stackV2) {
        staticCallCount++;
        return false;
    }
    
    /**
     * Simple test method for caller testing (instance method).
     */
    public int testCaller(int input) {
        return input + 1;
    }
    
    /**
     * Simple test method for caller testing (static method).
     */
    public static int testCallerStatic(int input) {
        return input + 2;
    }
    
    public int getInstanceCallCount() {
        return instanceCallCount;
    }
    
    public static int getStaticCallCount() {
        return staticCallCount;
    }
    
    public String getInstanceInputParameter(TestStruct structTest) {
        return "入参：0x" + Long.toHexString(structTest.tlong);
    }
    
    public static String getStaticInputParameter(long x2) {
        return "入参：0x" + Long.toHexString(x2);
    }
    
    private void logArrayContent(double[] doubleArray, String[] stringArray) {
        if (doubleArray != null && doubleArray.length >= 2) {
            Log.d(TAG, String.format("Double Array - index0:%f index1:%f", 
                doubleArray[0], doubleArray[1]));
        }
        
        if (stringArray != null && stringArray.length >= 2) {
            Log.d(TAG, String.format("String Array - index0:%s index1:%s", 
                stringArray[0], stringArray[1]));
        }
    }
    
    private void logListContent(List<String> list) {
        if (list != null && list.size() >= 2) {
            Log.d(TAG, String.format("List Test - %s %s", list.get(0), list.get(1)));
        }
    }
    
    private void logStructContent(TestStruct struct) {
        if (struct != null && struct.tboolean) {
            Log.d(TAG, String.format(
                "LoopFunction Struct - int %d float %f double %f byte %d short %d char %c long %d",
                struct.tint, struct.tfloat, struct.tdouble, struct.tbyte, 
                struct.tshort, struct.tchar, struct.tlong));
        }
    }
    
    private void logStructArrayContent(TestStruct[] structArray) {
        if (structArray != null && structArray.length >= 2) {
            Log.d(TAG, String.format("Struct Array - index0 %d   index1 %d", 
                structArray[0].tint, structArray[1].tint));
        }
    }
}

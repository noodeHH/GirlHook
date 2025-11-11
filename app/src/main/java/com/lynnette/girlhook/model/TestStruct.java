package com.lynnette.girlhook.model;

/**
 * Test structure for demonstrating various Java primitive types and nested objects.
 * Used for testing jObject manipulation in the GirlHook framework.
 */
public class TestStruct {
    public int tint;
    public float tfloat;
    public double tdouble;
    public char tchar;
    public short tshort;
    public byte tbyte;
    public long tlong;
    public boolean tboolean;

    public InnerStruct innerStruct;
    public String[] stringArray;

    public TestStruct(int tint, float tfloat, double tdouble, char tchar, short tshort, byte tbyte,
                      long tlong, boolean tboolean, InnerStruct innerStruct, String str1, String str2) {
        this.tint = tint;
        this.tfloat = tfloat;
        this.tdouble = tdouble;
        this.tchar = tchar;
        this.tshort = tshort;
        this.tbyte = tbyte;
        this.tlong = tlong;
        this.tboolean = tboolean;
        this.innerStruct = innerStruct;
        this.stringArray = new String[]{str1, str2};
    }
}

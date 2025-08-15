package com.codingtest.stringmanipulation;

public class StageResult {

    public final String result;
    public final boolean isChanged;
    public final String reason;

    StageResult(String result, boolean isChanged, String reason) {
        this.result = result;
        this.isChanged = isChanged;
        this.reason = reason;
    }
}

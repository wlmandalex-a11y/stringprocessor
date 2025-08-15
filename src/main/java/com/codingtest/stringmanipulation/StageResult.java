package com.codingtest.stringmanipulation;

public class StageResult {

    public final String result;
    public final boolean changed;
    public final String reason;

    StageResult(String result, boolean changed, String reason) {
        this.result = result;
        this.changed = changed;
        this.reason = reason;
    }
}
}

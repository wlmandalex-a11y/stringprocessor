package com.codingtest.stringmanipulation;

@FunctionalInterface
public interface SubStrHandler {

    String handleBlock(char c, int count, StringBuilder sb);
}

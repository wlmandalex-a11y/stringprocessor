package com.codingtest.stringmanipulation;

@FunctionalInterface
public interface SubStrHandler {

    String handleBlock(char ch, int count, StringBuilder sb);
}

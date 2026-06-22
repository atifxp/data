package com.example.aoppractice.util;

public class LoggerUtil {

    public static void logStart(String methodName) {
        System.out.println("LoggerUtil: Starting method " + methodName);
    }

    public static void logEnd(String methodName) {
        System.out.println("LoggerUtil: Ending method " + methodName);
    }
}
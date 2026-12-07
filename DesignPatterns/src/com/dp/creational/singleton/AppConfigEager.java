package com.dp.creational.singleton;

/**
 * Eager Initialization
 */
public class AppConfigEager {

    private static final AppConfigEager INSTANCE = new AppConfigEager();

    private AppConfigEager() {
        System.out.println("AppConfigEager initialized");
    }

    public static AppConfigEager getInstance() {
        return INSTANCE;
    }

}

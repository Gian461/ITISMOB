package com.itismob.s02.lucas.gian.carlo.mco;

public class UserSession {
    public static String degreeProgram = "";

    public static void reset() {
        // Clear out any user data upon logout
        degreeProgram = "";
    }
}
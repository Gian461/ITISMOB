package com.itismob.s02.lucas.gian.carlo.mco;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * In-memory "current user" for the prototype (no database).
 * The defaults let the directory show recommendations even if you jump
 * straight from Login; the Verification screen overwrites them.
 */
public final class UserSession {

    public static String email = "";
    public static String idNumber = "";
    public static String degreeProgram = "BS Computer Science";
    public static Set<String> interests = new LinkedHashSet<>(Arrays.asList("Tech"));
    public static boolean facebookLinked = false;
    public static String facebookAccount = "";

    /** Back to the demo defaults (used on logout). */
    public static void reset() {
        email = "";
        idNumber = "";
        degreeProgram = "BS Computer Science";
        interests = new LinkedHashSet<>(Arrays.asList("Tech"));
        facebookLinked = false;
        facebookAccount = "";
    }

    private UserSession() { }
}

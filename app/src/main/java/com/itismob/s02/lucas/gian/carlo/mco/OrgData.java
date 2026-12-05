package com.itismob.s02.lucas.gian.carlo.mco;

import android.graphics.Color;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/** Hard-coded sample organizations + search / filter / recommendation logic. */
public final class OrgData {

    public static final String TAG_ACADEMIC = "Academic";
    public static final String TAG_TECH = "Tech";
    public static final String TAG_ARTS = "Arts & Culture";
    public static final String TAG_SPORTS = "Sports";
    public static final String TAG_SERVICE = "Community Service";
    public static final String TAG_SPECIAL = "Special Interest";

    public static final String[] TAGS = {
            TAG_ACADEMIC, TAG_TECH, TAG_ARTS, TAG_SPORTS, TAG_SERVICE, TAG_SPECIAL
    };

    private static final int MAX_RECOMMENDED = 5;
    private static final List<Organization> ALL = new ArrayList<>();

    static {
        ALL.add(org(1, "Animo Coders Guild",
                "Weekly coding workshops, hackathons, and peer mentoring for aspiring developers.",
                "#006A3B", 240,
                tags(TAG_TECH, TAG_ACADEMIC),
                programs("BS Computer Science", "BS Software Technology", "BS Information Systems")));
        ALL.add(org(2, "Lasallian Robotics Society",
                "Design, build, and compete with robots in national and international events.",
                "#1565C0", 96,
                tags(TAG_TECH, TAG_ACADEMIC),
                programs("BS Computer Engineering", "BS Electronics and Communications Engineering")));
        ALL.add(org(3, "Data & Analytics Circle",
                "Study groups, Kaggle nights, and industry talks on data science and analytics.",
                "#6A1B9A", 130,
                tags(TAG_ACADEMIC, TAG_TECH),
                programs("BS Computer Science", "BS Information Systems", "BS Marketing Management")));
        ALL.add(org(4, "Game Development Studio",
                "Make games together: art, design, programming, and an annual game jam.",
                "#E65100", 118,
                tags(TAG_TECH, TAG_SPECIAL),
                programs("BS Computer Science", "BS Software Technology")));
        ALL.add(org(5, "Future Accountants Association",
                "Board exam prep, firm visits, and case competitions for accountancy students.",
                "#00695C", 175,
                tags(TAG_ACADEMIC),
                programs("BS Accountancy")));
        ALL.add(org(6, "Marketing Management Association",
                "Brand challenges, networking nights, and marketing mentorship programs.",
                "#AD1457", 150,
                tags(TAG_ACADEMIC),
                programs("BS Marketing Management")));
        ALL.add(org(7, "Pre-Med Biology Society",
                "Lab immersions, med school panels, and review sessions for biology majors.",
                "#2E7D32", 88,
                tags(TAG_ACADEMIC, TAG_SERVICE),
                programs("BS Biology", "BS Psychology")));
        ALL.add(org(8, "Animo Ultimate Frisbee Club",
                "Beginner-friendly training and inter-university tournaments all year round.",
                "#0277BD", 64,
                tags(TAG_SPORTS),
                programs()));
        ALL.add(org(9, "Chess & Strategy Guild",
                "Casual chess ladders, board game nights, and rated tournaments.",
                "#37474F", 52,
                tags(TAG_SPORTS, TAG_SPECIAL),
                programs()));
        ALL.add(org(10, "Lasallian Dance Troupe",
                "Contemporary, hip-hop, and cultural dance with performances across campus.",
                "#C62828", 110,
                tags(TAG_ARTS),
                programs()));
        ALL.add(org(11, "Animo Film Society",
                "Short film production, screenings, and critique nights for storytellers.",
                "#4E342E", 72,
                tags(TAG_ARTS, TAG_SPECIAL),
                programs("AB Communication Arts")));
        ALL.add(org(12, "Anime & Manga Society",
                "Watch parties, cosplay events, and a yearly convention run by fans, for fans.",
                "#F9A825", 200,
                tags(TAG_SPECIAL, TAG_ARTS),
                programs()));
        ALL.add(org(13, "Outreach Volunteers Network",
                "Feeding programs, tutoring, and disaster-relief drives with partner communities.",
                "#558B2F", 185,
                tags(TAG_SERVICE),
                programs("BS Psychology")));
        ALL.add(org(14, "Lasallian Theatre Ensemble",
                "Stage plays, workshops, and backstage crews open to all majors.",
                "#7B1FA2", 78,
                tags(TAG_ARTS),
                programs("AB Communication Arts")));
    }

    private OrgData() { }

    // ---------- helpers for building the sample list ----------

    private static Organization org(int id, String name, String summary, String color,
                                    int members, List<String> tags, List<String> programs) {
        return new Organization(id, name, summary, Color.parseColor(color), members, tags, programs);
    }

    private static List<String> tags(String... t) { return Arrays.asList(t); }

    private static List<String> programs(String... p) { return Arrays.asList(p); }

    // ---------- queries ----------

    public static List<Organization> getAll() {
        return Collections.unmodifiableList(ALL);
    }

    /** Name search (case-insensitive) combined with tag filter (org matches ANY selected tag). */
    public static List<Organization> search(String query, Set<String> selectedTags) {
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        List<Organization> result = new ArrayList<>();
        for (Organization o : ALL) {
            boolean nameOk = q.isEmpty() || o.getName().toLowerCase(Locale.ROOT).contains(q);
            boolean tagOk = selectedTags == null || selectedTags.isEmpty()
                    || !Collections.disjoint(o.getTags(), selectedTags);
            if (nameOk && tagOk) result.add(o);
        }
        return result;
    }

    public static int countForTag(String tag) {
        int n = 0;
        for (Organization o : ALL) if (o.getTags().contains(tag)) n++;
        return n;
    }

    // ---------- recommendations (degree program + interests) ----------

    private static boolean matchesProgram(Organization o) {
        return o.getRelatedPrograms().contains(UserSession.degreeProgram);
    }

    private static int interestMatches(Organization o) {
        int n = 0;
        for (String tag : o.getTags()) if (UserSession.interests.contains(tag)) n++;
        return n;
    }

    private static int score(Organization o) {
        return (matchesProgram(o) ? 2 : 0) + interestMatches(o);
    }

    public static List<Organization> getRecommended() {
        List<Organization> scored = new ArrayList<>();
        for (Organization o : ALL) if (score(o) > 0) scored.add(o);
        // List.sort is stable, so ties keep their directory order.
        Collections.sort(scored, (a, b) -> score(b) - score(a));
        return scored.size() > MAX_RECOMMENDED ? scored.subList(0, MAX_RECOMMENDED) : scored;
    }

    public static String getRecommendationReason(Organization o) {
        boolean program = matchesProgram(o);
        boolean interest = interestMatches(o) > 0;
        if (program && interest) return "Matches your program & interests";
        if (program) return "Matches your degree program";
        return "Matches your interests";
    }
}

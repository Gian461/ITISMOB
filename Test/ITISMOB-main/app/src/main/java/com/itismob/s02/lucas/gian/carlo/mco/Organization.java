package com.itismob.s02.lucas.gian.carlo.mco;

import java.util.List;

/** A student organization (prototype model, no database). */
public class Organization {

    private final int id;
    private final String name;
    private final String summary;
    private final int color;               // logo placeholder color
    private final int memberCount;
    private final List<String> tags;
    private final List<String> relatedPrograms;

    public Organization(int id, String name, String summary, int color, int memberCount,
                        List<String> tags, List<String> relatedPrograms) {
        this.id = id;
        this.name = name;
        this.summary = summary;
        this.color = color;
        this.memberCount = memberCount;
        this.tags = tags;
        this.relatedPrograms = relatedPrograms;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSummary() { return summary; }
    public int getColor() { return color; }
    public int getMemberCount() { return memberCount; }
    public List<String> getTags() { return tags; }
    public List<String> getRelatedPrograms() { return relatedPrograms; }

    /** Up to two letters for the placeholder logo, e.g. "Animo Coders Guild" -> "AC". */
    public String getInitials() {
        StringBuilder sb = new StringBuilder();
        for (String word : name.split("\\s+")) {
            if (!word.isEmpty() && Character.isLetter(word.charAt(0))) {
                sb.append(Character.toUpperCase(word.charAt(0)));
                if (sb.length() == 2) break;
            }
        }
        return sb.toString();
    }
}

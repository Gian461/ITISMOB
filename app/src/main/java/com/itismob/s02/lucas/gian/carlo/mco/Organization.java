package com.itismob.s02.lucas.gian.carlo.mco;

import java.util.List;

public class Organization {
    private int id;
    private String name;
    private String initials;
    private int color;
    private List<String> tags;
    private String summary;

    public Organization(int id, String name, String initials, int color, List<String> tags, String summary) {
        this.id = id;
        this.name = name;
        this.initials = initials;
        this.color = color;
        this.tags = tags;
        this.summary = summary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getInitials() { return initials; }
    public int getColor() { return color; }
    public List<String> getTags() { return tags; }
    public String getSummary() { return summary; }
}
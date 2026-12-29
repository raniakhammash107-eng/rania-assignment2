package com.example.androidversions;

public class AndroidVersion {
    private String name;
    private String versionNumber;
    private int iconResId;

    public AndroidVersion(String name, String versionNumber, int iconResId) {
        this.name = name;
        this.versionNumber = versionNumber;
        this.iconResId = iconResId;
    }

    public String getName() {
        return name;
    }

    public String getVersionNumber() {
        return versionNumber;
    }

    public int getIconResId() {
        return iconResId;
    }
}
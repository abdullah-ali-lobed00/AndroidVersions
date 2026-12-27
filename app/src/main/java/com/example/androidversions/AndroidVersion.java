package com.example.androidversions;

public class AndroidVersion {
    final int imageResId;
    final String codeName;
    final String version;

    AndroidVersion(int imageResId, String codeName, String version) {
        this.imageResId = imageResId;
        this.codeName = codeName;
        this.version = version;
    }
}

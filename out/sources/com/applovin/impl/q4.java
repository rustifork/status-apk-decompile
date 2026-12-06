package com.applovin.impl;

import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4969a;
    private Map b;

    private q4(String str, Map map) {
        this.f4969a = str;
        this.b = map;
    }

    public static q4 a(String str) {
        return a(str, null);
    }

    public String b() {
        return this.f4969a;
    }

    public String toString() {
        return "PendingReward{result='" + this.f4969a + "'params='" + this.b + "'}";
    }

    public static q4 a(String str, Map map) {
        return new q4(str, map);
    }

    public Map a() {
        return this.b;
    }
}

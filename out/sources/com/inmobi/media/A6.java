package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes13.dex */
public final class A6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ A6[] f5759a;

    static {
        A6[] a6Arr = {new A6(0, -100, "PING_V2_DISABLED", "Ping V2 is disabled from SDK config"), new A6(1, -101, "PING_ID_MISSING", "Ping ID is missing"), new A6(2, -102, "PING_URL_INVALID", "Ping url is invalid"), new A6(3, -103, "PING_URL_MISSING", "Ping URL is missing"), new A6(4, -104, "PING_JSON_INVALID", "Ping JSON is invalid"), new A6(5, -105, "PING_ARRAY_EMPTY", "Ping array is empty"), new A6(6, -106, "PING_UNKNOWN_RESPONSE", "Ping response is unknown"), new A6(7, -107, "PING_EXCEPTION", "Ping exception occurred"), new A6(8, -108, "PING_EXPIRED", "Ping has expired")};
        f5759a = a6Arr;
        EnumEntriesKt.enumEntries(a6Arr);
    }

    public A6(int i, int i2, String str, String str2) {
    }

    public static A6 valueOf(String str) {
        return (A6) Enum.valueOf(A6.class, str);
    }

    public static A6[] values() {
        return (A6[]) f5759a.clone();
    }
}

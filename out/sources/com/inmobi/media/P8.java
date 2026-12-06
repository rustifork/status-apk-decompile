package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes13.dex */
public final class P8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ P8[] f6091a;

    static {
        P8[] p8Arr = {new P8("LOADING", 0, "loading"), new P8("PLAYING", 1, "playing"), new P8("PAUSED", 2, "paused"), new P8("STOPPED", 3, "stopped"), new P8("FAILED", 4, "failed"), new P8("READY", 5, "ready")};
        f6091a = p8Arr;
        EnumEntriesKt.enumEntries(p8Arr);
    }

    public P8(String str, int i, String str2) {
    }

    public static P8 valueOf(String str) {
        return (P8) Enum.valueOf(P8.class, str);
    }

    public static P8[] values() {
        return (P8[]) f6091a.clone();
    }
}

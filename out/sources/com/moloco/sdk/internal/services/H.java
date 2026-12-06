package com.moloco.sdk.internal.services;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes14.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f8933a = new H("UNKNOWN", 0);
    public static final H b = new H("PORTRAIT", 1);
    public static final H c = new H("LANDSCAPE", 2);
    public static final /* synthetic */ H[] d;
    public static final /* synthetic */ EnumEntries e;

    static {
        H[] hArrA = a();
        d = hArrA;
        e = EnumEntriesKt.enumEntries(hArrA);
    }

    public H(String str, int i) {
    }

    public static final /* synthetic */ H[] a() {
        return new H[]{f8933a, b, c};
    }

    public static EnumEntries<H> b() {
        return e;
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) d.clone();
    }
}

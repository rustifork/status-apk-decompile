package com.moloco.sdk.internal.ilrd.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes14.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8701a = new a("MAX", 0);
    public static final a b = new a("LEVELPLAY", 1);
    public static final /* synthetic */ a[] c;
    public static final /* synthetic */ EnumEntries d;

    static {
        a[] aVarArrA = a();
        c = aVarArrA;
        d = EnumEntriesKt.enumEntries(aVarArrA);
    }

    public a(String str, int i) {
    }

    public static final /* synthetic */ a[] a() {
        return new a[]{f8701a, b};
    }

    public static EnumEntries<a> b() {
        return d;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) c.clone();
    }
}

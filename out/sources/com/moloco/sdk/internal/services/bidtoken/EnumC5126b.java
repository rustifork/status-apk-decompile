package com.moloco.sdk.internal.services.bidtoken;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.moloco.sdk.internal.services.bidtoken.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class EnumC5126b {
    public static final EnumC5126b b = new EnumC5126b("UNKNOWN", 0, -100);
    public static final EnumC5126b c = new EnumC5126b("HTTP_REQUEST_TIMEOUT", 1, -101);
    public static final EnumC5126b d = new EnumC5126b("UNKNOWN_HOST", 2, -102);
    public static final /* synthetic */ EnumC5126b[] e;
    public static final /* synthetic */ EnumEntries f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8944a;

    static {
        EnumC5126b[] enumC5126bArrA = a();
        e = enumC5126bArrA;
        f = EnumEntriesKt.enumEntries(enumC5126bArrA);
    }

    public EnumC5126b(String str, int i, int i2) {
        this.f8944a = i2;
    }

    public static final /* synthetic */ EnumC5126b[] a() {
        return new EnumC5126b[]{b, c, d};
    }

    public static EnumEntries<EnumC5126b> b() {
        return f;
    }

    public static EnumC5126b valueOf(String str) {
        return (EnumC5126b) Enum.valueOf(EnumC5126b.class, str);
    }

    public static EnumC5126b[] values() {
        return (EnumC5126b[]) e.clone();
    }

    public final int c() {
        return this.f8944a;
    }
}

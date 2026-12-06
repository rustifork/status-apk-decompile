package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.ph, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class EnumC4756ph {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4756ph f6638a;
    public static final EnumC4756ph b;
    public static final EnumC4756ph c;
    public static final /* synthetic */ EnumC4756ph[] d;

    static {
        EnumC4756ph enumC4756ph = new EnumC4756ph("RESERVED", 0);
        f6638a = enumC4756ph;
        EnumC4756ph enumC4756ph2 = new EnumC4756ph("REJECTED", 1);
        b = enumC4756ph2;
        EnumC4756ph enumC4756ph3 = new EnumC4756ph("DUPLICATE", 2);
        c = enumC4756ph3;
        EnumC4756ph[] enumC4756phArr = {enumC4756ph, enumC4756ph2, enumC4756ph3};
        d = enumC4756phArr;
        EnumEntriesKt.enumEntries(enumC4756phArr);
    }

    public EnumC4756ph(String str, int i) {
    }

    public static EnumC4756ph valueOf(String str) {
        return (EnumC4756ph) Enum.valueOf(EnumC4756ph.class, str);
    }

    public static EnumC4756ph[] values() {
        return (EnumC4756ph[]) d.clone();
    }
}

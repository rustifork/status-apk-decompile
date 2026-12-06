package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.aq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class EnumC4340aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4340aq f6344a;
    public static final EnumC4340aq b;
    public static final /* synthetic */ EnumC4340aq[] c;

    static {
        EnumC4340aq enumC4340aq = new EnumC4340aq("HIDDEN", 0);
        f6344a = enumC4340aq;
        EnumC4340aq enumC4340aq2 = new EnumC4340aq("VISIBLE", 1);
        b = enumC4340aq2;
        EnumC4340aq[] enumC4340aqArr = {enumC4340aq, enumC4340aq2};
        c = enumC4340aqArr;
        EnumEntriesKt.enumEntries(enumC4340aqArr);
    }

    public EnumC4340aq(String str, int i) {
    }

    public static EnumC4340aq valueOf(String str) {
        return (EnumC4340aq) Enum.valueOf(EnumC4340aq.class, str);
    }

    public static EnumC4340aq[] values() {
        return (EnumC4340aq[]) c.clone();
    }
}

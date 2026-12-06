package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.nm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class EnumC4704nm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4704nm f6602a;
    public static final EnumC4704nm b;
    public static final /* synthetic */ EnumC4704nm[] c;

    static {
        EnumC4704nm enumC4704nm = new EnumC4704nm("SDK", 0);
        f6602a = enumC4704nm;
        EnumC4704nm enumC4704nm2 = new EnumC4704nm("TEMPLATE", 1);
        b = enumC4704nm2;
        EnumC4704nm[] enumC4704nmArr = {enumC4704nm, enumC4704nm2};
        c = enumC4704nmArr;
        EnumEntriesKt.enumEntries(enumC4704nmArr);
    }

    public EnumC4704nm(String str, int i) {
    }

    public static EnumC4704nm valueOf(String str) {
        return (EnumC4704nm) Enum.valueOf(EnumC4704nm.class, str);
    }

    public static EnumC4704nm[] values() {
        return (EnumC4704nm[]) c.clone();
    }
}

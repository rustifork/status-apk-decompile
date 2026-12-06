package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.s6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class EnumC4829s6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4829s6 f6701a;
    public static final /* synthetic */ EnumC4829s6[] b;

    static {
        EnumC4829s6 enumC4829s6 = new EnumC4829s6("URL", 0);
        f6701a = enumC4829s6;
        EnumC4829s6[] enumC4829s6Arr = {enumC4829s6, new EnumC4829s6("HTML", 1)};
        b = enumC4829s6Arr;
        EnumEntriesKt.enumEntries(enumC4829s6Arr);
    }

    public EnumC4829s6(String str, int i) {
    }

    public static EnumC4829s6 valueOf(String str) {
        return (EnumC4829s6) Enum.valueOf(EnumC4829s6.class, str);
    }

    public static EnumC4829s6[] values() {
        return (EnumC4829s6[]) b.clone();
    }
}

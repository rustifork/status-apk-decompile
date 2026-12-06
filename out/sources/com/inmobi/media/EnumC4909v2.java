package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class EnumC4909v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4909v2 f6763a;
    public static final EnumC4909v2 b;
    public static final EnumC4909v2 c;
    public static final /* synthetic */ EnumC4909v2[] d;

    static {
        EnumC4909v2 enumC4909v2 = new EnumC4909v2("OFF", 0);
        f6763a = enumC4909v2;
        EnumC4909v2 enumC4909v22 = new EnumC4909v2("OBSERVE", 1);
        b = enumC4909v22;
        EnumC4909v2 enumC4909v23 = new EnumC4909v2("RELEASE", 2);
        c = enumC4909v23;
        EnumC4909v2[] enumC4909v2Arr = {enumC4909v2, enumC4909v22, enumC4909v23};
        d = enumC4909v2Arr;
        EnumEntriesKt.enumEntries(enumC4909v2Arr);
    }

    public EnumC4909v2(String str, int i) {
    }

    public static EnumC4909v2 valueOf(String str) {
        return (EnumC4909v2) Enum.valueOf(EnumC4909v2.class, str);
    }

    public static EnumC4909v2[] values() {
        return (EnumC4909v2[]) d.clone();
    }
}

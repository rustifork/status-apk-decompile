package com.inmobi.media;

import android.util.SparseArray;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class EnumC4712o2 {
    public static final C4684n2 b;
    public static final SparseArray c;
    public static final EnumC4712o2 d;
    public static final EnumC4712o2 e;
    public static final /* synthetic */ EnumC4712o2[] f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6608a;

    static {
        EnumC4712o2 enumC4712o2 = new EnumC4712o2(0, 0, "UNKNOWN");
        d = enumC4712o2;
        EnumC4712o2 enumC4712o22 = new EnumC4712o2(1, 1, "PLAYING");
        e = enumC4712o22;
        EnumC4712o2[] enumC4712o2Arr = {enumC4712o2, enumC4712o22, new EnumC4712o2(2, 2, "PAUSED"), new EnumC4712o2(3, 3, "COMPLETED")};
        f = enumC4712o2Arr;
        EnumEntriesKt.enumEntries(enumC4712o2Arr);
        b = new C4684n2();
        c = new SparseArray();
        for (EnumC4712o2 enumC4712o23 : values()) {
            c.put(enumC4712o23.f6608a, enumC4712o23);
        }
    }

    public EnumC4712o2(int i, int i2, String str) {
        this.f6608a = i2;
    }

    public static EnumC4712o2 valueOf(String str) {
        return (EnumC4712o2) Enum.valueOf(EnumC4712o2.class, str);
    }

    public static EnumC4712o2[] values() {
        return (EnumC4712o2[]) f.clone();
    }
}

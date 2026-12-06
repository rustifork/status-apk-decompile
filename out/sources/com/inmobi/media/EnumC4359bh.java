package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.bh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class EnumC4359bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4359bh f6356a;
    public static final EnumC4359bh b;
    public static final /* synthetic */ EnumC4359bh[] c;

    static {
        EnumC4359bh enumC4359bh = new EnumC4359bh("STOPPED", 0);
        f6356a = enumC4359bh;
        EnumC4359bh enumC4359bh2 = new EnumC4359bh("STARTED", 1);
        b = enumC4359bh2;
        EnumC4359bh[] enumC4359bhArr = {enumC4359bh, enumC4359bh2};
        c = enumC4359bhArr;
        EnumEntriesKt.enumEntries(enumC4359bhArr);
    }

    public EnumC4359bh(String str, int i) {
    }

    public static EnumC4359bh valueOf(String str) {
        return (EnumC4359bh) Enum.valueOf(EnumC4359bh.class, str);
    }

    public static EnumC4359bh[] values() {
        return (EnumC4359bh[]) c.clone();
    }
}

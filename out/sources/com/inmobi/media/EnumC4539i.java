package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class EnumC4539i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4539i f6481a;
    public static final EnumC4539i b;
    public static final EnumC4539i c;
    public static final /* synthetic */ EnumC4539i[] d;

    static {
        EnumC4539i enumC4539i = new EnumC4539i("NONE", 0);
        f6481a = enumC4539i;
        EnumC4539i enumC4539i2 = new EnumC4539i("BLOCK_INIT", 1);
        b = enumC4539i2;
        EnumC4539i enumC4539i3 = new EnumC4539i("RESET_STATE", 2);
        c = enumC4539i3;
        EnumC4539i[] enumC4539iArr = {enumC4539i, enumC4539i2, enumC4539i3};
        d = enumC4539iArr;
        EnumEntriesKt.enumEntries(enumC4539iArr);
    }

    public EnumC4539i(String str, int i) {
    }

    public static EnumC4539i valueOf(String str) {
        return (EnumC4539i) Enum.valueOf(EnumC4539i.class, str);
    }

    public static EnumC4539i[] values() {
        return (EnumC4539i[]) d.clone();
    }
}

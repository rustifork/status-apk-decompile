package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.z6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5022z6 {
    public static B6 a(int i) {
        if (400 <= i && 500 > i) {
            return B6.f;
        }
        if (200 < i && 300 > i) {
            return B6.g;
        }
        B6 b6 = (B6) B6.c.get(i);
        return b6 == null ? B6.d : b6;
    }
}

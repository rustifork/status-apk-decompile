package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.jh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4584jh {
    public static final boolean a(C4388ch c4388ch) {
        Intrinsics.checkNotNullParameter(c4388ch, "<this>");
        int i = c4388ch.b;
        if ((400 <= i && i < 600) || i <= 0) {
            return false;
        }
        String str = c4388ch.c;
        return str == null || str.length() == 0;
    }
}

package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.cd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4384cd extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4384cd(String error) {
        super(error);
        Intrinsics.checkNotNullParameter(error, "error");
    }
}

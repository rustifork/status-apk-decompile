package com.inmobi.media;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4326ac extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4326ac(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}

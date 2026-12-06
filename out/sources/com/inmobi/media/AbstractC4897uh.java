package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;

/* JADX INFO: renamed from: com.inmobi.media.uh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4897uh {
    public static final boolean a(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        C5022z6 c5022z6 = B6.b;
        int iCode = response.code();
        c5022z6.getClass();
        return C5022z6.a(iCode) != B6.d;
    }
}

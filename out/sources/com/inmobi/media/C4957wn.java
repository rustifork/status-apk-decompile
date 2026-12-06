package com.inmobi.media;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.wn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4957wn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6802a;
    public final String b;
    public final int c;
    public final ArrayList d;

    public C4957wn(String universalAdId, String adServingId, int i, ArrayList trackers) {
        Intrinsics.checkNotNullParameter(universalAdId, "universalAdId");
        Intrinsics.checkNotNullParameter(adServingId, "adServingId");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.f6802a = universalAdId;
        this.b = adServingId;
        this.c = i;
        this.d = trackers;
    }
}

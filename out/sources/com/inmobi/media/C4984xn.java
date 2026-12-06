package com.inmobi.media;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.xn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4984xn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6823a;
    public final ArrayList b;

    public C4984xn(String clickThroughUrl, ArrayList vastClickTrackers) {
        Intrinsics.checkNotNullParameter(clickThroughUrl, "clickThroughUrl");
        Intrinsics.checkNotNullParameter(vastClickTrackers, "vastClickTrackers");
        this.f6823a = clickThroughUrl;
        this.b = vastClickTrackers;
    }
}

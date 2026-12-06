package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.wf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public class C4949wf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6797a;
    public final String b;

    public C4949wf(String url, String eventType) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.f6797a = url;
        this.b = eventType;
    }
}

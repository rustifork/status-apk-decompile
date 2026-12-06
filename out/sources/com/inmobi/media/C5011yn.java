package com.inmobi.media;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.yn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5011yn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6848a;
    public final ArrayList b;
    public final ArrayList c;

    public C5011yn(ArrayList resources, ArrayList inlineTrackers, ArrayList wrapperTrackers) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(inlineTrackers, "inlineTrackers");
        Intrinsics.checkNotNullParameter(wrapperTrackers, "wrapperTrackers");
        this.f6848a = resources;
        this.b = inlineTrackers;
        this.c = wrapperTrackers;
    }
}

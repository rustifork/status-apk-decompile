package com.inmobi.media;

import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: renamed from: com.inmobi.media.pp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4764pp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f6646a;
    public final RelativeLayout b;
    public final Xh c;
    public final MutableSharedFlow d;
    public ProgressBar e;
    public Job f;

    public C4764pp(CoroutineScope coroutineScope, RelativeLayout experienceLayout, Xh progressConfig, MutableSharedFlow mediaPlayerFlow) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(experienceLayout, "experienceLayout");
        Intrinsics.checkNotNullParameter(progressConfig, "progressConfig");
        Intrinsics.checkNotNullParameter(mediaPlayerFlow, "mediaPlayerFlow");
        this.f6646a = coroutineScope;
        this.b = experienceLayout;
        this.c = progressConfig;
        this.d = mediaPlayerFlow;
    }
}

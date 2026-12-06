package com.inmobi.media;

import android.content.Context;
import androidx.media3.exoplayer.ExoPlayer;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: renamed from: com.inmobi.media.w8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4942w8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f6790a;
    public final ExoPlayer b;
    public final MutableSharedFlow c;
    public final C4569j2 d;
    public boolean e;

    public C4942w8(Context context, CoroutineScope coroutineScope, ExoPlayer exoPlayer, boolean z, MutableSharedFlow playerEventsFlow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(exoPlayer, "exoPlayer");
        Intrinsics.checkNotNullParameter(playerEventsFlow, "playerEventsFlow");
        this.f6790a = coroutineScope;
        this.b = exoPlayer;
        this.c = playerEventsFlow;
        C4569j2 c4569j2 = new C4569j2(context);
        this.d = c4569j2;
        this.e = z;
        C4887u8 listener = new C4887u8(this);
        Intrinsics.checkNotNullParameter(listener, "listener");
        c4569j2.c = new WeakReference(listener);
    }

    public final void a() {
        this.b.setVolume(0.0f);
        AbstractC4772q5.a(this.c, this.f6790a, new C4626l2(0.0f, true));
        this.e = true;
    }
}

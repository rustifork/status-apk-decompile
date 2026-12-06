package com.inmobi.media;

import androidx.media3.exoplayer.ExoPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes13.dex */
public final class Yo implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExoPlayer f6301a;
    public final /* synthetic */ Zo b;

    public Yo(ExoPlayer exoPlayer, Zo zo) {
        this.f6301a = exoPlayer;
        this.b = zo;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f6301a.removeListener(this.b);
        this.f6301a.stop();
        this.f6301a.clearMediaItems();
        return Unit.INSTANCE;
    }
}

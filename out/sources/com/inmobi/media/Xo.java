package com.inmobi.media;

import android.media.MediaPlayer;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes13.dex */
public final class Xo implements MediaPlayer.OnErrorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y9 f6277a;
    public final /* synthetic */ String b;
    public final /* synthetic */ CancellableContinuationImpl c;

    public Xo(Y9 y9, String str, CancellableContinuationImpl cancellableContinuationImpl) {
        this.f6277a = y9;
        this.b = str;
        this.c = cancellableContinuationImpl;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        Y9 y9 = this.f6277a;
        if (y9 != null) {
            ((Z9) y9).b("VideoLoaderHelper", "Video Load Error URL: " + this.b);
        }
        AbstractC4772q5.a(this.c, Boolean.FALSE);
        return true;
    }
}

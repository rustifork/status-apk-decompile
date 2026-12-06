package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ĺ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0394 extends AbstractC1237 implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f839 = StringFog.decrypt("/DwvG8CvRV7HOwMa4bZaT9Y8CQbpukpUwTMYG98=\n", "s1JsdK3fKTs=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final InterfaceC0396 f840;

    public C0394(MediaPlayer.OnCompletionListener onCompletionListener, InterfaceC0396 interfaceC0396) {
        super(onCompletionListener);
        this.f840 = interfaceC0396;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        try {
            this.f840.mo10866(this, mediaPlayer);
        } catch (Throwable th) {
            AbstractC1303.m11318(f839, StringFog.decrypt("4U0DmF6ucz+EUiWVYOdpJcFRFIUM4XQSy1IBm0n6cz7K\n", "pD9x9yyOGlE=\n"), th, false);
        }
        Object obj = this.f3814;
        if (obj != null) {
            ((MediaPlayer.OnCompletionListener) obj).onCompletion(mediaPlayer);
        }
    }
}

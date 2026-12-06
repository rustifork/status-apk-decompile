package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﺫ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1287 extends AbstractC1237 implements MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f3919 = StringFog.decrypt("nXMfmFieJMm3eQODTpog1bdvC49egTfapnI9\n", "0h1P6j3uRbs=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final InterfaceC1310 f3920;

    public C1287(MediaPlayer.OnPreparedListener onPreparedListener, InterfaceC1310 interfaceC1310) {
        super(onPreparedListener);
        this.f3920 = interfaceC1310;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        try {
            this.f3920.mo10868(this, mediaPlayer);
        } catch (Throwable th) {
            AbstractC1303.m11318(f3919, StringFog.decrypt("kW0tBq4TMBT0cgsLkFoqDrFxOhv8XDcqpnovCK5WPQ==\n", "1B9fadwzWXo=\n"), th, false);
        }
        Object obj = this.f3814;
        if (obj != null) {
            ((MediaPlayer.OnPreparedListener) obj).onPrepared(mediaPlayer);
        }
    }
}

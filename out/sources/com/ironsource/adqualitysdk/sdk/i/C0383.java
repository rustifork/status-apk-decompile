package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ī, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0383 extends AbstractC1237 implements MediaPlayer.OnInfoListener {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f804 = StringFog.decrypt("wZi/eshdy2L9gpN6y0DDbu2ZhHXaXfU=\n", "jvb2FK4yhws=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final InterfaceC0385 f805;

    public C0383(MediaPlayer.OnInfoListener onInfoListener, InterfaceC0385 interfaceC0385) {
        super(onInfoListener);
        this.f805 = interfaceC0385;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            this.f805.mo10867(this, mediaPlayer, i, i2);
        } catch (Throwable th) {
            AbstractC1303.m11318(f804, StringFog.decrypt("Tw+F5lzbSfgqEKPrYpJT4m8TkvsOlE7fZBuY\n", "Cn33iS77IJY=\n"), th, false);
        }
        Object obj = this.f3814;
        if (obj != null) {
            return ((MediaPlayer.OnInfoListener) obj).onInfo(mediaPlayer, i, i2);
        }
        return false;
    }
}

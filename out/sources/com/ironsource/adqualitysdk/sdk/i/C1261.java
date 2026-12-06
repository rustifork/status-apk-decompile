package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﹹ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1261 extends AbstractC1237 implements MediaPlayer.OnSeekCompleteListener {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f3861 = StringFog.decrypt("g27DCKmpvp6hcPwIuKexmL909QOpsLmUr2/iDLitjw==\n", "zACQbczC/fE=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final InterfaceC1267 f3862;

    public C1261(MediaPlayer.OnSeekCompleteListener onSeekCompleteListener, InterfaceC1267 interfaceC1267) {
        super(onSeekCompleteListener);
        this.f3862 = interfaceC1267;
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        try {
            this.f3862.mo10865(this, mediaPlayer);
        } catch (Throwable th) {
            AbstractC1303.m11318(f3861, StringFog.decrypt("iXZozScIr8/saU7AGUG11alqf9B1R6jyqWFx4TpFts2pcH8=\n", "zAQaolUoxqE=\n"), th, false);
        }
        Object obj = this.f3814;
        if (obj != null) {
            ((MediaPlayer.OnSeekCompleteListener) obj).onSeekComplete(mediaPlayer);
        }
    }
}

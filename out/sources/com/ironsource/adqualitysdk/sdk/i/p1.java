package com.ironsource.adqualitysdk.sdk.i;

import com.yandex.mobile.ads.video.playback.model.VideoAd;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class p1 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1 f521;

    public p1(C1 c1) {
        this.f521 = c1;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1 c1 = this.f521;
        VideoAd videoAd = (VideoAd) arrayList.get(0);
        c1.getClass();
        return videoAd.getMediaFile();
    }
}

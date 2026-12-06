package com.inmobi.ads;

import android.content.Context;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.C4360bi;
import com.inmobi.media.C4578jb;
import com.inmobi.media.C4606kb;
import com.inmobi.media.Kc;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class e implements PreloadManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4578jb f5750a;
    public final /* synthetic */ InMobiInterstitial b;

    public e(InMobiInterstitial inMobiInterstitial) {
        this.b = inMobiInterstitial;
        this.f5750a = new C4578jb(inMobiInterstitial);
    }

    @Override // com.inmobi.ads.PreloadManager
    public final void load() {
        try {
            this.b.getMAdManager$media_release().i();
        } catch (IllegalStateException e) {
            String strAccess$getTAG$cp = InMobiInterstitial.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(strAccess$getTAG$cp, "access$getTAG$cp(...)");
            Kc.a((byte) 1, strAccess$getTAG$cp, e.getMessage());
            this.b.getMPubListener$media_release().a(this.b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        }
    }

    @Override // com.inmobi.ads.PreloadManager
    public final void preload() {
        this.b.b = true;
        C4360bi c4360bi = this.b.d;
        c4360bi.getClass();
        Intrinsics.checkNotNullParameter("Preload", "<set-?>");
        c4360bi.h = "Preload";
        C4606kb mAdManager$media_release = this.b.getMAdManager$media_release();
        C4360bi c4360bi2 = this.b.d;
        Context context = this.b.f5744a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        mAdManager$media_release.a(c4360bi2, context, true, "intHtml");
        this.b.getMAdManager$media_release().b(this.f5750a);
    }
}

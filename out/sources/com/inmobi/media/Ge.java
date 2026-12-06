package com.inmobi.media;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.inmobi.media.ads.nativeAd.MediaView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Ge implements InterfaceC4369bq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xp f5895a;
    public final Cf b;

    public Ge(Xp viewableConfig, Cf nativeViewabilityViewHolder) {
        Intrinsics.checkNotNullParameter(viewableConfig, "viewableConfig");
        Intrinsics.checkNotNullParameter(nativeViewabilityViewHolder, "nativeViewabilityViewHolder");
        this.f5895a = viewableConfig;
        this.b = nativeViewabilityViewHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    @Override // com.inmobi.media.InterfaceC4369bq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC4340aq a() {
        boolean zA;
        ViewGroup viewGroup = this.b.f5805a;
        Rect rect = new Rect();
        if (!viewGroup.getGlobalVisibleRect(rect)) {
            return EnumC4340aq.f6344a;
        }
        Cf cf = this.b;
        Gf gf = cf.e;
        Kp kp = gf.b;
        boolean z = false;
        if (kp.f5994a) {
            MediaView mediaView = cf.c;
            zA = (mediaView == null || !kp.b) ? false : AbstractC4565iq.a(mediaView, kp.c);
        } else {
            Kp kp2 = gf.f5896a;
            if (kp2.f5994a) {
                ImageView imageView = cf.b;
                if (imageView != null && kp2.b) {
                    zA = AbstractC4565iq.a(imageView, kp2.c);
                }
            } else {
                zA = true;
            }
        }
        if (zA) {
            Xp xp = this.f5895a;
            if (AbstractC4565iq.a(viewGroup, rect, xp.f6278a, xp.b) && AbstractC4565iq.a(viewGroup, rect, this.f5895a.f6278a, this.b.d)) {
                z = true;
            }
        }
        return z ? EnumC4340aq.b : EnumC4340aq.f6344a;
    }
}

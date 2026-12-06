package com.inmobi.media;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.inmobi.media.ads.nativeAd.MediaView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ge, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4497ge implements InterfaceC4369bq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xp f6448a;
    public final Cf b;

    public C4497ge(Xp viewableConfig, Cf nativeViewabilityViewHolder) {
        Intrinsics.checkNotNullParameter(viewableConfig, "viewableConfig");
        Intrinsics.checkNotNullParameter(nativeViewabilityViewHolder, "nativeViewabilityViewHolder");
        this.f6448a = viewableConfig;
        this.b = nativeViewabilityViewHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    @Override // com.inmobi.media.InterfaceC4369bq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC4340aq a() {
        ViewGroup viewGroup = this.b.f5805a;
        Rect rect = new Rect();
        if (!viewGroup.getGlobalVisibleRect(rect)) {
            return EnumC4340aq.f6344a;
        }
        Cf cf = this.b;
        Gf gf = cf.e;
        if (gf.b.f5994a || gf.f5896a.f5994a) {
            Kp kp = gf.f5896a;
            ImageView imageView = cf.b;
            boolean z = false;
            if (kp.f5994a) {
                if ((imageView == null || !kp.b) ? false : AbstractC4565iq.a(imageView, kp.c)) {
                }
            } else {
                Kp kp2 = gf.b;
                MediaView mediaView = this.b.c;
                if (kp2.f5994a) {
                    if ((mediaView == null || !kp2.b) ? false : AbstractC4565iq.a(mediaView, kp2.c)) {
                        z = true;
                    }
                }
                if (z) {
                    Xp xp = this.f6448a;
                    if (AbstractC4565iq.a(viewGroup, rect, xp.f6278a, xp.b) && AbstractC4565iq.a(viewGroup, rect, this.f6448a.f6278a, this.b.d)) {
                        return EnumC4340aq.b;
                    }
                }
            }
        }
        return EnumC4340aq.f6344a;
    }
}

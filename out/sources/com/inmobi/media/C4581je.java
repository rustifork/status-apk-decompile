package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.webkit.URLUtil;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.unified.UnifiedMediationParams;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.je, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4581je {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4610ke f6510a;
    public long b;
    public String c;
    public String d;
    public final Ub e;

    public C4581je(C4610ke landingPageModel) {
        Intrinsics.checkNotNullParameter(landingPageModel, "landingPageModel");
        this.f6510a = landingPageModel;
        C4526he c4526he = new C4526he(this);
        C4554ie c4554ie = new C4554ie(this);
        this.e = new Ub(landingPageModel.f6531a, new Vb(false, landingPageModel.d.i, landingPageModel.b.f5902a.b.getCctEnabled(), 16), c4526he, c4554ie, landingPageModel.d, landingPageModel.g, 128);
    }

    public final void a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.b = jElapsedRealtime;
        Y9 y9 = this.f6510a.g;
        if (y9 != null) {
            ((Z9) y9).a("PublisherViewClickHandler", "handleLandingPageUrl: viewTouchTimestamp=" + jElapsedRealtime + ", lastClickedAssetUrl=" + this.c);
        }
        String str = this.c;
        if (str != null) {
            a(str, this.d);
        }
    }

    public final void b(String url, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Y9 y9 = this.f6510a.g;
        if (y9 != null) {
            ((Z9) y9).a("PublisherViewClickHandler", "handleNativeAssetClickUrl: url=" + url + ", fallbackUrl=" + str);
        }
        this.c = url;
        this.d = str;
        C4610ke c4610ke = this.f6510a;
        if (c4610ke.b.f5902a.f6672a.g) {
            Y9 y92 = c4610ke.g;
            if (y92 != null) {
                ((Z9) y92).a("PublisherViewClickHandler", "Lock screen ad clicked, firing callback only");
            }
            ((AbstractC4510h) this.f6510a.f).a(MapsKt.emptyMap());
            return;
        }
        Y9 y93 = c4610ke.g;
        if (y93 != null) {
            ((Z9) y93).a("PublisherViewClickHandler", "Firing onAdClicked callback and handling landing page URL");
        }
        ((AbstractC4510h) this.f6510a.f).a(MapsKt.emptyMap());
        a();
    }

    public final void a(String str, String str2) {
        Y9 y9 = this.f6510a.g;
        if (y9 != null) {
            ((Z9) y9).a("PublisherViewClickHandler", "handleLandingPageUrl: processing url=" + str + ", isNetworkUrl=" + URLUtil.isNetworkUrl(str));
        }
        Tb tbA = Ub.a(this.e, "nativeOpen", (String) null, str, (Yb) null, 24);
        Y9 y92 = this.f6510a.g;
        if (y92 != null) {
            ((Z9) y92).a("PublisherViewClickHandler", "processOpenRequest result: " + tbA.f6184a);
        }
        if (tbA.f6184a == 1) {
            Y9 y93 = this.f6510a.g;
            if (y93 != null) {
                ((Z9) y93).a("PublisherViewClickHandler", "Redirection resolved successfully");
                return;
            }
            return;
        }
        if (str2 != null) {
            Y9 y94 = this.f6510a.g;
            if (y94 != null) {
                ((Z9) y94).a("PublisherViewClickHandler", "Primary URL failed, trying fallback URL: " + str2);
            }
            a(str2, null);
            return;
        }
        Y9 y95 = this.f6510a.g;
        if (y95 != null) {
            ((Z9) y95).b("PublisherViewClickHandler", "Landing Page Handling Failed - no fallback URL available");
        }
    }

    public final void b() {
        C4610ke c4610ke = this.f6510a;
        Y9 y9 = c4610ke.g;
        if (y9 != null) {
            ((Z9) y9).a("PublisherViewClickHandler", "takeAction called, isLockScreen=" + c4610ke.b.f5902a.f6672a.g);
        }
        if (this.f6510a.b.f5902a.f6672a.g) {
            a();
        }
    }

    public final void a(Intent intent) {
        C4610ke c4610ke = this.f6510a;
        Y9 y9 = c4610ke.g;
        if (y9 != null) {
            H h = c4610ke.b;
            Z9 z9 = (Z9) y9;
            z9.a("PublisherViewClickHandler", "openEmbeddedBrowser: creativeId=" + h.e + ", placementId=" + h.f5902a.f6672a.f6357a);
        }
        intent.putExtra(UnifiedMediationParams.KEY_CREATIVE_ID, this.f6510a.b.e);
        intent.putExtra("impressionId", this.f6510a.b.m.b);
        intent.putExtra(HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, this.f6510a.b.f5902a.f6672a.f6357a);
        intent.putExtra("supportLockScreen", this.f6510a.c);
        Context context = AbstractC4674mk.f6581a;
        Context context2 = this.f6510a.f6531a;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!(context2 instanceof Activity)) {
            intent.setFlags(268435456);
        }
        context2.startActivity(intent);
        Y9 y92 = this.f6510a.g;
        if (y92 != null) {
            ((Z9) y92).a("PublisherViewClickHandler", "Embedded browser activity started");
        }
    }
}

package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: renamed from: com.inmobi.media.kb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4606kb extends Qm {
    public static final /* synthetic */ int j = 0;
    public C4551ib h;
    public boolean i;

    @Override // com.inmobi.media.Qm, com.inmobi.media.AbstractC4541i1
    public final void a() throws JSONException {
        this.d.post(new Runnable() { // from class: com.inmobi.media.kb$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C4606kb.a(this.f$0);
            }
        });
        Z9 z9 = this.f;
        if (z9 != null) {
            z9.d("InterstitialUnifiedAdManager", "AdManager state - CREATED");
        }
        this.f6123a = (byte) 0;
        this.b = null;
        C4551ib c4551ib = this.h;
        if (c4551ib != null) {
            c4551ib.d();
        }
        Z9 z92 = this.f;
        if (z92 != null) {
            z92.a();
        }
    }

    public final void b(PublisherCallbacks callbacks) {
        C4551ib c4551ib;
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        if (this.c == null) {
            this.c = callbacks;
        }
        if (Intrinsics.areEqual(this.b, Boolean.FALSE)) {
            C4551ib c4551ib2 = this.h;
            if (c4551ib2 != null) {
                c4551ib2.b((short) 2006);
            }
            callbacks.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            Z9 z9 = this.f;
            if (z9 != null) {
                z9.b("InMobi", "Cannot call load() API after calling load(byte[])");
            }
            Kc.a((byte) 1, "InMobi", "Cannot call load() API after calling load(byte[])");
            return;
        }
        if (this.i) {
            C4551ib c4551ib3 = this.h;
            if (c4551ib3 != null) {
                c4551ib3.b((short) 2004);
            }
            callbacks.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            Z9 z92 = this.f;
            if (z92 != null) {
                z92.b("InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
            }
            Kc.a((byte) 1, "InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
            return;
        }
        this.b = Boolean.TRUE;
        C4551ib c4551ib4 = this.h;
        if (c4551ib4 == null || !a("InMobi", String.valueOf(c4551ib4.l), callbacks) || (c4551ib = this.h) == null) {
            return;
        }
        PublisherCallbacks publisherCallbacks = this.c;
        if (c4551ib.d((publisherCallbacks == null || publisherCallbacks.getType() != 1) ? (byte) 1 : (byte) 2)) {
            this.f6123a = (byte) 1;
            Z9 z93 = this.f;
            if (z93 != null) {
                C4551ib c4551ib5 = this.h;
                z93.c("InterstitialUnifiedAdManager", "Fetching an Interstitial ad for placement id: " + (c4551ib5 != null ? c4551ib5.l : null));
            }
            C4551ib c4551ib6 = this.h;
            Kc.a((byte) 2, "InterstitialUnifiedAdManager", "Fetching an Interstitial ad for placement id: " + (c4551ib6 != null ? c4551ib6.l : null));
            C4551ib c4551ib7 = this.h;
            if (c4551ib7 != null) {
                c4551ib7.e(this);
            }
            C4551ib c4551ib8 = this.h;
            if (c4551ib8 != null) {
                c4551ib8.D();
            }
        }
    }

    @Override // com.inmobi.media.Qm, com.inmobi.media.AbstractC4541i1
    public final void c(AdMetaInfo info) throws JSONException {
        Intrinsics.checkNotNullParameter(info, "info");
        Z9 z9 = this.f;
        if (z9 != null) {
            z9.c("InterstitialUnifiedAdManager", "onAdLoadSucceeded");
        }
        if (this.h != null) {
            d(info);
            return;
        }
        Z9 z92 = this.f;
        if (z92 != null) {
            z92.b("InterstitialUnifiedAdManager", "adUnit is null");
        }
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        byte b = this.f6123a;
        if (b == 8 || b == 1) {
            b((AbstractC4683n1) null, inMobiAdRequestStatus);
            return;
        }
        if (b == 2) {
            Kc.a((byte) 1, "InMobi", "Unable to Show Ad, canShowAd Failed");
            Z9 z93 = this.f;
            if (z93 != null) {
                z93.b("InMobi", "Unable to Show Ad, canShowAd Failed");
            }
            a(true, (short) 0);
            return;
        }
        if (b != 5) {
            Kc.a((byte) 1, "InMobi", "Invalid state passed in fireErrorScenarioCallback");
            Z9 z94 = this.f;
            if (z94 != null) {
                z94.b("InMobi", "Invalid state passed in fireErrorScenarioCallback");
                return;
            }
            return;
        }
        Kc.a((byte) 1, "InMobi", "Ad will be dismissed, Internal error");
        Z9 z95 = this.f;
        if (z95 != null) {
            z95.b("InMobi", "Ad will be dismissed, Internal error");
        }
        C4551ib c4551ib = this.h;
        if (c4551ib != null) {
            c4551ib.b((byte) 4);
        }
        a();
    }

    public final void d(final AdMetaInfo adMetaInfo) {
        Z9 z9 = this.f;
        if (z9 != null) {
            z9.c("InterstitialUnifiedAdManager", "onLoadSuccess");
        }
        super.c(adMetaInfo);
        Z9 z92 = this.f;
        if (z92 != null) {
            z92.d("InterstitialUnifiedAdManager", "AdManager state - LOADED");
        }
        this.f6123a = (byte) 2;
        this.d.post(new Runnable() { // from class: com.inmobi.media.kb$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C4606kb.b(this.f$0, adMetaInfo);
            }
        });
    }

    @Override // com.inmobi.media.Qm
    public final AbstractC4683n1 f() {
        return this.h;
    }

    public final boolean h() throws JSONException {
        byte b = this.f6123a;
        if (b == 1) {
            Z9 z9 = this.f;
            if (z9 != null) {
                z9.b("InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            Kc.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            a(false, (short) 2147);
            return false;
        }
        if (b == 7) {
            Kc.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            Z9 z92 = this.f;
            if (z92 != null) {
                z92.b("InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            a(false, (short) 2168);
            return false;
        }
        if (b == 5) {
            C4551ib c4551ib = this.h;
            if (c4551ib != null) {
                Kc.a((byte) 1, "InMobi", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + c4551ib.l);
                Z9 z93 = this.f;
                if (z93 != null) {
                    C4551ib c4551ib2 = this.h;
                    z93.b("InMobi", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + (c4551ib2 != null ? c4551ib2.l : null));
                }
                a(false, (short) 2148);
            }
            return false;
        }
        if (!this.i) {
            return true;
        }
        C4551ib c4551ib3 = this.h;
        if (c4551ib3 != null) {
            c4551ib3.d((short) 2149);
        }
        Kc.a((byte) 1, "InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
        Z9 z94 = this.f;
        if (z94 != null) {
            z94.b("InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
        }
        return false;
    }

    public final void i() {
        C4551ib c4551ib;
        Z9 z9 = this.f;
        if (z9 != null) {
            z9.a("InterstitialUnifiedAdManager", "render");
        }
        C4551ib c4551ib2 = this.h;
        if (c4551ib2 == null) {
            throw new IllegalStateException("Please make an ad request first in order to start loading the ad.");
        }
        if (c4551ib2.b == 4 && this.e != null) {
            Z9 z92 = this.f;
            if (z92 != null) {
                z92.c("InterstitialUnifiedAdManager", "already in ready state");
            }
            AdMetaInfo adMetaInfo = this.e;
            Intrinsics.checkNotNull(adMetaInfo);
            d(adMetaInfo);
            return;
        }
        if (this.i) {
            Z9 z93 = this.f;
            if (z93 != null) {
                z93.b("InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
            }
            Kc.a((byte) 1, "InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
            b(this.h, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            C4551ib c4551ib3 = this.h;
            if (c4551ib3 != null) {
                c4551ib3.c((short) 2128);
                return;
            }
            return;
        }
        C4551ib c4551ib4 = this.h;
        com.inmobi.media.ads.network.common.model.Ad adB = c4551ib4 != null ? c4551ib4.b(0) : null;
        C4551ib c4551ib5 = this.h;
        boolean zA = a("InMobi", String.valueOf(c4551ib5 != null ? c4551ib5.l : null));
        if (adB == null) {
            Z9 z94 = this.f;
            if (z94 != null) {
                z94.b("InterstitialUnifiedAdManager", "ad is null. failure");
            }
            b(this.h, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            C4551ib c4551ib6 = this.h;
            if (c4551ib6 != null) {
                c4551ib6.b((short) 2166);
            }
        }
        if (this.e == null) {
            Z9 z95 = this.f;
            if (z95 != null) {
                z95.b("InterstitialUnifiedAdManager", "ad meta info is null. failure");
            }
            b(this.h, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            C4551ib c4551ib7 = this.h;
            if (c4551ib7 != null) {
                c4551ib7.b((short) 2167);
            }
        }
        if (adB == null || !zA) {
            return;
        }
        PublisherCallbacks publisherCallbacks = this.c;
        if (publisherCallbacks != null && publisherCallbacks.getType() == 1 && (c4551ib = this.h) != null) {
            c4551ib.d((byte) 1);
        }
        Z9 z96 = this.f;
        if (z96 != null) {
            z96.d("InterstitialUnifiedAdManager", "AdManager state - LOADING_INTO_VIEW");
        }
        this.f6123a = (byte) 8;
        C4551ib c4551ib8 = this.h;
        if (c4551ib8 != null) {
            c4551ib8.Z();
        }
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public final void d() throws JSONException {
        Z9 z9 = this.f;
        if (z9 != null) {
            z9.a("InterstitialUnifiedAdManager", "showTimeOut");
        }
        C4551ib c4551ib = this.h;
        if (c4551ib != null) {
            if (c4551ib.b != 6 && c4551ib.b != 7) {
                a(true, (short) 2159);
            } else {
                c4551ib.f(this);
            }
        }
    }

    public static final void a(C4606kb c4606kb) {
        Z9 z9 = c4606kb.f;
        if (z9 != null) {
            z9.a("InterstitialUnifiedAdManager", "callback - onAdDismissed");
        }
        PublisherCallbacks publisherCallbacks = c4606kb.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDismissed();
        }
    }

    public static final void a(C4606kb c4606kb, AdMetaInfo adMetaInfo) {
        Z9 z9 = c4606kb.f;
        if (z9 != null) {
            z9.a("InterstitialUnifiedAdManager", "callback - onAdFetchSuccessful");
        }
        PublisherCallbacks publisherCallbacks = c4606kb.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdFetchSuccessful(adMetaInfo);
        }
    }

    public final void a(boolean z, short s) throws JSONException {
        C4551ib c4551ib;
        Z9 z9 = this.f;
        if (z9 != null) {
            z9.c("InterstitialUnifiedAdManager", "onShowFailure");
        }
        if (s != 0 && (c4551ib = this.h) != null) {
            c4551ib.d(s);
        }
        this.d.post(new Runnable() { // from class: com.inmobi.media.kb$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C4606kb.c(this.f$0);
            }
        });
        if (z) {
            Z9 z92 = this.f;
            if (z92 != null) {
                z92.d("InterstitialUnifiedAdManager", "AdManager state - FAILED");
            }
            this.f6123a = (byte) 6;
            C4551ib c4551ib2 = this.h;
            if (c4551ib2 != null) {
                c4551ib2.d();
            }
        }
        Z9 z93 = this.f;
        if (z93 != null) {
            z93.a();
        }
    }

    public static final void c(C4606kb c4606kb) {
        Z9 z9 = c4606kb.f;
        if (z9 != null) {
            z9.a("InterstitialUnifiedAdManager", "callback - onAdDisplayFailed");
        }
        PublisherCallbacks publisherCallbacks = c4606kb.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDisplayFailed();
        }
        Z9 z92 = c4606kb.f;
        if (z92 != null) {
            z92.a();
        }
        C4551ib c4551ib = c4606kb.h;
        if (c4551ib != null) {
            c4551ib.b((byte) 4);
        }
    }

    public final void a(Activity activity) {
        C4393cm c4393cm;
        Z9 z9 = this.f;
        if (z9 != null) {
            z9.a("InterstitialUnifiedAdManager", "show");
        }
        C4551ib c4551ib = this.h;
        if (c4551ib != null && (c4393cm = c4551ib.I) != null) {
            c4393cm.b = true;
        }
        if (c4551ib != null) {
            c4551ib.S();
        }
        if (h()) {
            if (!AbstractC5023z7.a()) {
                if (this.h != null) {
                    a(true, (short) 2141);
                    return;
                }
                return;
            }
            C4551ib c4551ib2 = this.h;
            if (c4551ib2 == null || !c4551ib2.d((byte) 4)) {
                return;
            }
            this.i = true;
            C4551ib c4551ib3 = this.h;
            if (c4551ib3 != null) {
                c4551ib3.a(this, activity);
            }
        }
    }

    public final void a(C4360bi pubSettings, Context context, boolean z, String logType) {
        C4551ib c4551ib;
        Ej ejJ;
        C4551ib c4551ib2;
        Intrinsics.checkNotNullParameter(pubSettings, "pubSettings");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logType, "logType");
        if (this.h == null) {
            C4907v0 c4907v0 = new C4907v0("int");
            c4907v0.b = pubSettings.f6357a;
            c4907v0.d = pubSettings.c;
            c4907v0.c = pubSettings.d;
            c4907v0.e = pubSettings.h;
            c4907v0.k = pubSettings.f;
            this.h = new C4551ib(context, c4907v0.a(), this);
        }
        if (z) {
            g();
        }
        String str = pubSettings.h;
        if (str != null) {
            Z9 z9 = this.f;
            if (z9 != null) {
                z9.a();
            }
            Z9 z9A = AbstractC4531hj.a(logType, str);
            this.f = z9A;
            if (z9A != null) {
                z9A.a("InterstitialUnifiedAdManager", "Ad Unit initialised");
            }
            Z9 logger = this.f;
            if (logger != null && (c4551ib2 = this.h) != null) {
                Intrinsics.checkNotNullParameter(logger, "logger");
                c4551ib2.i = logger;
                C4371c0 c4371c0 = c4551ib2.u;
                c4371c0.getClass();
                Intrinsics.checkNotNullParameter(logger, "logger");
                c4371c0.f = logger;
            }
            Z9 z92 = this.f;
            if (z92 != null) {
                z92.a("InterstitialUnifiedAdManager", "adding interstitialAdUnit in referenceTracker");
            }
            C4551ib c4551ib3 = this.h;
            Intrinsics.checkNotNull(c4551ib3);
            AbstractC4531hj.a(c4551ib3, this.f);
        }
        C4551ib c4551ib4 = this.h;
        if (c4551ib4 != null) {
            c4551ib4.a(context);
        }
        C4551ib c4551ib5 = this.h;
        if (c4551ib5 != null) {
            c4551ib5.a(pubSettings.d);
        }
        C4551ib c4551ib6 = this.h;
        if (c4551ib6 != null) {
            c4551ib6.M();
        }
        if (pubSettings.e && (c4551ib = this.h) != null && (ejJ = c4551ib.j()) != null) {
            c4551ib.H = true;
            ejJ.m();
        }
        WatermarkData watermarkData = this.g;
        if (watermarkData != null) {
            C4551ib c4551ib7 = this.h;
            if (c4551ib7 != null) {
                Intrinsics.checkNotNullParameter(watermarkData, "watermarkData");
                c4551ib7.A = watermarkData;
                Ej ejR = c4551ib7.r();
                if (ejR != null) {
                    ejR.setWatermark(watermarkData);
                }
            }
            Z9 z93 = this.f;
            if (z93 != null) {
                z93.c("InterstitialUnifiedAdManager", "setting up watermark");
            }
        }
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public final void b() throws JSONException {
        this.d.post(new Runnable() { // from class: com.inmobi.media.kb$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                C4606kb.b(this.f$0);
            }
        });
        Z9 z9 = this.f;
        if (z9 != null) {
            z9.d("InterstitialUnifiedAdManager", "AdManager state - DISPLAY_FAILED");
        }
        this.f6123a = (byte) 6;
        C4551ib c4551ib = this.h;
        if (c4551ib != null) {
            c4551ib.d();
        }
        Z9 z92 = this.f;
        if (z92 != null) {
            z92.a();
        }
    }

    @Override // com.inmobi.media.Qm, com.inmobi.media.AbstractC4541i1
    public final void b(final AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Z9 z9 = this.f;
        if (z9 != null) {
            z9.c("InterstitialUnifiedAdManager", "onAdFetchSuccess");
        }
        this.e = info;
        if (this.h == null) {
            Z9 z92 = this.f;
            if (z92 != null) {
                z92.b("InterstitialUnifiedAdManager", "onAdFetchSuccess - adUnit is null - fail");
            }
            a((AbstractC4683n1) null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            a((short) 2190);
            return;
        }
        super.b(info);
        this.d.post(new Runnable() { // from class: com.inmobi.media.kb$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                C4606kb.a(this.f$0, info);
            }
        });
    }

    public static final void b(C4606kb c4606kb) {
        Z9 z9 = c4606kb.f;
        if (z9 != null) {
            z9.a("InterstitialUnifiedAdManager", "callback - onAdDisplayFailed");
        }
        PublisherCallbacks publisherCallbacks = c4606kb.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDisplayFailed();
        }
        C4551ib c4551ib = c4606kb.h;
        if (c4551ib != null) {
            c4551ib.b((byte) 4);
        }
    }

    public static final void b(C4606kb c4606kb, AdMetaInfo adMetaInfo) {
        Z9 z9 = c4606kb.f;
        if (z9 != null) {
            z9.a("InterstitialUnifiedAdManager", "callback - onAdLoadSucceeded");
        }
        PublisherCallbacks publisherCallbacks = c4606kb.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdLoadSucceeded(adMetaInfo);
        }
    }

    @Override // com.inmobi.media.Qm, com.inmobi.media.AbstractC4541i1
    public final void a(AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        super.a(info);
        C4551ib c4551ib = this.h;
        if (c4551ib != null) {
            c4551ib.T();
        }
        this.i = false;
    }

    @Override // com.inmobi.media.Qm
    public final void a(WatermarkData watermarkData) {
        Intrinsics.checkNotNullParameter(watermarkData, "watermarkData");
        super.a(watermarkData);
        C4551ib c4551ib = this.h;
        if (c4551ib != null) {
            Intrinsics.checkNotNullParameter(watermarkData, "watermarkData");
            c4551ib.A = watermarkData;
            Ej ejR = c4551ib.r();
            if (ejR != null) {
                ejR.setWatermark(watermarkData);
            }
        }
    }
}

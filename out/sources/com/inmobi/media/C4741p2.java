package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiAudio;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.p2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4741p2 extends Qm {
    public C4485g2 h;
    public C4485g2 i;
    public C4485g2 j;
    public C4485g2 k;

    public C4741p2(InMobiAudio.a callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.c = callbacks;
    }

    public static final void a(C4741p2 c4741p2, AdMetaInfo adMetaInfo) {
        PublisherCallbacks publisherCallbacks = c4741p2.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdFetchSuccessful(adMetaInfo);
        }
    }

    public static final void b(C4741p2 c4741p2, AdMetaInfo adMetaInfo) {
        PublisherCallbacks publisherCallbacks = c4741p2.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdLoadSucceeded(adMetaInfo);
        }
    }

    @Override // com.inmobi.media.Qm, com.inmobi.media.AbstractC4541i1
    public final void c(final AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.c(str, "onAdLoadSucceeded " + this);
        }
        super.c(info);
        this.f6123a = (byte) 0;
        Z9 z92 = this.f;
        if (z92 != null) {
            String str2 = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            z92.d(str2, "AdManager state - CREATED");
        }
        Z9 z93 = this.f;
        if (z93 != null) {
            String str3 = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            z93.a(str3, "Ad load successful, providing callback");
        }
        this.d.post(new Runnable() { // from class: com.inmobi.media.p2$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C4741p2.b(this.f$0, info);
            }
        });
    }

    @Override // com.inmobi.media.Qm
    public final AbstractC4683n1 f() {
        return m() ? this.j : this.k;
    }

    @Override // com.inmobi.media.Qm
    public final void g() {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "submitAdLoadCalled " + this);
        }
        C4485g2 c4485g2 = this.k;
        if (c4485g2 != null) {
            c4485g2.Q();
        }
    }

    public final void h() {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "clear " + this);
        }
        p();
        C4485g2 c4485g2 = this.h;
        if (c4485g2 != null) {
            c4485g2.d();
        }
        this.h = null;
        C4485g2 c4485g22 = this.i;
        if (c4485g22 != null) {
            c4485g22.d();
        }
        this.i = null;
        this.j = null;
        this.k = null;
        this.b = null;
    }

    public final void i() {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "pause " + this);
        }
        C4485g2 c4485g2 = this.j;
        if (c4485g2 != null) {
            c4485g2.Y();
        }
    }

    public final void j() {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.c(str, "registerLifeCycleCallbacks " + this);
        }
        C4485g2 c4485g2 = this.h;
        if (c4485g2 != null) {
            c4485g2.a0();
        }
        C4485g2 c4485g22 = this.i;
        if (c4485g22 != null) {
            c4485g22.a0();
        }
    }

    public final void k() {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "loadIntoView " + this);
        }
        C4485g2 c4485g2 = this.k;
        if (c4485g2 == null) {
            throw new IllegalStateException("Please make an ad request first in order to start loading the ad.");
        }
        if (a("InMobi", String.valueOf(c4485g2.l.f6808a))) {
            this.f6123a = (byte) 8;
            Z9 z92 = this.f;
            if (z92 != null) {
                String str2 = AbstractC4769q2.f6649a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                z92.d(str2, "AdManager state - LOADING_INTO_VIEW");
            }
            c4485g2.b0();
        }
    }

    public final void l() {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "resume " + this);
        }
        C4485g2 c4485g2 = this.j;
        if (c4485g2 != null) {
            c4485g2.Z();
        }
    }

    public final boolean m() {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.c(str, "shouldUseForegroundUnit " + this);
        }
        C4485g2 c4485g2 = this.j;
        Byte bValueOf = c4485g2 != null ? Byte.valueOf(c4485g2.b) : null;
        Z9 z92 = this.f;
        if (z92 != null) {
            String str2 = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            z92.d(str2, "State - " + bValueOf);
        }
        if (bValueOf != null && bValueOf.byteValue() == 4) {
            return true;
        }
        if (bValueOf == null || bValueOf.byteValue() != 7) {
            return bValueOf != null && bValueOf.byteValue() == 6;
        }
        return true;
    }

    public final void n() {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "submitAdShowCalled " + this);
        }
        C4485g2 c4485g2 = this.k;
        if (c4485g2 != null) {
            c4485g2.S();
        }
    }

    public final void o() {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "swapAdUnits " + this);
        }
        C4485g2 c4485g2 = this.j;
        if (Intrinsics.areEqual(c4485g2, this.h)) {
            this.j = this.i;
            this.k = this.h;
        } else if (Intrinsics.areEqual(c4485g2, this.i) || c4485g2 == null) {
            this.j = this.h;
            this.k = this.i;
        }
    }

    public final void p() {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.c(str, "unregisterLifecycleCallbacks " + this);
        }
        C4485g2 c4485g2 = this.h;
        if (c4485g2 != null) {
            c4485g2.d0();
        }
        C4485g2 c4485g22 = this.i;
        if (c4485g22 != null) {
            c4485g22.d0();
        }
    }

    public final boolean a(long j) {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.c(str, "checkForRefreshRate " + this);
        }
        if (this.k == null) {
            return false;
        }
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        int minRefreshInterval = ((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getAudio().getMinRefreshInterval();
        if (SystemClock.elapsedRealtime() - j >= minRefreshInterval * 1000) {
            return true;
        }
        a((short) 2175);
        b(this.k, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST).setCustomMessage("Ad cannot be refreshed before " + minRefreshInterval + " seconds"));
        String str2 = AbstractC4769q2.f6649a;
        Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
        C4485g2 c4485g2 = this.k;
        Kc.a((byte) 1, str2, "Ad cannot be refreshed before " + minRefreshInterval + " seconds (AdPlacement Id = " + (c4485g2 != null ? c4485g2.l : null) + ")");
        Z9 z92 = this.f;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            C4485g2 c4485g22 = this.k;
            z92.b(str2, "Ad cannot be refreshed before " + minRefreshInterval + " seconds (AdPlacement Id = " + (c4485g22 != null ? c4485g22.l : null) + ")");
        }
        return false;
    }

    public final void b(String adSize) {
        Intrinsics.checkNotNullParameter(adSize, "adSize");
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "load 1 " + this);
        }
        C4485g2 c4485g2 = this.k;
        if (c4485g2 != null && a("InMobi", String.valueOf(c4485g2.l.f6808a), this.c) && c4485g2.d((byte) 1)) {
            this.f6123a = (byte) 1;
            Z9 z92 = this.f;
            if (z92 != null) {
                String str2 = AbstractC4769q2.f6649a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                z92.d(str2, "AdManager state - LOADING");
            }
            this.e = null;
            c4485g2.d(adSize);
            c4485g2.b(false);
        }
    }

    @Override // com.inmobi.media.Qm, com.inmobi.media.AbstractC4541i1
    public final void b(final AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.c(str, "onAdFetchSuccess " + this);
        }
        C4485g2 c4485g2 = this.k;
        if ((c4485g2 != null ? c4485g2.b(0) : null) == null) {
            Z9 z92 = this.f;
            if (z92 != null) {
                String str2 = AbstractC4769q2.f6649a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                z92.b(str2, "adObject is null, fetch failed");
            }
            a((AbstractC4683n1) null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
        Z9 z93 = this.f;
        if (z93 != null) {
            String str3 = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            z93.a(str3, "Ad fetch successful, calling loadIntoView()");
        }
        super.b(info);
        this.d.post(new Runnable() { // from class: com.inmobi.media.p2$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C4741p2.a(this.f$0, info);
            }
        });
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public final void b() {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "onAdShowFailed " + this);
        }
        this.d.post(new Runnable() { // from class: com.inmobi.media.p2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C4741p2.a(this.f$0);
            }
        });
    }

    public final void b(RelativeLayout relativeLayout) {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "showAudioAd");
        }
        C4485g2 c4485g2 = this.j;
        if (c4485g2 != null && c4485g2.b == 7) {
            String str2 = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            Kc.a((byte) 1, str2, "An ad is currently being viewed by the user. Please wait for the user to close the ad before showing another ad.");
            Z9 z92 = this.f;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                z92.b(str2, "ad is active");
            }
            C4485g2 c4485g22 = this.k;
            if (c4485g22 != null) {
                c4485g22.f((short) 15);
                return;
            }
            return;
        }
        C4485g2 c4485g23 = this.k;
        if (c4485g23 != null) {
            Z9 z93 = c4485g23.i;
            if (z93 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                z93.c("n1", "canProceedToShow");
            }
            if (c4485g23.A()) {
                Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                Kc.a((byte) 1, "n1", "Ad Show has failed because current ad is expired. Please call load() again.");
                Z9 z94 = c4485g23.i;
                if (z94 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                    z94.b("n1", "ad is expired");
                }
                c4485g23.e0();
                return;
            }
            byte b = c4485g23.b;
            if (b == 1 || b == 2) {
                Kc.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
                Z9 z95 = c4485g23.i;
                if (z95 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                    z95.b("n1", "ad is not ready");
                }
                Z9 z96 = c4485g23.i;
                if (z96 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                    z96.a("n1", "callback - onShowFailure");
                }
                c4485g23.f((short) 2152);
                return;
            }
            if (b == 3) {
                Kc.a((byte) 1, "InMobi", "Ad Load has Failed. Please call load() again.");
                c4485g23.f((short) 0);
                Z9 z97 = c4485g23.i;
                if (z97 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                    z97.a("n1", "callback - onShowFailure");
                }
                Z9 z98 = c4485g23.i;
                if (z98 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                    z98.b("n1", "ad is failed");
                    return;
                }
                return;
            }
            if (b == 8) {
                Kc.a((byte) 1, "InMobi", "Ad Load has Failed. Please call load() again.");
                c4485g23.f((short) 0);
                Z9 z99 = c4485g23.i;
                if (z99 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                    z99.a("n1", "callback - onShowFailure");
                }
                Z9 z910 = c4485g23.i;
                if (z910 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                    z910.b("n1", "ad is unloaded");
                    return;
                }
                return;
            }
            if (b == 0) {
                Kc.a((byte) 1, "InMobi", "Ad Show has Failed. Please call load() before calling show().");
                c4485g23.f((short) 0);
                Z9 z911 = c4485g23.i;
                if (z911 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                    z911.a("n1", "callback - onShowFailure");
                }
                Z9 z912 = c4485g23.i;
                if (z912 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                    z912.b("n1", "show called before load");
                    return;
                }
                return;
            }
            o();
            a(relativeLayout);
        }
    }

    public final void b(short s) {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.b(str, "submitAdLoadFailed " + this);
        }
        C4485g2 c4485g2 = this.k;
        if (c4485g2 != null) {
            c4485g2.c((short) 15);
        }
    }

    public final void a(RelativeLayout relativeLayout) {
        Ej ejJ;
        C4961x0 c4961x0;
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "displayAd " + this);
        }
        C4485g2 c4485g2 = this.j;
        if (c4485g2 == null || (ejJ = c4485g2.j()) == null) {
            return;
        }
        Tp viewableAd = ejJ.getViewableAd();
        C4485g2 c4485g22 = this.j;
        if (c4485g22 != null && (c4961x0 = c4485g22.l) != null && c4961x0.l) {
            ejJ.m();
        }
        ViewParent parent = ejJ.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        View viewC = viewableAd.c();
        viewableAd.a((Map) null);
        C4485g2 c4485g23 = this.k;
        if (c4485g23 != null) {
            c4485g23.Y();
        }
        if (viewGroup == null) {
            relativeLayout.addView(viewC, layoutParams);
        } else {
            viewGroup.removeAllViews();
            viewGroup.addView(viewC, layoutParams);
        }
        C4485g2 c4485g24 = this.k;
        if (c4485g24 != null) {
            c4485g24.d();
        }
    }

    @Override // com.inmobi.media.Qm, com.inmobi.media.AbstractC4541i1
    public final void a() {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "onAdDismissed " + this);
        }
        this.f6123a = (byte) 0;
        Z9 z92 = this.f;
        if (z92 != null) {
            String str2 = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            z92.d(str2, "AdManager state - CREATED");
        }
        Z9 z93 = this.f;
        if (z93 != null) {
            z93.a();
        }
        super.a();
    }

    @Override // com.inmobi.media.Qm, com.inmobi.media.AbstractC4541i1
    public final void a(AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "onAdDisplayed");
        }
        super.a(info);
        AbstractC4683n1 abstractC4683n1F = f();
        if (abstractC4683n1F != null) {
            abstractC4683n1F.T();
        }
    }

    @Override // com.inmobi.media.Qm, com.inmobi.media.AbstractC4541i1
    public final void a(AbstractC4683n1 abstractC4683n1, InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.b(str, "onAdLoadFailed");
        }
        Z9 z92 = this.f;
        if (z92 != null) {
            z92.a();
        }
    }

    public static final void a(C4741p2 c4741p2) {
        Z9 z9 = c4741p2.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "callback - onAdDisplayFailed");
        }
        PublisherCallbacks publisherCallbacks = c4741p2.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDisplayFailed();
        }
        Z9 z92 = c4741p2.f;
        if (z92 != null) {
            z92.a();
        }
    }

    public final void a(final InMobiAudio audio) {
        Intrinsics.checkNotNullParameter(audio, "audio");
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.a(str, "show called");
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                b(audio);
            } else {
                this.d.post(new Runnable() { // from class: com.inmobi.media.p2$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4741p2.a(this.f$0, audio);
                    }
                });
            }
        } catch (Exception e) {
            C4485g2 c4485g2 = this.k;
            if (c4485g2 != null) {
                c4485g2.f((short) 26);
            }
            String str2 = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            Kc.a((byte) 1, str2, "Unable to show ad; SDK encountered an unexpected error");
            Z9 z92 = this.f;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                z92.b(str2, "Show failed with unexpected error: " + e.getMessage());
            }
            Lazy lazy = Ba.f5784a;
            U9.a(e);
        }
    }

    @Override // com.inmobi.media.Qm
    public final void a(short s) {
        Z9 z9 = this.f;
        if (z9 != null) {
            String str = AbstractC4769q2.f6649a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            z9.b(str, "submitAdLoadDroppedAtSDK " + this);
        }
        C4485g2 c4485g2 = this.k;
        if (c4485g2 != null) {
            c4485g2.b(s);
        }
    }

    public final void a(Context context, C4360bi pubSettings, String adSize) {
        String m10Context;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pubSettings, "pubSettings");
        Intrinsics.checkNotNullParameter(adSize, "adSize");
        String str = AbstractC4769q2.f6649a;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
        String str2 = "initialize " + this;
        C4907v0 c4907v0 = new C4907v0("audio");
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            m10Context = "activity";
        } else {
            m10Context = "others";
        }
        Intrinsics.checkNotNullParameter(m10Context, "m10Context");
        c4907v0.j = m10Context;
        c4907v0.b = pubSettings.f6357a;
        c4907v0.d = pubSettings.c;
        c4907v0.c = pubSettings.d;
        Intrinsics.checkNotNullParameter(adSize, "adSize");
        c4907v0.g = adSize;
        c4907v0.i = pubSettings.e;
        c4907v0.e = pubSettings.h;
        c4907v0.k = pubSettings.f;
        C4961x0 c4961x0A = c4907v0.a();
        C4485g2 c4485g2 = this.h;
        if (c4485g2 != null && this.i != null) {
            c4485g2.a(context, c4961x0A, this);
            C4485g2 c4485g22 = this.i;
            if (c4485g22 != null) {
                c4485g22.a(context, c4961x0A, this);
            }
        } else {
            this.h = new C4485g2(context, c4961x0A, this);
            this.i = new C4485g2(context, c4961x0A, this);
            this.k = this.h;
        }
        String str3 = pubSettings.h;
        if (str3 != null) {
            Z9 z9 = this.f;
            if (z9 != null) {
                z9.a();
            }
            Z9 z9A = AbstractC4531hj.a("audio", str3);
            this.f = z9A;
            if (z9A != null) {
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                z9A.a(str, "adding audioAdUnit1 to reference tracker");
            }
            C4485g2 c4485g23 = this.h;
            Intrinsics.checkNotNull(c4485g23);
            AbstractC4531hj.a(c4485g23, this.f);
            Z9 z92 = this.f;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                z92.a(str, "adding audioAdUnit2 to reference tracker");
            }
            C4485g2 c4485g24 = this.i;
            Intrinsics.checkNotNull(c4485g24);
            AbstractC4531hj.a(c4485g24, this.f);
        }
    }

    public static final void a(C4741p2 c4741p2, RelativeLayout relativeLayout) {
        c4741p2.b(relativeLayout);
    }
}

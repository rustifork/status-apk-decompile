package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Qm extends AbstractC4541i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f6123a;
    public Boolean b;
    public PublisherCallbacks c;
    public final Handler d = new Handler(Looper.getMainLooper());
    public AdMetaInfo e;
    public Z9 f;
    public WatermarkData g;

    public static final void a(AbstractC4683n1 abstractC4683n1, Qm qm, InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (abstractC4683n1 != null) {
            abstractC4683n1.b((byte) 1);
        }
        Z9 z9 = qm.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.a("Qm", "callback - onAdLoadFailed");
        }
        PublisherCallbacks publisherCallbacks = qm.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdLoadFailed(inMobiAdRequestStatus);
        }
        Z9 z92 = qm.f;
        if (z92 != null) {
            z92.a();
        }
    }

    public final void b(final AbstractC4683n1 abstractC4683n1, final InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "onLoadFailure " + this);
        }
        Z9 z92 = this.f;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z92.d("Qm", "AdManager state - LOAD_FAILED");
        }
        this.f6123a = (byte) 3;
        this.d.post(new Runnable() { // from class: com.inmobi.media.Qm$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                Qm.a(abstractC4683n1, this, status);
            }
        });
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public final void c() {
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "onAdWillShow " + this);
        }
        byte b = this.f6123a;
        if (b == 4 || b == 5) {
            return;
        }
        this.d.post(new Runnable() { // from class: com.inmobi.media.Qm$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                Qm.b(this.f$0);
            }
        });
        Z9 z92 = this.f;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z92.d("Qm", "AdManager state - WILL_DISPLAY");
        }
        this.f6123a = (byte) 4;
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public final void e() {
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "onUserLeftApplication " + this);
        }
        this.d.post(new Runnable() { // from class: com.inmobi.media.Qm$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Qm.c(this.f$0);
            }
        });
    }

    public abstract AbstractC4683n1 f();

    public void g() {
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "submitAdLoadCalled " + this);
        }
        AbstractC4683n1 abstractC4683n1F = f();
        if (abstractC4683n1F != null) {
            abstractC4683n1F.Q();
        }
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public final void a(final InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "onAdFetchFailed " + this);
        }
        this.f6123a = (byte) 3;
        this.d.post(new Runnable() { // from class: com.inmobi.media.Qm$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                Qm.a(this.f$0, status);
            }
        });
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public void b(AdMetaInfo info) {
        AbstractC4683n1 abstractC4683n1F;
        Intrinsics.checkNotNullParameter(info, "info");
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "onAdFetchSuccess " + this);
        }
        Z9 z92 = this.f;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z92.d("Qm", "AdManager state - FETCHED");
        }
        this.f6123a = (byte) 7;
        PublisherCallbacks publisherCallbacks = this.c;
        if (publisherCallbacks == null || publisherCallbacks.getType() != 1 || (abstractC4683n1F = f()) == null) {
            return;
        }
        abstractC4683n1F.b((byte) 2);
    }

    public static final void a(Qm qm, InMobiAdRequestStatus inMobiAdRequestStatus) {
        Z9 z9 = qm.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.a("Qm", "callback - onAdFetchFailed");
        }
        PublisherCallbacks publisherCallbacks = qm.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdFetchFailed(inMobiAdRequestStatus);
        }
        Z9 z92 = qm.f;
        if (z92 != null) {
            z92.a();
        }
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public void c(AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "onAdLoadSucceeded " + this);
        }
        this.e = info;
        AbstractC4683n1 abstractC4683n1F = f();
        if (abstractC4683n1F != null) {
            abstractC4683n1F.b((byte) 1);
        }
    }

    public static final void b(Qm qm) {
        Z9 z9 = qm.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.a("Qm", "callback - onAdWillShow");
        }
        PublisherCallbacks publisherCallbacks = qm.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdWillDisplay();
        }
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public void a(final AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "onAdDisplayed " + this);
        }
        if (this.f6123a != 5) {
            this.e = info;
            this.d.post(new Runnable() { // from class: com.inmobi.media.Qm$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    Qm.a(this.f$0, info);
                }
            });
            Z9 z92 = this.f;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
                z92.d("Qm", "AdManager state - DISPLAYED");
            }
            this.f6123a = (byte) 5;
        }
    }

    public static final void c(Qm qm) {
        Z9 z9 = qm.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.a("Qm", "callback - onUserLeftApplication");
        }
        PublisherCallbacks publisherCallbacks = qm.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onUserLeftApplication();
        }
    }

    public static final void a(Qm qm, AdMetaInfo adMetaInfo) {
        Z9 z9 = qm.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.a("Qm", "callback - onAdDisplayed");
        }
        PublisherCallbacks publisherCallbacks = qm.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDisplayed(adMetaInfo);
        }
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public void a(AbstractC4683n1 abstractC4683n1, InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "onAdLoadFailed " + this);
        }
        b(abstractC4683n1, status);
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public final void a(final HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "onAdInteraction " + this);
        }
        this.d.post(new Runnable() { // from class: com.inmobi.media.Qm$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                Qm.a(this.f$0, params);
            }
        });
    }

    public static final void a(Qm qm, Map map) {
        Z9 z9 = qm.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.a("Qm", "callback - onAdClicked");
        }
        PublisherCallbacks publisherCallbacks = qm.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdClicked(map);
        }
    }

    public final void a(PublisherCallbacks callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.a("Qm", "getSignals " + this);
        }
        if (f() != null) {
            this.c = callbacks;
            callbacks.onRequestPayloadCreationFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID));
        }
    }

    public void a(byte[] bArr, PublisherCallbacks callbacks) {
        C4551ib c4551ib;
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "load " + this);
        }
        if (Intrinsics.areEqual(this.b, Boolean.TRUE)) {
            Kc.a((byte) 1, "InMobi", "Cannot call load(byte[]) API after load() API is called");
            Z9 z92 = this.f;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
                z92.a("Qm", "Cannot call load(byte[]) API after load() API is called");
            }
            C4606kb c4606kb = (C4606kb) this;
            b(c4606kb.h, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            C4551ib c4551ib2 = c4606kb.h;
            if (c4551ib2 != null) {
                c4551ib2.b((short) 2140);
                return;
            }
            return;
        }
        this.b = Boolean.FALSE;
        this.f6123a = (byte) 1;
        Z9 logger = this.f;
        if (logger != null && (c4551ib = ((C4606kb) this).h) != null) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            c4551ib.i = logger;
            C4371c0 c4371c0 = c4551ib.u;
            c4371c0.getClass();
            Intrinsics.checkNotNullParameter(logger, "logger");
            c4371c0.f = logger;
        }
        C4606kb c4606kb2 = (C4606kb) this;
        C4551ib c4551ib3 = c4606kb2.h;
        if (c4551ib3 == null || c4551ib3 == null || !c4551ib3.d((byte) 1)) {
            return;
        }
        Z9 z93 = this.f;
        if (z93 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z93.a("Qm", "load starting. Started INTERNAL_LOAD_TIMER");
        }
        this.c = callbacks;
        C4551ib c4551ib4 = c4606kb2.h;
        if (c4551ib4 != null) {
            c4551ib4.a(bArr);
        }
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public final void a(final HashMap rewards, final Oj oj) {
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "onAdRewardActionCompleted " + this);
        }
        this.d.post(new Runnable() { // from class: com.inmobi.media.Qm$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                Qm.a(this.f$0, oj, rewards);
            }
        });
    }

    public static final void a(Qm qm, Oj oj, Map map) {
        C4852t1 c4852t1;
        Z9 z9 = qm.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.a("Qm", "callback - onRewardsUnlocked");
        }
        PublisherCallbacks publisherCallbacks = qm.c;
        if (publisherCallbacks == null) {
            if (oj != null) {
                oj.a((short) 2426);
                return;
            }
            return;
        }
        publisherCallbacks.onRewardsUnlocked(map);
        AbstractC4683n1 abstractC4683n1F = qm.f();
        long j = (abstractC4683n1F == null || (c4852t1 = abstractC4683n1F.z) == null) ? 0L : c4852t1.j;
        CoroutineScope coroutineScope = AbstractC4903un.f6756a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        if (oj != null) {
            Map mapA = oj.a();
            mapA.put("latency", Long.valueOf(jElapsedRealtime));
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("RewardDelivered", mapA, EnumC4704nm.f6602a);
        }
    }

    public void a(WatermarkData watermarkData) {
        Intrinsics.checkNotNullParameter(watermarkData, "watermarkData");
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "setWatermark - " + watermarkData.getWatermarkBase64EncodedString());
        }
        this.g = watermarkData;
    }

    public final boolean a(String tag, String placementString, PublisherCallbacks publisherCallbacks) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(placementString, "placementString");
        Z9 z9 = this.f;
        if (z9 != null) {
            z9.c(tag, "canProceedToLoad " + this);
        }
        PublisherCallbacks publisherCallbacks2 = this.c;
        if (publisherCallbacks2 != null && publisherCallbacks != null && publisherCallbacks2.getType() != publisherCallbacks.getType()) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            Kc.a((byte) 1, "Qm", "preload() and load() cannot be called on the same instance, please use a different instance.");
            Z9 z92 = this.f;
            if (z92 != null) {
                z92.b(tag, "preload() and load() cannot be called on the same instance, please use a different instance.");
            }
            AbstractC4683n1 abstractC4683n1F = f();
            if (abstractC4683n1F != null) {
                abstractC4683n1F.b((short) 2005);
            }
            b(f(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            return false;
        }
        byte b = this.f6123a;
        if (b == 8) {
            Kc.a((byte) 1, tag, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + placementString);
            Z9 z93 = this.f;
            if (z93 != null) {
                z93.b(tag, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + placementString);
            }
            AbstractC4683n1 abstractC4683n1F2 = f();
            if (abstractC4683n1F2 != null) {
                abstractC4683n1F2.b((short) 2002);
            }
            return false;
        }
        if (b == 1) {
            Kc.a((byte) 1, tag, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + placementString);
            Z9 z94 = this.f;
            if (z94 != null) {
                z94.b(tag, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + placementString);
            }
            AbstractC4683n1 abstractC4683n1F3 = f();
            if (abstractC4683n1F3 != null) {
                abstractC4683n1F3.b((short) 2001);
            }
            return false;
        }
        if (b != 5) {
            return true;
        }
        Kc.a((byte) 1, tag, "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + placementString);
        Z9 z95 = this.f;
        if (z95 != null) {
            z95.b(tag, "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + placementString);
        }
        b(f(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
        AbstractC4683n1 abstractC4683n1F4 = f();
        if (abstractC4683n1F4 != null) {
            abstractC4683n1F4.c((short) 2003);
        }
        return false;
    }

    public final boolean a(String tag, String placementString) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(placementString, "placementString");
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "canRender " + this);
        }
        byte b = this.f6123a;
        if (b == 1) {
            Kc.a((byte) 1, tag, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + placementString);
            Z9 z92 = this.f;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
                z92.b("Qm", "adload in progress");
            }
            AbstractC4683n1 abstractC4683n1F = f();
            if (abstractC4683n1F != null) {
                abstractC4683n1F.c((short) 2129);
            }
            return false;
        }
        if (b == 8) {
            Kc.a((byte) 1, tag, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + placementString);
            Z9 z93 = this.f;
            if (z93 != null) {
                Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
                z93.b("Qm", "ad loading into view is in progress");
            }
            AbstractC4683n1 abstractC4683n1F2 = f();
            if (abstractC4683n1F2 != null) {
                abstractC4683n1F2.c((short) 2164);
            }
            return false;
        }
        if (b == 5) {
            Kc.a((byte) 1, tag, "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + placementString);
            Z9 z94 = this.f;
            if (z94 != null) {
                Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
                z94.b("Qm", "ad active before renderAd");
            }
            AbstractC4683n1 abstractC4683n1F3 = f();
            if (abstractC4683n1F3 != null) {
                abstractC4683n1F3.c((short) 2130);
            }
            AbstractC4683n1 abstractC4683n1F4 = f();
            if (abstractC4683n1F4 != null) {
                abstractC4683n1F4.L();
            }
            b(f(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
            return false;
        }
        if (b == 7) {
            return true;
        }
        Z9 z95 = this.f;
        if (z95 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z95.b("Qm", "ad in illegal state");
        }
        AbstractC4683n1 abstractC4683n1F5 = f();
        if (abstractC4683n1F5 != null) {
            abstractC4683n1F5.c((short) 2165);
        }
        AbstractC4683n1 abstractC4683n1F6 = f();
        if (abstractC4683n1F6 != null) {
            abstractC4683n1F6.L();
        }
        b(f(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        throw new IllegalStateException("Please make an ad request first in order to start loading the ad.");
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public void a() {
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "onAdDismissed " + this);
        }
        this.d.post(new Runnable() { // from class: com.inmobi.media.Qm$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                Qm.a(this.f$0);
            }
        });
        Z9 z92 = this.f;
        if (z92 != null) {
            z92.a();
        }
    }

    public static final void a(Qm qm) {
        Z9 z9 = qm.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.a("Qm", "callback - onAdDismissed");
        }
        PublisherCallbacks publisherCallbacks = qm.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDismissed();
            return;
        }
        Z9 z92 = qm.f;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z92.b("Qm", "callback is null");
        }
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public final void a(final C4873tm c4873tm) {
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "onAdImpression " + this);
        }
        this.d.post(new Runnable() { // from class: com.inmobi.media.Qm$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                Qm.a(this.f$0, c4873tm);
            }
        });
    }

    public static final void a(Qm qm, C4873tm c4873tm) {
        if (qm.c == null) {
            Z9 z9 = qm.f;
            if (z9 != null) {
                Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
                z9.b("Qm", "callback is null");
            }
            if (c4873tm != null) {
                c4873tm.b();
                return;
            }
            return;
        }
        Z9 z92 = qm.f;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z92.a("Qm", "callback - onAdImpression");
        }
        PublisherCallbacks publisherCallbacks = qm.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdImpression(c4873tm);
        }
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public final void a(final EnumC4712o2 audioStatusInternal) {
        Intrinsics.checkNotNullParameter(audioStatusInternal, "audioStatusInternal");
        this.d.post(new Runnable() { // from class: com.inmobi.media.Qm$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                Qm.a(this.f$0, audioStatusInternal);
            }
        });
    }

    public static final void a(Qm qm, EnumC4712o2 enumC4712o2) {
        Z9 z9 = qm.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.a("Qm", "callback - onAudioStatusChanged - " + enumC4712o2.f6608a);
        }
        PublisherCallbacks publisherCallbacks = qm.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAudioStatusChanged(enumC4712o2);
        }
    }

    @Override // com.inmobi.media.AbstractC4541i1
    public final void a(final String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.d.post(new Runnable() { // from class: com.inmobi.media.Qm$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                Qm.a(this.f$0, log);
            }
        });
    }

    public static final void a(Qm qm, String str) {
        Z9 z9 = qm.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.a("Qm", "callback - onImraidLog");
        }
        PublisherCallbacks publisherCallbacks = qm.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onImraidLog(str);
        }
    }

    public void a(short s) {
        Z9 z9 = this.f;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("Qm", "TAG");
            z9.c("Qm", "submitAdLoadDroppedAtSDK " + this);
        }
        AbstractC4683n1 abstractC4683n1F = f();
        if (abstractC4683n1F != null) {
            abstractC4683n1F.b(s);
        }
    }
}

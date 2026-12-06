package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.inmobi.ads.listeners.VideoEventListener;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Hd extends PublisherCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4642li f5915a;
    public final C4385ce b;
    public final WeakReference c;

    public Hd(InMobiNative inMobiNative, C4642li publisherListenersModel, C4385ce nativeFlowManagerNotifier) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        Intrinsics.checkNotNullParameter(publisherListenersModel, "publisherListenersModel");
        Intrinsics.checkNotNullParameter(nativeFlowManagerNotifier, "nativeFlowManagerNotifier");
        this.f5915a = publisherListenersModel;
        this.b = nativeFlowManagerNotifier;
        this.c = new WeakReference(inMobiNative);
    }

    public static final Unit b(Hd hd, InMobiNative inMobiNative) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        NativeAdEventListener nativeAdEventListener = hd.f5915a.f6557a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdFullScreenDismissed(inMobiNative);
        }
        return Unit.INSTANCE;
    }

    public static final Unit c(Hd hd, InMobiNative inMobiNative) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        NativeAdEventListener nativeAdEventListener = hd.f5915a.f6557a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdFullScreenDisplayed(inMobiNative);
        }
        return Unit.INSTANCE;
    }

    public static final Unit d(Hd hd, InMobiNative inMobiNative) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        NativeAdEventListener nativeAdEventListener = hd.f5915a.f6557a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onUserWillLeaveApplication(inMobiNative);
        }
        return Unit.INSTANCE;
    }

    public static final Unit e(Hd hd, InMobiNative inMobiNative) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        VideoEventListener videoEventListener = hd.f5915a.b;
        if (videoEventListener != null) {
            videoEventListener.onVideoCompleted(inMobiNative);
        }
        return Unit.INSTANCE;
    }

    public static final Unit f(Hd hd, InMobiNative inMobiNative) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        VideoEventListener videoEventListener = hd.f5915a.b;
        if (videoEventListener != null) {
            videoEventListener.onVideoPaused(inMobiNative);
        }
        return Unit.INSTANCE;
    }

    public static final Unit g(Hd hd, InMobiNative inMobiNative) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        VideoEventListener videoEventListener = hd.f5915a.b;
        if (videoEventListener != null) {
            videoEventListener.onVideoResumed(inMobiNative);
        }
        return Unit.INSTANCE;
    }

    public static final Unit h(Hd hd, InMobiNative inMobiNative) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        VideoEventListener videoEventListener = hd.f5915a.b;
        if (videoEventListener != null) {
            videoEventListener.onVideoStarted(inMobiNative);
        }
        return Unit.INSTANCE;
    }

    public final void a(Function1 function1) {
        InMobiNative inMobiNative = (InMobiNative) this.c.get();
        if (inMobiNative == null) {
            Kc.a((byte) 1, "NativeCallbacks", "Lost reference to InMobiNative! callback cannot be given");
        } else {
            function1.invoke(inMobiNative);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final byte getType() {
        return (byte) 0;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAdClicked(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        a(new Function1() { // from class: com.inmobi.media.Hd$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Hd.a(this.f$0, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAdDismissed() {
        a(new Function1() { // from class: com.inmobi.media.Hd$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Hd.b(this.f$0, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAdDisplayed(AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        a(new Function1() { // from class: com.inmobi.media.Hd$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Hd.c(this.f$0, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAdFetchFailed(InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        onAdLoadFailed(status);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAdFetchSuccessful(final AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        a(new Function1() { // from class: com.inmobi.media.Hd$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Hd.a(this.f$0, info, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAdImpression(final C4873tm c4873tm) {
        a(new Function1() { // from class: com.inmobi.media.Hd$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Hd.a(this.f$0, c4873tm, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAdLoadFailed(final InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        a(new Function1() { // from class: com.inmobi.media.Hd$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Hd.a(this.f$0, status, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onAudioStateChanged(final boolean z) {
        a(new Function1() { // from class: com.inmobi.media.Hd$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Hd.a(z, this, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onUserLeftApplication() {
        a(new Function1() { // from class: com.inmobi.media.Hd$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Hd.d(this.f$0, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onVideoCompleted() {
        a(new Function1() { // from class: com.inmobi.media.Hd$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Hd.e(this.f$0, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onVideoPaused() {
        a(new Function1() { // from class: com.inmobi.media.Hd$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Hd.f(this.f$0, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onVideoResumed() {
        a(new Function1() { // from class: com.inmobi.media.Hd$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Hd.g(this.f$0, (InMobiNative) obj);
            }
        });
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public final void onVideoStarted() {
        a(new Function1() { // from class: com.inmobi.media.Hd$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Hd.h(this.f$0, (InMobiNative) obj);
            }
        });
    }

    public static final Unit a(Hd hd, AdMetaInfo adMetaInfo, InMobiNative inMobiNative) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        Ad ad = hd.b.f6372a.d.b;
        ad.getClass();
        Ok ok = ad.c;
        AbstractC4746p7 abstractC4746p7 = ok instanceof AbstractC4746p7 ? (AbstractC4746p7) ok : null;
        if (abstractC4746p7 != null) {
            Y9 y9L = abstractC4746p7.l();
            if (y9L != null) {
                ((Z9) y9L).a("AUM-FetchedState", "Inflate Called");
            }
            Yd yd = (Yd) abstractC4746p7;
            Y9 y9L2 = yd.l();
            if (y9L2 != null) {
                ((Z9) y9L2).a("AUM-NativeFetchedState", "transitionToLoadingState Called - starting ad inflation");
            }
            yd.j.a(new Ce(yd.f, yd.g, yd.h, yd.i, yd.j), yd);
        }
        NativeAdEventListener nativeAdEventListener = hd.f5915a.f6557a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdFetchSuccessful(inMobiNative, adMetaInfo);
        }
        return Unit.INSTANCE;
    }

    public final void a(final C4386cf pubData, final AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(pubData, "pubData");
        Intrinsics.checkNotNullParameter(info, "info");
        a(new Function1() { // from class: com.inmobi.media.Hd$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Hd.a(this.f$0, pubData, info, (InMobiNative) obj);
            }
        });
    }

    public static final Unit a(Hd hd, C4386cf pubData, AdMetaInfo adMetaInfo, InMobiNative inMobiNative) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        C4385ce c4385ce = hd.b;
        c4385ce.getClass();
        Intrinsics.checkNotNullParameter(pubData, "pubData");
        c4385ce.f6372a.e = pubData;
        NativeAdEventListener nativeAdEventListener = hd.f5915a.f6557a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdLoadSucceeded(inMobiNative, adMetaInfo);
        }
        return Unit.INSTANCE;
    }

    public static final Unit a(Hd hd, InMobiAdRequestStatus inMobiAdRequestStatus, InMobiNative inMobiNative) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        NativeAdEventListener nativeAdEventListener = hd.f5915a.f6557a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdLoadFailed(inMobiNative, inMobiAdRequestStatus);
        }
        return Unit.INSTANCE;
    }

    public static final Unit a(Hd hd, InMobiNative inMobiNative) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        NativeAdEventListener nativeAdEventListener = hd.f5915a.f6557a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdClicked(inMobiNative);
        }
        InMobiNative.LockScreenListener lockScreenListener = hd.f5915a.c;
        if (lockScreenListener != null) {
            lockScreenListener.onActionRequired(inMobiNative);
        }
        return Unit.INSTANCE;
    }

    public static final Unit a(boolean z, Hd hd, InMobiNative inMobiNative) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        String str = "[AdFlow] PublisherCallbacks: onAudioStateChanged: " + z;
        VideoEventListener videoEventListener = hd.f5915a.b;
        if (videoEventListener != null) {
            videoEventListener.onAudioStateChanged(inMobiNative, z);
        }
        return Unit.INSTANCE;
    }

    public static final Unit a(Hd hd, C4873tm c4873tm, InMobiNative inMobiNative) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        NativeAdEventListener nativeAdEventListener = hd.f5915a.f6557a;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdImpression(inMobiNative);
        }
        if (c4873tm != null) {
            c4873tm.c();
        }
        return Unit.INSTANCE;
    }
}

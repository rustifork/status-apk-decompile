package com.inmobi.media;

import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.ErrorType;
import com.iab.omid.library.inmobi.adsession.media.MediaEvents;
import com.iab.omid.library.inmobi.adsession.media.Position;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
public abstract class U2 extends AbstractC4484g1 {
    public static final /* synthetic */ int h = 0;
    public final String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U2(CoroutineScope coroutineScope, Y9 y9) {
        super(coroutineScope, y9);
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.g = "U2";
    }

    @Override // com.inmobi.media.AbstractC4484g1
    public final void a(boolean z) {
        if (this.e == null) {
            Intrinsics.checkNotNullExpressionValue(this.g, "tag");
            return;
        }
        Y9 y9 = this.b;
        if (y9 != null) {
            String tag = this.g;
            Intrinsics.checkNotNullExpressionValue(tag, "tag");
            ((Z9) y9).a(tag, "nonSkippableVideoAdLoaded - isAutoPlay: " + z);
        }
        try {
            AbstractC4772q5.a(this.f6441a, new R2(this, VastProperties.createVastPropertiesForNonSkippableMedia(z, Position.STANDALONE), null));
        } catch (Exception e) {
            Intrinsics.checkNotNullExpressionValue(this.g, "tag");
            String str = "Failed to register videoAdLoaded. Reason: " + e.getStackTrace();
        }
    }

    public final void b(AbstractC4451eo abstractC4451eo) {
        MediaEvents mediaEvents;
        Y9 y9 = this.b;
        if (y9 != null) {
            String tag = this.g;
            Intrinsics.checkNotNullExpressionValue(tag, "tag");
            ((Z9) y9).a(tag, "fireAdVideoEvent - received video event: " + abstractC4451eo);
        }
        if (abstractC4451eo instanceof C4395co) {
            AdSession adSession = this.c;
            if (adSession != null) {
                ErrorType errorType = ErrorType.VIDEO;
                ((C4395co) abstractC4451eo).getClass();
                adSession.error(errorType, "UnKnown Media Error");
                return;
            }
            return;
        }
        if (abstractC4451eo instanceof C4396cp) {
            MediaEvents mediaEvents2 = this.d;
            if (mediaEvents2 != null) {
                mediaEvents2.pause();
                return;
            }
            return;
        }
        if (abstractC4451eo instanceof C4932vp) {
            MediaEvents mediaEvents3 = this.d;
            if (mediaEvents3 != null) {
                mediaEvents3.resume();
                return;
            }
            return;
        }
        if (abstractC4451eo instanceof Ko) {
            MediaEvents mediaEvents4 = this.d;
            if (mediaEvents4 != null) {
                mediaEvents4.firstQuartile();
                return;
            }
            return;
        }
        if (abstractC4451eo instanceof C4959wp) {
            MediaEvents mediaEvents5 = this.d;
            if (mediaEvents5 != null) {
                mediaEvents5.midpoint();
                return;
            }
            return;
        }
        if (abstractC4451eo instanceof Fp) {
            MediaEvents mediaEvents6 = this.d;
            if (mediaEvents6 != null) {
                mediaEvents6.thirdQuartile();
                return;
            }
            return;
        }
        if (abstractC4451eo instanceof C4367bo) {
            MediaEvents mediaEvents7 = this.d;
            if (mediaEvents7 != null) {
                mediaEvents7.complete();
                return;
            }
            return;
        }
        if (abstractC4451eo instanceof C5013yp) {
            MediaEvents mediaEvents8 = this.d;
            if (mediaEvents8 != null) {
                mediaEvents8.start(((C5013yp) abstractC4451eo).f6850a, 0.0f);
                return;
            }
            return;
        }
        if (abstractC4451eo instanceof C4626l2) {
            MediaEvents mediaEvents9 = this.d;
            if (mediaEvents9 != null) {
                mediaEvents9.volumeChange(((C4626l2) abstractC4451eo).b);
                return;
            }
            return;
        }
        if (!(abstractC4451eo instanceof C4986xp) || (mediaEvents = this.d) == null) {
            return;
        }
        mediaEvents.skipped();
    }

    public final void a(float f, boolean z) {
        if (this.e == null) {
            Y9 y9 = this.b;
            if (y9 != null) {
                String tag = this.g;
                Intrinsics.checkNotNullExpressionValue(tag, "tag");
                ((Z9) y9).a(tag, "Failed to register videoAdLoaded. adEvent is null");
                return;
            }
            return;
        }
        Y9 y92 = this.b;
        if (y92 != null) {
            String tag2 = this.g;
            Intrinsics.checkNotNullExpressionValue(tag2, "tag");
            ((Z9) y92).a(tag2, "skippableVideoAdLoaded - skipOffset: " + f + ", isAutoPlay: " + z);
        }
        try {
            AbstractC4772q5.a(this.f6441a, new S2(this, VastProperties.createVastPropertiesForSkippableMedia(f, z, Position.STANDALONE), null));
        } catch (Exception e) {
            Intrinsics.checkNotNullExpressionValue(this.g, "tag");
            String str = "Failed to register videoAdLoaded. Reason: " + e.getStackTrace();
        }
    }

    @Override // com.inmobi.media.AbstractC4484g1, com.inmobi.media.Wn
    public final void a(AbstractC4451eo videoEvent) {
        Intrinsics.checkNotNullParameter(videoEvent, "videoEvent");
        if (videoEvent instanceof C4651lp) {
            return;
        }
        Y9 y9 = this.b;
        if (y9 != null) {
            String tag = this.g;
            Intrinsics.checkNotNullExpressionValue(tag, "tag");
            ((Z9) y9).a(tag, "trackAdVideoEvent - videoEvent: " + videoEvent);
        }
        if (this.d == null) {
            Intrinsics.checkNotNullExpressionValue(this.g, "tag");
        } else {
            AbstractC4772q5.a(this.f6441a, new T2(this, videoEvent, null));
        }
    }
}

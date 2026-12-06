package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.xg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4977xg extends Sp {
    public static final /* synthetic */ int g = 0;
    public final Tp d;
    public InterfaceC4512h1 e;
    public final Y9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4977xg(Ej adContainer, Tp mViewableAd, InterfaceC4512h1 interfaceC4512h1, Y9 y9) {
        super(adContainer);
        Intrinsics.checkNotNullParameter(adContainer, "adContainer");
        Intrinsics.checkNotNullParameter(mViewableAd, "mViewableAd");
        this.d = mViewableAd;
        this.e = interfaceC4512h1;
        this.f = y9;
    }

    @Override // com.inmobi.media.Tp
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        AdSession adSession;
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(obstructionCode, "obstructionCode");
        Y9 y9 = this.f;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("xg", "TAG");
            ((Z9) y9).a("xg", "addFriendlyView with obstruction code: " + obstructionCode);
        }
        InterfaceC4512h1 interfaceC4512h1 = this.e;
        if (interfaceC4512h1 != null) {
            C4640lg c4640lg = (C4640lg) interfaceC4512h1;
            Intrinsics.checkNotNullParameter(childView, "childView");
            Intrinsics.checkNotNullParameter(obstructionCode, "obstructionCode");
            if (C4640lg.a(c4640lg.e) && (adSession = c4640lg.f) != null) {
                adSession.addFriendlyObstruction(childView, obstructionCode, null);
            }
        }
        this.d.a(childView, obstructionCode);
    }

    @Override // com.inmobi.media.Tp
    public final View b() {
        return this.d.b();
    }

    @Override // com.inmobi.media.Tp
    public final View c() {
        Y9 y9 = this.f;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("xg", "TAG");
            ((Z9) y9).c("xg", "inflateView called");
        }
        return this.d.c();
    }

    @Override // com.inmobi.media.Tp
    public final boolean d() {
        InterfaceC4512h1 interfaceC4512h1 = this.e;
        return !(interfaceC4512h1 == null || ((C4640lg) interfaceC4512h1).f == null) || this.d.d();
    }

    @Override // com.inmobi.media.Tp
    public final void e() {
        try {
            Y9 y9 = this.f;
            if (y9 != null) {
                Intrinsics.checkNotNullExpressionValue("xg", "TAG");
                ((Z9) y9).a("xg", "stopTrackingForImpression");
            }
            InterfaceC4512h1 interfaceC4512h1 = this.e;
            if (interfaceC4512h1 != null) {
                C4640lg c4640lg = (C4640lg) interfaceC4512h1;
                AdSession adSession = c4640lg.f;
                if (adSession != null) {
                    adSession.finish();
                }
                c4640lg.f = null;
                c4640lg.e = (byte) 3;
                c4640lg.c = null;
            }
        } catch (Exception e) {
            Y9 y92 = this.f;
            if (y92 != null) {
                Intrinsics.checkNotNullExpressionValue("xg", "TAG");
                ((Z9) y92).b("xg", "Exception in stopTrackingForImpression with message : " + e.getMessage());
            }
        } finally {
            this.d.e();
        }
    }

    @Override // com.inmobi.media.Tp
    public final void a(View childView) {
        AdSession adSession;
        Intrinsics.checkNotNullParameter(childView, "childView");
        InterfaceC4512h1 interfaceC4512h1 = this.e;
        if (interfaceC4512h1 != null) {
            C4640lg c4640lg = (C4640lg) interfaceC4512h1;
            Intrinsics.checkNotNullParameter(childView, "childView");
            if (C4640lg.a(c4640lg.e) && (adSession = c4640lg.f) != null) {
                adSession.removeFriendlyObstruction(childView);
            }
        }
        this.d.a(childView);
    }

    @Override // com.inmobi.media.Tp
    public final void a(Map map) {
        Y9 y9 = this.f;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("xg", "TAG");
            ((Z9) y9).a("xg", "startTrackingForImpression");
        }
        try {
            if (this.c.getViewability().getOmidConfig().isOmidEnabled()) {
                Fg.f5871a.getClass();
                if (Omid.isActive()) {
                    View viewB = this.d.b();
                    WebView webView = viewB instanceof WebView ? (WebView) viewB : null;
                    if (webView != null) {
                        Y9 y92 = this.f;
                        if (y92 != null) {
                            Intrinsics.checkNotNullExpressionValue("xg", "TAG");
                            ((Z9) y92).a("xg", "creating OMSDK session");
                        }
                        InterfaceC4512h1 interfaceC4512h1 = this.e;
                        if (interfaceC4512h1 != null) {
                            ((C4640lg) interfaceC4512h1).a(webView, map);
                        }
                    }
                }
            }
        } catch (Exception e) {
            Y9 y93 = this.f;
            if (y93 != null) {
                Intrinsics.checkNotNullExpressionValue("xg", "TAG");
                ((Z9) y93).b("xg", "Exception in startTrackingForImpression with message : " + e.getMessage());
            }
        } finally {
            this.d.a(map);
        }
    }

    @Override // com.inmobi.media.Tp
    public final void a(Context context, byte b) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.d.a(context, b);
    }

    @Override // com.inmobi.media.Tp
    public final void a() {
        Y9 y9 = this.f;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("xg", "TAG");
            ((Z9) y9).c("xg", "destroy");
        }
        WeakReference weakReference = this.b;
        if (weakReference != null) {
            weakReference.clear();
        }
        try {
            this.e = null;
        } catch (Exception e) {
            Y9 y92 = this.f;
            if (y92 != null) {
                Intrinsics.checkNotNullExpressionValue("xg", "TAG");
                ((Z9) y92).a("xg", "Exception in destroy with message", e);
            }
        } finally {
            this.d.a();
        }
    }
}

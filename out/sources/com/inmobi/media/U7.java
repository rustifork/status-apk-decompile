package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.webkit.Profile;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes13.dex */
public final class U7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RelativeLayout f6200a;
    public Hg b;
    public float c;
    public boolean d;
    public final WeakReference e;
    public final Ej f;
    public final RelativeLayout g;
    public boolean h;

    public U7(WeakReference activityRef, Ej adContainer, RelativeLayout adBackgroundView) {
        Intrinsics.checkNotNullParameter(activityRef, "activityRef");
        Intrinsics.checkNotNullParameter(adContainer, "adContainer");
        Intrinsics.checkNotNullParameter(adBackgroundView, "adBackgroundView");
        Intrinsics.checkNotNullParameter(adBackgroundView, "adBackgroundView");
        this.f6200a = adBackgroundView;
        this.b = Ig.a(AbstractC4601k6.g());
        this.c = 1.0f;
        this.e = activityRef;
        this.f = adContainer;
        this.g = adBackgroundView;
    }

    public final void a(final Hg orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.b = orientation;
        Ej ej = this.f;
        Intrinsics.checkNotNull(ej, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
        ej.getWebViewFactory().a(new Function1() { // from class: com.inmobi.media.U7$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return U7.a(orientation, (Ej) obj);
            }
        });
    }

    public final void b() {
        Activity activity = (Activity) this.e.get();
        if (!(activity instanceof InMobiAdActivity) ? false : ((InMobiAdActivity) activity).e) {
            try {
                C fullScreenEventsListener = this.f.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    C4980xj c4980xj = (C4980xj) fullScreenEventsListener;
                    Y9 y9 = c4980xj.f6819a.i;
                    if (y9 != null) {
                        String str = Ej.j1;
                        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                        ((Z9) y9).a(str, "onAdScreenDismissed");
                    }
                    if (Intrinsics.areEqual(Profile.DEFAULT_PROFILE_NAME, c4980xj.f6819a.getViewState())) {
                        c4980xj.f6819a.setAndUpdateViewState("Hidden");
                    }
                    c4980xj.f6819a.Y();
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception e) {
                String str2 = "Encountered unexpected error in onAdScreenDismissed handler: " + e.getMessage();
                Kc.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
                Unit unit2 = Unit.INSTANCE;
            }
        } else {
            Ej ej = this.f;
            Intrinsics.checkNotNull(ej, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
            ej.setFullScreenActivityContext(null);
            try {
                ej.o();
            } catch (Exception e2) {
                String str3 = "Encountered unexpected error in processing close request: " + e2.getMessage();
                Kc.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
            }
            SparseArray sparseArray = InMobiAdActivity.t;
            Ej container = this.f;
            Intrinsics.checkNotNullParameter(container, "container");
            InMobiAdActivity.t.remove(container.hashCode());
        }
        this.f.b();
    }

    public final void c() {
        C4573j6 c4573j6;
        RelativeLayout.LayoutParams layoutParams;
        if (this.c == 1.0f) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.addRule(10);
            this.f6200a.setLayoutParams(layoutParams2);
            return;
        }
        if (this.d) {
            C4660m6 c4660m6 = AbstractC4601k6.f6525a;
            Context context = this.f6200a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c4573j6 = AbstractC4601k6.b(context);
        } else {
            C4660m6 c4660m62 = AbstractC4601k6.f6525a;
            Context context2 = this.f6200a.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Intrinsics.checkNotNullParameter(context2, "context");
            Display displayA = AbstractC4601k6.a(context2);
            if (displayA == null) {
                c4573j6 = AbstractC4601k6.b;
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                displayA.getMetrics(displayMetrics);
                c4573j6 = new C4573j6(displayMetrics.widthPixels, displayMetrics.heightPixels);
            }
        }
        String str = "setAdLayoutWidthAndHeight {width:" + c4573j6.f6503a + ", height:" + c4573j6.b + "} Orientation:" + this.b;
        if (Ig.b(this.b)) {
            layoutParams = new RelativeLayout.LayoutParams(MathKt.roundToInt(c4573j6.f6503a * this.c), -1);
            layoutParams.addRule(9);
        } else {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, MathKt.roundToInt(c4573j6.b * this.c));
            layoutParams3.addRule(10);
            layoutParams = layoutParams3;
        }
        this.f6200a.setLayoutParams(layoutParams);
    }

    public final void d() {
        this.g.setBackgroundColor(0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(10);
        Tp viewableAd = this.f.getViewableAd();
        View viewC = viewableAd != null ? viewableAd.c() : null;
        if (viewC != null) {
            ViewParent parent = viewC.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(viewC);
            }
            RelativeLayout relativeLayout = new RelativeLayout(this.g.getContext());
            relativeLayout.addView(viewC, new RelativeLayout.LayoutParams(-1, -1));
            this.g.addView(relativeLayout, layoutParams);
            this.f.a(relativeLayout);
        }
    }

    public final void e() {
        if (1 == this.f.getPlacementType()) {
            try {
                HashMap map = new HashMap();
                Tp viewableAd = this.f.getViewableAd();
                if (viewableAd != null) {
                    viewableAd.a(map);
                }
            } catch (Exception e) {
                String str = "SDK encountered unexpected error in enabling impression tracking on this ad: " + e.getMessage();
                C fullScreenEventsListener = this.f.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    ((C4980xj) fullScreenEventsListener).a();
                }
            }
        }
    }

    public final void a() {
        Ej ej = this.f;
        if (!(ej instanceof Ej)) {
            ej = null;
        }
        if (ej == null) {
            return;
        }
        ej.getWebViewFactory().a(new Function1() { // from class: com.inmobi.media.U7$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return U7.a((Ej) obj);
            }
        });
        if (ej.M) {
            return;
        }
        try {
            ej.o();
        } catch (Exception e) {
            String str = "Encountered unexpected error in processing close request: " + e.getMessage();
            Kc.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
        }
    }

    public static final Unit a(Ej it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.s();
        return Unit.INSTANCE;
    }

    public static final Unit a(Hg hg, Ej it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.b(hg);
        return Unit.INSTANCE;
    }
}

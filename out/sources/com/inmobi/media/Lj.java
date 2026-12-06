package com.inmobi.media;

import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes13.dex */
public final class Lj extends Gj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Mj f6011a;
    public final /* synthetic */ yq b;
    public final /* synthetic */ C4475fk c;

    public Lj(Mj mj, yq yqVar, C4475fk c4475fk) {
        this.f6011a = mj;
        this.b = yqVar;
        this.c = c4475fk;
    }

    public static final void a(yq yqVar, C4475fk c4475fk, Mj mj, Ej ej) {
        String id = c4475fk.f6436a;
        yqVar.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Ej ej2 = (Ej) yqVar.b.get(id);
        if (ej2 == null) {
            Y9 logger = mj.getLogger();
            if (logger != null) {
                ((Z9) logger).b(mj.n1, "Source RenderView not found for id: " + c4475fk.f6436a);
                return;
            }
            return;
        }
        Integer numA = ej.getWvStateMachine().a(3);
        if (numA != null) {
            int iIntValue = numA.intValue();
            Y9 logger2 = mj.getLogger();
            if (logger2 != null) {
                ((Z9) logger2).b(mj.n1, "Failed to transition to FIRE_AD_FAILED state: " + iIntValue);
            }
            ej2.b("loadWebView", Vj.a(ej.getRoute().b, iIntValue));
        }
    }

    public static final void b(yq yqVar, C4475fk c4475fk, Mj mj, Ej ej) throws JSONException {
        String id = c4475fk.f6436a;
        yqVar.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Ej ej2 = (Ej) yqVar.b.get(id);
        if (ej2 == null) {
            Y9 logger = mj.getLogger();
            if (logger != null) {
                ((Z9) logger).b(mj.n1, "Source RenderView not found for id: " + c4475fk.f6436a);
                return;
            }
            return;
        }
        Integer numA = ej.getWvStateMachine().a(2);
        if (numA == null) {
            mj.b(ej2, c4475fk.b);
            return;
        }
        int iIntValue = numA.intValue();
        Y9 logger2 = mj.getLogger();
        if (logger2 != null) {
            ((Z9) logger2).b(mj.n1, "Failed to transition to FIRE_AD_READY state: " + iIntValue);
        }
        ej2.b("loadWebView", Vj.a(ej.getRoute().b, iIntValue));
    }

    @Override // com.inmobi.media.Gj
    public final void c() {
    }

    @Override // com.inmobi.media.Gj
    public final void e(Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Ej adRenderView = this.f6011a.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().e(adRenderView);
        }
    }

    @Override // com.inmobi.media.Gj
    public final void f(Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
    }

    @Override // com.inmobi.media.Gj
    public final void g(Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
    }

    @Override // com.inmobi.media.Gj
    public final void h(final Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Lazy lazy = P6.f6090a;
        Wc wc = (Wc) P6.e.getValue();
        final yq yqVar = this.b;
        final C4475fk c4475fk = this.c;
        final Mj mj = this.f6011a;
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Lj$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Lj.b(yqVar, c4475fk, mj, renderView);
            }
        };
        wc.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        wc.f6248a.post(runnable);
    }

    @Override // com.inmobi.media.Gj
    public final void i(Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
    }

    @Override // com.inmobi.media.Gj
    public final void j(Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Ej adRenderView = this.f6011a.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().j(adRenderView);
        }
    }

    @Override // com.inmobi.media.Gj
    public final void a(Ej renderView, final boolean z) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Wc wc = (Wc) P6.e.getValue();
        final Mj mj = this.f6011a;
        final C4475fk c4475fk = this.c;
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Lj$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                Lj.a(mj, c4475fk, z);
            }
        };
        wc.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        wc.f6248a.post(runnable);
    }

    @Override // com.inmobi.media.Gj
    public final void b(Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Ej adRenderView = this.f6011a.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().b(adRenderView);
        }
    }

    @Override // com.inmobi.media.Gj
    public final void a(C4873tm telemetryOnAdImpression) {
        Gj listener;
        Intrinsics.checkNotNullParameter(telemetryOnAdImpression, "telemetryOnAdImpression");
        Ej adRenderView = this.f6011a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(telemetryOnAdImpression);
    }

    @Override // com.inmobi.media.Gj
    public final void a(final Ej renderView, String errorCode) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Lazy lazy = P6.f6090a;
        Wc wc = (Wc) P6.e.getValue();
        final yq yqVar = this.b;
        final C4475fk c4475fk = this.c;
        final Mj mj = this.f6011a;
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Lj$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Lj.a(yqVar, c4475fk, mj, renderView);
            }
        };
        wc.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        wc.f6248a.post(runnable);
    }

    @Override // com.inmobi.media.Gj
    public final void a(HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Ej adRenderView = this.f6011a.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.a(params);
        }
    }

    @Override // com.inmobi.media.Gj
    public final void a(String eventType, HashMap kv) {
        Gj listener;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(kv, "kv");
        Ej adRenderView = this.f6011a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(eventType, kv);
    }

    @Override // com.inmobi.media.Gj, com.inmobi.media.InterfaceC4677mn
    public final void a() {
        Gj listener;
        Ej adRenderView = this.f6011a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a();
    }

    @Override // com.inmobi.media.Gj
    public final void a(Ej renderView, String trackerName, Map macros) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Intrinsics.checkNotNullParameter(trackerName, "trackerName");
        Intrinsics.checkNotNullParameter(macros, "macros");
        Ej adRenderView = this.f6011a.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().a(adRenderView, trackerName, macros);
        }
    }

    @Override // com.inmobi.media.Gj
    public final void a(EnumC4712o2 audioStatusInternal) {
        Gj listener;
        Intrinsics.checkNotNullParameter(audioStatusInternal, "audioStatusInternal");
        Ej adRenderView = this.f6011a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(audioStatusInternal);
    }

    @Override // com.inmobi.media.Gj
    public final void a(boolean z) {
        Gj listener;
        Ej adRenderView = this.f6011a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(z);
    }

    @Override // com.inmobi.media.Gj
    public final void a(String data) {
        Gj listener;
        Intrinsics.checkNotNullParameter(data, "data");
        Ej adRenderView = this.f6011a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(data);
    }

    public static final void a(Mj mj, C4475fk c4475fk, boolean z) {
        if (mj.getWvStateMachine().a(4) != null) {
            mj.b("loadWebView", Vj.a(c4475fk.b, 307));
        }
        Ej adRenderView = mj.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().a(adRenderView, z);
        }
    }
}

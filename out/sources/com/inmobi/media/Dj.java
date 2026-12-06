package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Dj extends Iq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ej f5827a;

    public Dj(Ej ej) {
        this.f5827a = ej;
    }

    @Override // com.inmobi.media.Iq
    public final boolean a() {
        return !Intrinsics.areEqual("Hidden", this.f5827a.getViewState());
    }

    @Override // com.inmobi.media.Iq
    public final void a(Hg orientation, Kq finalInsets) {
        Ej renderView;
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(finalInsets, "finalInsets");
        this.f5827a.a(orientation, finalInsets);
        Ej ej = this.f5827a;
        ej.getClass();
        finalInsets.getClass();
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Jq jq = (Jq) finalInsets.f5995a.get(orientation);
        if (jq == null) {
            return;
        }
        if (jq.b == 0 && jq.c == 0) {
            return;
        }
        ej.setCloseAssetArea(jq);
        Lazy lazy = Vj.f6232a;
        Intrinsics.checkNotNullParameter(ej, "<this>");
        if (Intrinsics.areEqual(ej.getRoute().b, "default")) {
            renderView = ej;
        } else {
            yq webViewFactory = ej.getWebViewFactory();
            webViewFactory.getClass();
            Intrinsics.checkNotNullParameter("default", "id");
            renderView = (Ej) webViewFactory.b.get("default");
        }
        if (renderView != null) {
            Intrinsics.checkNotNullParameter(renderView, "renderView");
            Jq insets = ej.g1;
            Intrinsics.checkNotNullParameter(insets, "insets");
            View viewFindViewById = renderView.getRootView().findViewById(65532);
            K5 k5 = viewFindViewById instanceof K5 ? (K5) viewFindViewById : null;
            if (k5 == null) {
                return;
            }
            View viewFindViewById2 = renderView.getRootView().findViewById(65531);
            K5 k52 = viewFindViewById2 instanceof K5 ? (K5) viewFindViewById2 : null;
            if (k52 == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = k5.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = k52.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 == null) {
                return;
            }
            layoutParams2.setMargins(0, insets.b, insets.c, 0);
            layoutParams4.setMargins(0, insets.b, insets.c, 0);
        }
    }
}

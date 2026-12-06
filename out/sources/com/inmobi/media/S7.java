package com.inmobi.media;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class S7 implements InterfaceC4424dq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T7 f6158a;

    public S7(T7 t7) {
        this.f6158a = t7;
    }

    @Override // com.inmobi.media.InterfaceC4424dq
    public final void a(ArrayList visibleViews, ArrayList invisibleViews) {
        Intrinsics.checkNotNullParameter(visibleViews, "visibleViews");
        Intrinsics.checkNotNullParameter(invisibleViews, "invisibleViews");
        Iterator it = visibleViews.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            Zp zp = (Zp) this.f6158a.i.get(view);
            if (zp != null) {
                C4673mj c4673mj = (C4673mj) zp;
                Intrinsics.checkNotNullParameter(view, "view");
                if (view instanceof Ej) {
                    if (c4673mj.f6580a.hasWindowFocus()) {
                        c4673mj.f6580a.d(true);
                    } else {
                        c4673mj.f6580a.d(false);
                    }
                }
            }
        }
        Iterator it2 = invisibleViews.iterator();
        while (it2.hasNext()) {
            View view2 = (View) it2.next();
            Zp zp2 = (Zp) this.f6158a.i.get(view2);
            if (zp2 != null) {
                C4673mj c4673mj2 = (C4673mj) zp2;
                Intrinsics.checkNotNullParameter(view2, "view");
                if (view2 instanceof Ej) {
                    if (c4673mj2.f6580a.hasWindowFocus()) {
                        c4673mj2.f6580a.d(false);
                    } else {
                        c4673mj2.f6580a.d(false);
                    }
                }
            }
        }
    }
}

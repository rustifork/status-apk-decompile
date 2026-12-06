package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.o9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4720o9 implements InterfaceC4424dq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4804r9 f6614a;

    public C4720o9(C4804r9 c4804r9) {
        this.f6614a = c4804r9;
    }

    @Override // com.inmobi.media.InterfaceC4424dq
    public final void a(ArrayList visibleViews, ArrayList invisibleViews) {
        Intrinsics.checkNotNullParameter(visibleViews, "visibleViews");
        Intrinsics.checkNotNullParameter(invisibleViews, "invisibleViews");
        Iterator it = visibleViews.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            C4748p9 c4748p9 = (C4748p9) this.f6614a.f6680a.get(view);
            if (c4748p9 == null) {
                this.f6614a.a(view);
            } else {
                C4748p9 c4748p92 = (C4748p9) this.f6614a.b.get(view);
                if (!Intrinsics.areEqual(c4748p9.f6633a, c4748p92 != null ? c4748p92.f6633a : null)) {
                    c4748p9.d = SystemClock.uptimeMillis();
                    this.f6614a.b.put(view, c4748p9);
                }
            }
        }
        Iterator it2 = invisibleViews.iterator();
        while (it2.hasNext()) {
            this.f6614a.b.remove((View) it2.next());
        }
        C4804r9 c4804r9 = this.f6614a;
        if (c4804r9.e.hasMessages(0)) {
            return;
        }
        c4804r9.e.postDelayed(c4804r9.f, c4804r9.g);
    }
}

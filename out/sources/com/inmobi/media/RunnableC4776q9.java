package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.q9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC4776q9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6654a;
    public final ArrayList b;
    public final WeakReference c;

    public RunnableC4776q9(C4804r9 impressionTracker) {
        Intrinsics.checkNotNullParameter(impressionTracker, "impressionTracker");
        this.f6654a = "q9";
        this.b = new ArrayList();
        this.c = new WeakReference(impressionTracker);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String TAG = this.f6654a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        C4804r9 c4804r9 = (C4804r9) this.c.get();
        if (c4804r9 != null) {
            for (Map.Entry entry : c4804r9.b.entrySet()) {
                View view = (View) entry.getKey();
                C4748p9 c4748p9 = (C4748p9) entry.getValue();
                String TAG2 = this.f6654a;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                String str = "inside for " + c4748p9;
                if (SystemClock.uptimeMillis() - c4748p9.d >= c4748p9.c) {
                    String TAG3 = this.f6654a;
                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                    String str2 = "hasRequiredTimeElapsed " + c4748p9;
                    R7 r7 = c4804r9.h;
                    r7.getClass();
                    if (view instanceof Ej) {
                        Y9 y9 = r7.f6134a.f;
                        if (y9 != null) {
                            ((Z9) y9).a("HtmlAdTracker", "fireImpression");
                        }
                        ((Ej) view).v();
                    }
                    this.b.add(view);
                }
            }
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                c4804r9.a((View) it.next());
            }
            this.b.clear();
            if (c4804r9.b.isEmpty() || c4804r9.e.hasMessages(0)) {
                return;
            }
            c4804r9.e.postDelayed(c4804r9.f, c4804r9.g);
        }
    }
}

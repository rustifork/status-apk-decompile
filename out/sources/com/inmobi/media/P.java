package com.inmobi.media;

import android.graphics.RectF;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class P implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V f6084a;

    public P(V v) {
        this.f6084a = v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float fHeight;
        C4462f7 c4462f7;
        N nA = V.a(this.f6084a);
        V v = this.f6084a;
        v.getClass();
        ArrayList arrayList = null;
        if (nA == null) {
            c4462f7 = new C4462f7(0.0f, null, null);
        } else {
            RectF rectF = nA.f6042a;
            if (rectF.isEmpty()) {
                c4462f7 = new C4462f7(0.0f, null, null);
            } else {
                float measuredHeight = v.f6216a.getMeasuredHeight() * v.f6216a.getMeasuredWidth();
                if (measuredHeight <= 0.0f) {
                    c4462f7 = new C4462f7(0.0f, null, null);
                } else {
                    ArrayList<RectF> arrayList2 = new ArrayList();
                    v.f6216a.getLocationInWindow(new int[2]);
                    Pair pair = new Pair(Float.valueOf(r7[0]), Float.valueOf(r7[1]));
                    float fFloatValue = ((Number) pair.component1()).floatValue();
                    float fFloatValue2 = ((Number) pair.component2()).floatValue();
                    for (RectF rectF2 : nA.b) {
                        arrayList2.add(new RectF(rectF2.left - fFloatValue, rectF2.top - fFloatValue2, rectF2.right - fFloatValue, rectF2.bottom - fFloatValue2));
                    }
                    ArrayList<RectF> arrayList3 = nA.b;
                    if (arrayList3.isEmpty()) {
                        fHeight = 0.0f;
                    } else {
                        fHeight = 0.0f;
                        for (RectF rectF3 : arrayList3) {
                            fHeight += rectF3.height() * rectF3.width();
                        }
                    }
                    float fMin = Math.min(fHeight, measuredHeight);
                    RectF rectF4 = new RectF(rectF);
                    float fWidth = rectF4.width();
                    float fHeight2 = rectF4.height();
                    float fA = AbstractC4487g4.a(Math.min((Math.max(0.0f, ((fWidth <= 0.0f || fHeight2 <= 0.0f) ? 0.0f : Math.max(0.0f, fWidth * fHeight2)) - fMin) / measuredHeight) * 100.0f, 100.0f));
                    C4490g7 c4490g7 = new C4490g7(Math.max(0.0f, AbstractC4487g4.a(rectF.left / AbstractC4601k6.b())), Math.max(0.0f, AbstractC4487g4.a(rectF.top / AbstractC4601k6.b())), Math.max(0, AbstractC4487g4.b(rectF.width() / AbstractC4601k6.b())), Math.max(0, AbstractC4487g4.b(rectF.height() / AbstractC4601k6.b())));
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                        for (RectF rectF5 : arrayList2) {
                            arrayList4.add(new C4490g7(Math.max(0.0f, AbstractC4487g4.a(rectF5.left / AbstractC4601k6.b())), Math.max(0.0f, AbstractC4487g4.a(rectF5.top / AbstractC4601k6.b())), Math.max(0, AbstractC4487g4.b(rectF5.width() / AbstractC4601k6.b())), Math.max(0, AbstractC4487g4.b(AbstractC4487g4.b(rectF5.height()) / AbstractC4601k6.b()))));
                        }
                        arrayList = new ArrayList(CollectionsKt.sortedWith(arrayList4, new Q()));
                    }
                    c4462f7 = new C4462f7(fA, c4490g7, arrayList);
                }
            }
        }
        V v2 = this.f6084a;
        if (Intrinsics.areEqual(c4462f7, v2.h)) {
            return;
        }
        ((C4814rj) v2.d).a(c4462f7);
        v2.h = c4462f7;
    }
}

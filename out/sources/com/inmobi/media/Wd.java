package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Wd {
    public static final List a(C4672mi c4672mi) {
        Intrinsics.checkNotNullParameter(c4672mi, "<this>");
        return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(c4672mi.b, (short) 0), TuplesKt.to(c4672mi.f6579a.getTitleView(), (short) 3), TuplesKt.to(c4672mi.f6579a.getDescriptionView(), (short) 4), TuplesKt.to(c4672mi.f6579a.getIconView(), (short) 5), TuplesKt.to(c4672mi.f6579a.getCtaView(), (short) 6), TuplesKt.to(c4672mi.c, (short) 7), TuplesKt.to(c4672mi.f6579a.getRatingView(), (short) 8), TuplesKt.to(c4672mi.f6579a.getAdvertiserView(), (short) 9)});
    }

    public static final void a(C4672mi c4672mi, Y9 y9) {
        Intrinsics.checkNotNullParameter(c4672mi, "<this>");
        Intrinsics.checkNotNullParameter("NativeRenderedState", "tag");
        if (y9 == null) {
            return;
        }
        List<Pair> listA = a(c4672mi);
        ViewGroup parentView = c4672mi.f6579a.getParentView();
        JSONArray jSONArray = new JSONArray();
        for (Pair pair : listA) {
            View view = (View) pair.component1();
            short sShortValue = ((Number) pair.component2()).shortValue();
            if (view != null) {
                jSONArray.put(((int) sShortValue) + " - " + (view.getVisibility() == 0) + ServerSentEventKt.SPACE + Jp.a(view, parentView));
            }
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ((Z9) y9).a("NativeRenderedState", string);
    }
}

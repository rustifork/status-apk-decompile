package com.moloco.sdk.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5155i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5156j;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5157k;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5158l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5162p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class l {
    public static final C5155i a(com.moloco.sdk.internal.ortb.model.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        com.moloco.sdk.internal.ortb.model.p appName = nVar.getAppName();
        String strE = appName != null ? appName.e() : null;
        String ctaUrl = nVar.getCtaUrl();
        String ctaTrackingUrl = nVar.getCtaTrackingUrl();
        String impressionTrackingUrl = nVar.getImpressionTrackingUrl();
        String skipToDecTrackingUrl = nVar.getSkipToDecTrackingUrl();
        com.moloco.sdk.internal.ortb.model.p appName2 = nVar.getAppName();
        Integer numC = appName2 != null ? appName2.c() : null;
        com.moloco.sdk.internal.ortb.model.r decCta = nVar.getDecCta();
        C5158l c5158lA = decCta != null ? a(decCta) : null;
        com.moloco.sdk.internal.ortb.model.o decAppIcon = nVar.getDecAppIcon();
        C5156j c5156jA = decAppIcon != null ? a(decAppIcon) : null;
        com.moloco.sdk.internal.ortb.model.s decRating = nVar.getDecRating();
        return new C5155i(strE, ctaUrl, ctaTrackingUrl, impressionTrackingUrl, skipToDecTrackingUrl, numC, c5158lA, c5156jA, decRating != null ? a(decRating) : null);
    }

    public static final C5158l a(com.moloco.sdk.internal.ortb.model.r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Integer numT = rVar.t();
        String strN = rVar.n();
        Integer numL = rVar.l();
        Integer numP = rVar.p();
        com.moloco.sdk.internal.ortb.model.q qVarJ = rVar.j();
        return new C5158l(numT, strN, numL, numP, qVarJ != null ? a(qVarJ) : null, rVar.r(), rVar.h());
    }

    public static final C5156j a(com.moloco.sdk.internal.ortb.model.o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        Integer numH = oVar.h();
        String strD = oVar.d();
        com.moloco.sdk.internal.ortb.model.q qVarF = oVar.f();
        return new C5156j(numH, strD, qVarF != null ? a(qVarF) : null);
    }

    public static final C5162p a(com.moloco.sdk.internal.ortb.model.s sVar) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Float fL = sVar.l();
        String strJ = sVar.j();
        if (strJ == null) {
            strJ = "#FFFFFF00";
        }
        String str = strJ;
        String strF = sVar.f();
        if (strF == null) {
            strF = "#FF888888";
        }
        String str2 = strF;
        Integer numN = sVar.n();
        int iIntValue = numN != null ? numN.intValue() : 12;
        Integer numH = sVar.h();
        return new C5162p(fL, str, str2, iIntValue, numH != null ? numH.intValue() : 9);
    }

    public static final C5157k a(com.moloco.sdk.internal.ortb.model.q qVar) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(qVar, "<this>");
        List<com.moloco.sdk.internal.ortb.model.v> listF = qVar.f();
        if (listF != null) {
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listF, 10));
            Iterator<T> it = listF.iterator();
            while (it.hasNext()) {
                listEmptyList.add(((com.moloco.sdk.internal.ortb.model.v) it.next()).b());
            }
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new C5157k(qVar.d(), listEmptyList);
    }
}

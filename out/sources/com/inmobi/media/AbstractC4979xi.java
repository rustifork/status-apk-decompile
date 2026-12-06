package com.inmobi.media;

import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.xi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4979xi {
    public static final void a(final AbstractC4952wi abstractC4952wi) {
        Intrinsics.checkNotNullParameter(abstractC4952wi, "<this>");
        String str = abstractC4952wi instanceof C4813ri ? "BillingClientNotAvailable" : abstractC4952wi instanceof C4925vi ? "BillingClientNotCompatible" : null;
        if (str != null) {
            Eg.a(str, new Function0() { // from class: com.inmobi.media.xi$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AbstractC4979xi.b(abstractC4952wi);
                }
            });
        } else {
            c(abstractC4952wi);
        }
    }

    public static final Unit b(AbstractC4952wi abstractC4952wi) {
        c(abstractC4952wi);
        return Unit.INSTANCE;
    }

    public static final void c(AbstractC4952wi abstractC4952wi) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (abstractC4952wi instanceof C4841si) {
            linkedHashMap.put("trigger", ((C4841si) abstractC4952wi).f6712a);
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("BillingClientConnectionError", linkedHashMap, EnumC4704nm.f6602a);
            return;
        }
        if (abstractC4952wi instanceof C4869ti) {
            linkedHashMap.put("errorCode", Short.valueOf(((C4869ti) abstractC4952wi).f6733a));
            C4589jm c4589jm2 = C4589jm.f6516a;
            C4589jm.b("IAPFetchFailed", linkedHashMap, EnumC4704nm.f6602a);
            return;
        }
        if (abstractC4952wi instanceof C4925vi) {
            String str = ((C4925vi) abstractC4952wi).f6777a;
            if (str != null) {
                linkedHashMap.put("trigger", str);
            }
            C4589jm c4589jm3 = C4589jm.f6516a;
            C4589jm.b("BillingClientNotCompatible", linkedHashMap, EnumC4704nm.f6602a);
            return;
        }
        if (abstractC4952wi instanceof C4813ri) {
            linkedHashMap.put("errorCode", (short) 2230);
            C4589jm c4589jm4 = C4589jm.f6516a;
            C4589jm.b("BillingClientNotAvailable", linkedHashMap, EnumC4704nm.f6602a);
        } else {
            if (!(abstractC4952wi instanceof C4898ui)) {
                throw new NoWhenBranchMatchedException();
            }
            C4589jm c4589jm5 = C4589jm.f6516a;
            C4589jm.b("IAPFetchSuccess", linkedHashMap, EnumC4704nm.f6602a);
        }
    }
}

package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.unification.sdk.model.initialization.TimeoutConfigurations;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4962x1 {
    /* JADX WARN: Removed duplicated region for block: B:59:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4908v1 a(String placementType, Map map) {
        C4935w1 c4935w1;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        Map map2 = map != null ? MapsKt.toMap(map) : null;
        if (map2 == null || map2.isEmpty() || !AbstractC4487g4.a((String) map2.get("ab-type")) || !AbstractC4487g4.a((String) map2.get("ab-ad-slot"))) {
            return new C4908v1(map2, null);
        }
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        TimeoutConfigurations.MediationConfig mediationConfigA0 = ((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getTimeouts().a0();
        if (!(Intrinsics.areEqual(placementType, "AB") ? mediationConfigA0.getAb().getBanner().isAdaptiveBannerEnabled((String) map2.get("tp")) : mediationConfigA0.getNonAb().getBanner().isAdaptiveBannerEnabled((String) map2.get("tp")))) {
            Map mutableMap = MapsKt.toMutableMap(map2);
            mutableMap.remove("ab-type");
            mutableMap.remove("ab-ad-slot");
            return new C4908v1(mutableMap, null);
        }
        String str = (String) map2.get("ab-type");
        if (!(Intrinsics.areEqual(str, "inline") || Intrinsics.areEqual(str, "anchored"))) {
            return new C4908v1(map2, null);
        }
        String str2 = (String) map2.get("ab-ad-slot");
        if (str2 == null || (listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{VastAttributes.HORIZONTAL_POSITION}, false, 2, 2, (Object) null)) == null) {
            c4935w1 = null;
        } else {
            if (listSplit$default.size() != 2) {
                listSplit$default = null;
            }
            if (listSplit$default != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
                    if (intOrNull != null) {
                        arrayList.add(intOrNull);
                    }
                }
                if (arrayList.size() != 2) {
                    arrayList = null;
                    if (arrayList == null) {
                        c4935w1 = new C4935w1(((Number) arrayList.get(0)).intValue(), ((Number) arrayList.get(1)).intValue());
                    }
                } else {
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            if (((Number) it2.next()).intValue() <= 0) {
                                arrayList = null;
                                break;
                            }
                        }
                    }
                    if (arrayList == null) {
                    }
                }
            }
        }
        if (c4935w1 != null) {
            return new C4908v1(map2, c4935w1);
        }
        Map mutableMap2 = MapsKt.toMutableMap(map2);
        mutableMap2.remove("ab-type");
        mutableMap2.remove("ab-ad-slot");
        return new C4908v1(mutableMap2, null);
    }
}

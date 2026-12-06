package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.MetaInfo;
import io.bidmachine.unified.UnifiedMediationParams;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.vm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4929vm {
    public static final Map a(H h) {
        String creativeType;
        Intrinsics.checkNotNullParameter(h, "<this>");
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("plId", Long.valueOf(h.f5902a.f6672a.f6357a)), TuplesKt.to("plType", h.f5902a.f6672a.h), TuplesKt.to("adType", "native"), TuplesKt.to("markupType", h.c), TuplesKt.to(UnifiedMediationParams.KEY_CREATIVE_ID, "\"" + h.e + "\""), TuplesKt.to("impressionId", "\"" + h.m.b + "\""), TuplesKt.to("isRewarded", Boolean.valueOf(h.b.f5833a)));
        MetaInfo metaInfo = h.d;
        if (metaInfo != null && (creativeType = metaInfo.getCreativeType()) != null) {
            mapMutableMapOf.put("creativeType", creativeType);
        }
        String str = h.i;
        if (str != null) {
            mapMutableMapOf.put("metadataBlob", str);
        }
        return mapMutableMapOf;
    }

    public static final Map a(C4796r1 c4796r1) {
        Intrinsics.checkNotNullParameter(c4796r1, "<this>");
        return MapsKt.mutableMapOf(TuplesKt.to("plId", Long.valueOf(c4796r1.f6672a.f6357a)), TuplesKt.to("plType", c4796r1.f6672a.h), TuplesKt.to("adType", "native"));
    }
}

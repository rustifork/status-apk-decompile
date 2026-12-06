package com.inmobi.media;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Nm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fa f6061a;

    public Nm(Fa mConfigIncludeIdMaskMap) {
        Intrinsics.checkNotNullParameter(mConfigIncludeIdMaskMap, "mConfigIncludeIdMaskMap");
        this.f6061a = mConfigIncludeIdMaskMap;
    }

    public final HashMap a() {
        C4989y1 c4989y1;
        String str;
        HashMap map = new HashMap();
        try {
            if (this.f6061a.a() && (c4989y1 = Mm.f6037a) != null && (str = c4989y1.b) != null) {
                Intrinsics.checkNotNull(str);
                map.put("GPID", str);
            }
            return map;
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("Nm", "getSimpleName(...)");
            return map;
        }
    }
}

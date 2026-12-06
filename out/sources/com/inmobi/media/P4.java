package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class P4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6088a = "P4";

    public final C4930vn a(D2 configResponseObj, N4 configRequestContext) {
        Integer num;
        Intrinsics.checkNotNullParameter(configResponseObj, "configResponseObj");
        Intrinsics.checkNotNullParameter(configRequestContext, "configRequestContext");
        int iB = configResponseObj.b();
        Config config = configRequestContext.b;
        if (iB == 200) {
            try {
                Config configA = configResponseObj.a();
                if (configA == null) {
                    String tag = this.f6088a;
                    Intrinsics.checkNotNullExpressionValue(tag, "tag");
                    num = 3;
                } else if (configA.isValid()) {
                    num = null;
                } else {
                    String tag2 = this.f6088a;
                    Intrinsics.checkNotNullExpressionValue(tag2, "tag");
                    num = 4;
                }
                if (num != null) {
                    iB = num.intValue();
                } else {
                    if (configA == null) {
                        throw new IllegalArgumentException("Config object is null");
                    }
                    config = configA;
                }
            } catch (IllegalArgumentException unused) {
                iB = 2;
            }
        } else if (iB != 304) {
            String tag3 = this.f6088a;
            Intrinsics.checkNotNullExpressionValue(tag3, "tag");
            String str = "Config fetch failed with status code " + iB;
            iB += 1000;
        } else {
            String tag4 = this.f6088a;
            Intrinsics.checkNotNullExpressionValue(tag4, "tag");
            String str2 = "Config not modified " + configRequestContext.b.getType();
        }
        return new C4930vn(iB, config);
    }
}

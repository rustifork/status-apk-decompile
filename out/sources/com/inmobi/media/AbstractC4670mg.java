package com.inmobi.media;

import android.content.Context;
import com.iab.omid.library.inmobi.Omid;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.mg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4670mg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6577a = 0;

    static {
        Intrinsics.checkNotNullExpressionValue("mg", "getSimpleName(...)");
    }

    public static boolean a(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        try {
            if (!Omid.isActive()) {
                Omid.activate(applicationContext);
            }
            return Omid.isActive();
        } catch (Throwable th) {
            String str = "Did you add omsdk-android.aar? Failed to init openMeasurementSDK: " + th.getStackTrace();
            return false;
        }
    }
}

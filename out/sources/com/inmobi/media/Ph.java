package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.media.core.config.models.AdConfig;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Ph extends AbstractC4509gq {
    public final AdConfig.ViewabilityConfig l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ph(AdConfig.ViewabilityConfig viewabilityConfig, byte b, Y9 y9) {
        super(new WeakHashMap(10), new Handler(Looper.getMainLooper()), b, y9);
        Q7 visibilityChecker = T7.k;
        Intrinsics.checkNotNullParameter(visibilityChecker, "visibilityChecker");
        Intrinsics.checkNotNullParameter(visibilityChecker, "visibilityChecker");
        this.l = viewabilityConfig;
    }

    @Override // com.inmobi.media.AbstractC4509gq
    public final void d() {
        String str = "onPostVisibilityCheck " + this;
        if (this.j || this.g.get()) {
            return;
        }
        this.j = true;
        this.k = BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.e, null, null, new C4481fq(new WeakReference(this), null), 3, null);
    }
}

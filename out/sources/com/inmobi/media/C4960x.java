package com.inmobi.media;

import android.content.Context;
import android.webkit.URLUtil;
import com.inmobi.media.ads.network.inmobiJson.model.Image;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: renamed from: com.inmobi.media.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4960x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6806a;
    public final Image b;
    public final AdConfig.AdChoiceConfig c;
    public final Z9 d;
    public final String e;

    public C4960x(Context context, Image image, AdConfig.AdChoiceConfig adChoiceConfig, Z9 z9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adChoiceConfig, "adChoiceConfig");
        this.f6806a = context;
        this.b = image;
        this.c = adChoiceConfig;
        this.d = z9;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.e = "AdChoice-Image-" + string;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C4960x c4960x, C4732ol c4732ol, String str, int i, ContinuationImpl continuationImpl) {
        C4850t c4850t;
        c4960x.getClass();
        if (continuationImpl instanceof C4850t) {
            c4850t = (C4850t) continuationImpl;
            int i2 = c4850t.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4850t.c = i2 - Integer.MIN_VALUE;
            } else {
                c4850t = new C4850t(c4960x, continuationImpl);
            }
        }
        Object objWithTimeoutOrNull = c4850t.f6718a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c4850t.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            C4933w c4933w = new C4933w(c4960x, str, c4732ol, null);
            c4850t.c = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(i, c4933w, c4850t);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        Boolean bool = (Boolean) objWithTimeoutOrNull;
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C5002ye c5002ye) {
        String url;
        int iIntValue;
        int iIntValue2;
        Image image = this.b;
        if (image == null || (url = image.getUrl()) == null) {
            url = this.c.getUrl();
        } else {
            if (!URLUtil.isNetworkUrl(url)) {
                url = null;
            }
            if (url == null) {
            }
        }
        String str = url;
        Image image2 = this.b;
        if (image2 != null) {
            int width = image2.getWidth();
            Integer numValueOf = Integer.valueOf(width);
            if (width <= 0) {
                numValueOf = null;
            }
            iIntValue = numValueOf != null ? numValueOf.intValue() : this.c.getWidth();
        }
        int i = iIntValue;
        Image image3 = this.b;
        if (image3 != null) {
            int height = image3.getHeight();
            Integer numValueOf2 = height > 0 ? Integer.valueOf(height) : null;
            iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : this.c.getHeight();
        }
        int i2 = iIntValue2;
        int loadTimeout = this.c.getLoadTimeout();
        if (!URLUtil.isNetworkUrl(str)) {
            Z9 z9 = this.d;
            if (z9 != null) {
                z9.b("AdChoiceViewManager", "Invalid URL: " + str);
            }
            throw new C4412dd();
        }
        return BuildersKt.withContext(Dispatchers.getMain(), new C4822s(this, str, loadTimeout, i, i2, null), c5002ye);
    }
}

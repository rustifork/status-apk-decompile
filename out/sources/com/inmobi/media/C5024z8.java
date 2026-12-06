package com.inmobi.media;

import android.webkit.URLUtil;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.z8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5024z8 implements Yh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6858a;

    public C5024z8(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.f6858a = content;
        String str = "HtmlUrlPubContent: " + content;
    }

    @Override // com.inmobi.media.Yh
    public final Object a(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.inmobi.media.Yh
    public final Object b() {
        return StringsKt.trim((CharSequence) this.f6858a).toString();
    }

    @Override // com.inmobi.media.Yh
    public final void a() {
        String str = "validateOrThrow: " + this.f6858a;
        if (URLUtil.isValidUrl(StringsKt.trim((CharSequence) this.f6858a).toString())) {
            return;
        }
        HashMap map = new HashMap();
        map.put("errorCode", (short) 2162);
        throw new C4332ai(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C4954wk(map));
    }
}

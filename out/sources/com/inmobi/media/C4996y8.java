package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.y8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4996y8 implements Yh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6834a;

    public C4996y8(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.f6834a = content;
        String str = "HtmlPubContent: " + content;
    }

    @Override // com.inmobi.media.Yh
    public final Object a(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.inmobi.media.Yh
    public final Object b() {
        return this.f6834a;
    }

    @Override // com.inmobi.media.Yh
    public final void a() {
        String str = "validateOrThrow: " + this.f6834a;
        if (this.f6834a.length() != 0) {
            return;
        }
        HashMap map = new HashMap();
        map.put("errorCode", (short) 2162);
        throw new C4332ai(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C4954wk(map));
    }
}

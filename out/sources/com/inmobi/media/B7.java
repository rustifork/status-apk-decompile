package com.inmobi.media;

import androidx.browser.trusted.sharing.ShareTarget;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes13.dex */
public final class B7 extends Wj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f5782a;

    public B7(HashMap payload, int i) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.f5782a = payload;
    }

    @Override // com.inmobi.media.Wj
    public final void a(BufferedSink bufferedSink) throws IOException {
        Intrinsics.checkNotNullParameter(bufferedSink, "bufferedSink");
        bufferedSink.writeUtf8(AbstractC4487g4.a(this.f5782a));
    }

    @Override // com.inmobi.media.Wj
    public final String a() {
        return ShareTarget.ENCODING_TYPE_URL_ENCODED;
    }

    public B7(HashMap payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.f5782a = payload;
    }
}

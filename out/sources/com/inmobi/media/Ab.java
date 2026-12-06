package com.inmobi.media;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class Ab extends Wj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f5763a;

    public Ab(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.f5763a = jsonObject;
    }

    @Override // com.inmobi.media.Wj
    public final void a(BufferedSink bufferedSink) throws IOException {
        Intrinsics.checkNotNullParameter(bufferedSink, "bufferedSink");
        String string = this.f5763a.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        bufferedSink.writeUtf8(string);
    }

    @Override // com.inmobi.media.Wj
    public final String a() {
        return "application/json";
    }
}

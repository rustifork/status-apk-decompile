package com.inmobi.media;

import io.bidmachine.util.MimeTypes;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;

/* JADX INFO: renamed from: com.inmobi.media.g3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4486g3 extends Wj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f6442a;

    public C4486g3(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f6442a = bytes;
    }

    @Override // com.inmobi.media.Wj
    public final void a(BufferedSink bufferedSink) throws IOException {
        Intrinsics.checkNotNullParameter(bufferedSink, "bufferedSink");
        bufferedSink.write(this.f6442a);
    }

    @Override // com.inmobi.media.Wj
    public final String a() {
        return MimeTypes.APPLICATION_OCTET_STREAM;
    }
}

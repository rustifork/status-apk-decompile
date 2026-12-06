package io.bidmachine.analytics.internal.D;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.BytesValue;
import io.bidmachine.analytics.internal.C.a;
import io.bidmachine.analytics.internal.I.g;
import io.bidmachine.analytics.internal.g.C6103e;
import java.io.File;
import java.io.FileInputStream;
import kotlin.io.CloseableKt;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements a.InterfaceC1748a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f10093a;

    public c(File file) {
        this.f10093a = file;
    }

    @Override // io.bidmachine.analytics.internal.C.a.InterfaceC1748a
    public BytesValue a(C6103e.a aVar) {
        if (!(aVar instanceof C6103e.a.C1760a)) {
            throw new IllegalStateException("Check failed.");
        }
        BytesValue.Builder builderNewBuilder = BytesValue.newBuilder();
        FileInputStream fileInputStream = new FileInputStream(new File(this.f10093a, g.b(((C6103e.a.C1760a) aVar).a())));
        try {
            ByteString from = ByteString.readFrom(fileInputStream);
            CloseableKt.closeFinally(fileInputStream, null);
            return builderNewBuilder.setValue(from).build();
        } finally {
        }
    }
}

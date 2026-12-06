package io.bidmachine.analytics.internal.D;

import com.explorestack.protobuf.BytesValue;
import io.bidmachine.analytics.internal.C.a;
import io.bidmachine.analytics.internal.I.g;
import io.bidmachine.analytics.internal.g.C6100b;
import io.bidmachine.analytics.internal.g.C6103e;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements a.InterfaceC1748a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.analytics.internal.s.b f10092a;

    public b(io.bidmachine.analytics.internal.s.b bVar) {
        this.f10092a = bVar;
    }

    @Override // io.bidmachine.analytics.internal.C.a.InterfaceC1748a
    public BytesValue a(C6103e.a aVar) throws C6100b {
        List listB = this.f10092a.b();
        if (listB == null) {
            throw new C6100b("List is null");
        }
        if (listB.isEmpty()) {
            throw new C6100b("List is empty");
        }
        if (listB.size() >= this.f10092a.a()) {
            return io.bidmachine.analytics.internal.I.d.b(g.a(listB).toString());
        }
        throw new C6100b("List size less then limit for send");
    }
}

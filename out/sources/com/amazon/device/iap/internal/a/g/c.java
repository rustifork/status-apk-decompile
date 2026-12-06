package com.amazon.device.iap.internal.a.g;

/* JADX INFO: compiled from: ResponseReceivedCommandV2.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c extends a {
    public c(com.amazon.device.iap.internal.a.c cVar, boolean z) {
        super(cVar, "2.0");
        a(com.amazon.a.a.o.b.aa, Boolean.valueOf(z));
    }

    @Override // com.amazon.a.a.n.a.h
    public void l() {
        Object objA = j().a().a(com.amazon.a.a.o.b.ao);
        if (objA == null || !Boolean.TRUE.equals(objA)) {
            a(com.amazon.a.a.o.b.ab, (Object) false);
        } else {
            a(com.amazon.a.a.o.b.ab, (Object) true);
        }
        super.l();
    }
}

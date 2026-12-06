package com.mbridge.msdk.config.component.common.express.node;

import java.util.ArrayList;
import java.util.Set;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: compiled from: AssignmentNode.java */
/* JADX INFO: loaded from: classes13.dex */
public class b extends d {
    private static final Set<String> d = UByte$$ExternalSyntheticBackport0.m15098m(new Object[]{com.amazon.a.a.o.b.f.b, "+=", "-=", "*=", "/=", "%="});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f7000a;
    d b;
    d c;

    public b(String str, d dVar, d dVar2) {
        this.f7000a = str;
        this.b = dVar;
        this.c = dVar2;
    }

    @Override // com.mbridge.msdk.config.component.common.express.node.d
    public Object a(com.mbridge.msdk.config.component.common.express.d dVar, com.mbridge.msdk.config.component.common.express.e eVar, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        Object objA = this.b.a(dVar, com.mbridge.msdk.config.component.common.express.e.ASSIGNMENT, aVar);
        Object objA2 = this.c.a(dVar, eVar, aVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(objA2);
        return dVar.a(objA, arrayList, this.f7000a, aVar);
    }
}

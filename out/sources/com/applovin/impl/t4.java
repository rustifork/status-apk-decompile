package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import com.applovin.impl.q0;
import com.applovin.impl.t2;

/* JADX INFO: loaded from: classes9.dex */
public class t4 extends t2 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final q0.a f5083n;
    private final Context o;
    private final boolean p;

    public t4(q0.a aVar, boolean z, Context context) {
        super(t2.c.RIGHT_DETAIL);
        this.f5083n = aVar;
        this.o = context;
        this.c = new SpannedString(aVar.a());
        this.p = z;
    }

    @Override // com.applovin.impl.t2
    public SpannedString f() {
        return new SpannedString(this.f5083n.a(this.o));
    }

    @Override // com.applovin.impl.t2
    public boolean o() {
        return false;
    }

    @Override // com.applovin.impl.t2
    public boolean p() {
        Boolean boolB = this.f5083n.b(this.o);
        if (boolB != null) {
            return boolB.equals(Boolean.valueOf(this.p));
        }
        return false;
    }
}

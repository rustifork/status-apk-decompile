package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᵂ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1010 extends WeakHashMap implements InterfaceC0685 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0984 f2929;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0765 f2930;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1010(C0984 c0984, WeakHashMap weakHashMap, C0765 c0765) {
        super(weakHashMap);
        this.f2929 = c0984;
        this.f2930 = c0765;
    }

    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        View view = (View) obj;
        WeakReference weakReference = (WeakReference) obj2;
        this.f2929.m10932(this, this.f2930, StringFog.decrypt("bN9DOrqvIZN121Y4hKsTn2/fR328vxQ=\n", "Ir43U8zKYPc=\n"), view, weakReference);
        return (WeakReference) super.put(view, weakReference);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0685
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10773() {
        return this;
    }
}

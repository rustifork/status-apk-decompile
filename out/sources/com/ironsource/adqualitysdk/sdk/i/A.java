package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.unity3d.services.core.request.WebRequestEvent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class A implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ Y f161;

    public A(Y y) {
        this.f161 = y;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        Y y = this.f161;
        byte b = 0;
        String str = (String) arrayList.get(0);
        y.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 183181625) {
            b = (iHashCode == 2066319421 && str.equals(StringFog.decrypt("s4YHAkUM\n", "9cdOTgBIeiE=\n"))) ? (byte) 1 : (byte) -1;
        } else if (!str.equals(StringFog.decrypt("AhaOUOUvRac=\n", "QVnDAKlqEeI=\n"))) {
        }
        if (b == 0) {
            return WebRequestEvent.COMPLETE;
        }
        if (b != 1) {
            return null;
        }
        return WebRequestEvent.FAILED;
    }
}

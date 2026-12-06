package com.inmobi.media;

import android.util.Base64;
import java.util.BitSet;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4317a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BitSet f6323a;

    public final void a(String b64String) {
        byte[] value;
        BitSet bitSetValueOf;
        Intrinsics.checkNotNullParameter(b64String, "b64String");
        try {
            value = Base64.decode(b64String, 0);
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            U9.a(e);
            value = null;
        }
        if (value != null) {
            Intrinsics.checkNotNullParameter(value, "value");
            Y5.f6284a.getClass();
            if (Y5.w()) {
                bitSetValueOf = BitSet.valueOf(value);
            } else {
                Intrinsics.checkNotNullParameter(value, "<this>");
                BitSet bitSet = new BitSet(value.length * 8);
                int i = 0;
                for (byte b : value) {
                    int i2 = 0;
                    while (i2 < 8) {
                        boolean z = true;
                        int i3 = i + 1;
                        if (((b >> ((byte) i2)) & 1) != 1) {
                            z = false;
                        }
                        bitSet.set(i, z);
                        i2++;
                        i = i3;
                    }
                }
                bitSetValueOf = bitSet;
            }
            this.f6323a = bitSetValueOf;
        }
    }
}

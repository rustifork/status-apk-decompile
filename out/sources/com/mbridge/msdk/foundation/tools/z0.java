package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.foundation.tools.FastKV;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: StringSetEncoder.java */
/* JADX INFO: loaded from: classes13.dex */
class z0 implements FastKV.b<Set<String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final z0 f7576a = new z0();

    private z0() {
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<String> a(byte[] bArr, int i, int i2) {
        int i3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i2 > 0) {
            b0 b0Var = new b0(bArr, i);
            int i4 = i + i2;
            while (true) {
                i3 = b0Var.b;
                if (i3 >= i4) {
                    break;
                }
                linkedHashSet.add(b0Var.e(b0Var.g()));
            }
            if (i3 != i4) {
                throw new IllegalArgumentException("Invalid String set");
            }
        }
        return linkedHashSet;
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    public byte[] a(Set<String> set) {
        if (set.isEmpty()) {
            return new byte[0];
        }
        int size = set.size();
        int[] iArr = new int[size];
        String[] strArr = new String[size];
        int iF = 0;
        int i = 0;
        for (String str : set) {
            if (str == null) {
                iF += 5;
                iArr[i] = -1;
            } else {
                int iB = b0.b(str);
                strArr[i] = str;
                iArr[i] = iB;
                iF += b0.f(iB) + iB;
            }
            i++;
        }
        b0 b0Var = new b0(iF);
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = iArr[i2];
            b0Var.h(i3);
            if (i3 >= 0) {
                b0Var.c(strArr[i2]);
            }
        }
        return b0Var.f7535a;
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    public String a() {
        return "StringSet";
    }
}

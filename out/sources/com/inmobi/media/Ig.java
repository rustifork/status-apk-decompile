package com.inmobi.media;

import com.facebook.imagepipeline.common.RotationOptions;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Ig {
    public static final Hg a(byte b) {
        return b == 1 ? Hg.f5918a : b == 2 ? Hg.c : b == 3 ? Hg.b : b == 4 ? Hg.d : Hg.f5918a;
    }

    public static final boolean b(Hg hg) {
        Intrinsics.checkNotNullParameter(hg, "<this>");
        return hg == Hg.b || hg == Hg.d;
    }

    public static final int a(Hg hg) {
        Intrinsics.checkNotNullParameter(hg, "<this>");
        int iOrdinal = hg.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        if (iOrdinal == 1) {
            return 90;
        }
        if (iOrdinal == 2) {
            return 180;
        }
        if (iOrdinal == 3) {
            return RotationOptions.ROTATE_270;
        }
        throw new NoWhenBranchMatchedException();
    }
}

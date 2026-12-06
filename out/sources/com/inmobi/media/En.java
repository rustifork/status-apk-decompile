package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes13.dex */
public final class En {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final En f5851a = new En();

    /* JADX WARN: Removed duplicated region for block: B:27:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00ba -> B:19:0x005e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, ContinuationImpl continuationImpl) throws Fn {
        Dn dn;
        Kf kf;
        int i;
        Of of;
        if (continuationImpl instanceof Dn) {
            dn = (Dn) continuationImpl;
            int i2 = dn.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dn.e = i2 - Integer.MIN_VALUE;
            } else {
                dn = new Dn(this, continuationImpl);
            }
        }
        Object obj = dn.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dn.e;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!An.a(str)) {
                throw new Fn((short) 1114);
            }
            kf = new Kf(str, null, null, null, null, false, 62);
            i = 0;
        } else {
            if (i3 == 1) {
                i = dn.f5829a;
                kf = dn.b;
                ResultKt.throwOnFailure(obj);
                of = (Of) obj;
                if (!AbstractC4846sn.a(of)) {
                    IntRange intRange = Tf.f6187a;
                    Intrinsics.checkNotNullParameter(of, "<this>");
                    return of.d().string(Charsets.UTF_8);
                }
                IntRange intRange2 = Tf.f6187a;
                Intrinsics.checkNotNullParameter(of, "<this>");
                IntRange intRange3 = Tf.b;
                int first = intRange3.getFirst();
                int last = intRange3.getLast();
                int iC = of.c();
                if (first > iC || iC > last) {
                    dn.b = kf;
                    dn.f5829a = i;
                    dn.e = 2;
                    if (DelayKt.delay(100L, dn) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                throw new Fn((short) 1113);
            }
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = dn.f5829a;
            kf = dn.b;
            ResultKt.throwOnFailure(obj);
        }
        int i4 = i + 1;
        if (i < 3) {
            C4493ga c4493ga = (C4493ga) If.c.getValue();
            dn.b = kf;
            dn.f5829a = i4;
            dn.e = 1;
            Object objA = c4493ga.f6446a.a(kf, dn);
            if (objA != coroutine_suspended) {
                i = i4;
                obj = objA;
                of = (Of) obj;
                if (!AbstractC4846sn.a(of)) {
                }
            }
            return coroutine_suspended;
        }
        throw new Fn((short) 1113);
    }
}

package com.inmobi.media;

import java.util.ArrayList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes13.dex */
public final class Un {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Un f6214a = new Un();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, C4987y c4987y, ArrayList arrayList, ContinuationImpl continuationImpl) throws Fn {
        Tn tn;
        C5039zn c5039zn;
        Fn e;
        C5039zn c5039zn2;
        if (continuationImpl instanceof Tn) {
            tn = (Tn) continuationImpl;
            int i = tn.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                tn.d = i - Integer.MIN_VALUE;
            } else {
                tn = new Tn(this, continuationImpl);
            }
        }
        Object obj = tn.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = tn.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            H h = c4987y.b;
            c5039zn = new C5039zn(h);
            Rn rn = new Rn(c4987y.b.f5902a.b.getVastVideo(), c5039zn, c4987y.f6827a.c);
            try {
                Map mapA = AbstractC4929vm.a(h);
                C4589jm c4589jm = C4589jm.f6516a;
                C4589jm.b("VastParseStart", mapA, EnumC4704nm.f6602a);
                tn.f6192a = c5039zn;
            } catch (Fn e2) {
                e = e2;
            }
            try {
                tn.d = 1;
                Object objA = rn.a(str, arrayList, tn);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objA;
                c5039zn2 = c5039zn;
            } catch (Fn e3) {
                e = e3;
                short s = e.f5877a;
                Map mapA2 = AbstractC4929vm.a(c5039zn.f6868a);
                mapA2.put("errorCode", Short.valueOf(s));
                C4589jm c4589jm2 = C4589jm.f6516a;
                C4589jm.b("VastParseFailure", mapA2, EnumC4704nm.f6602a);
                throw e;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5039zn2 = tn.f6192a;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Fn e4) {
                e = e4;
                c5039zn = c5039zn2;
                short s2 = e.f5877a;
                Map mapA22 = AbstractC4929vm.a(c5039zn.f6868a);
                mapA22.put("errorCode", Short.valueOf(s2));
                C4589jm c4589jm22 = C4589jm.f6516a;
                C4589jm.b("VastParseFailure", mapA22, EnumC4704nm.f6602a);
                throw e;
            }
        }
        Map mapA3 = AbstractC4929vm.a(c5039zn2.f6868a);
        C4589jm c4589jm3 = C4589jm.f6516a;
        C4589jm.b("VastParseSuccess", mapA3, EnumC4704nm.f6602a);
        return obj;
    }
}

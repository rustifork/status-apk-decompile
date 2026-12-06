package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.dj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4418dj extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f6399a;
    public C4973xc b;
    public int c;
    public final /* synthetic */ C4445ej d;
    public final /* synthetic */ long e;
    public final /* synthetic */ boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4418dj(C4445ej c4445ej, long j, boolean z, Continuation continuation) {
        super(2, continuation);
        this.d = c4445ej;
        this.e = j;
        this.f = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4418dj(this.d, this.e, this.f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4418dj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0078, code lost:
    
        if (r2.b(r7, r17) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C4779qc c4779qc;
        C4973xc c4973xc;
        Object objB;
        C4973xc dao;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.c;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            C4445ej c4445ej = this.d;
            long j = this.e;
            boolean z = this.f;
            String str = c4445ej.j;
            c4779qc = new C4779qc(str, j, 0, 0L, z, c4445ej.k.get(), 12);
            c4973xc = (C4973xc) AbstractC5000yc.f6838a.getValue();
            this.f6399a = c4779qc;
            this.b = c4973xc;
            this.c = 1;
            objB = c4973xc.b(str, this);
            if (objB != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C4973xc c4973xc2 = (C4973xc) this.f6399a;
            ResultKt.throwOnFailure(obj);
            dao = c4973xc2;
            CoroutineScope coroutineScope = Sc.f6162a;
            long j2 = this.e;
            C4445ej c4445ej2 = this.d;
            long j3 = j2 - c4445ej2.b;
            int i2 = c4445ej2.c;
            Intrinsics.checkNotNullParameter(dao, "dao");
            if (!Sc.c.getAndSet(true)) {
                Qc runnable = new Qc(dao, j3, i2, null);
                CoroutineScope coroutineScope2 = AbstractC4903un.f6756a;
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                BuildersKt__Builders_commonKt.launch$default(AbstractC4903un.f6756a, null, null, new C4818rn(10000L, null, runnable), 3, null);
            }
            return Unit.INSTANCE;
        }
        c4973xc = this.b;
        c4779qc = (C4779qc) this.f6399a;
        ResultKt.throwOnFailure(obj);
        objB = obj;
        if (((Boolean) objB).booleanValue()) {
            this.f6399a = null;
            this.b = null;
            this.c = 2;
        } else {
            this.f6399a = c4973xc;
            this.b = null;
            this.c = 3;
            if (c4973xc.a(c4779qc, this) != coroutine_suspended) {
                dao = c4973xc;
                CoroutineScope coroutineScope3 = Sc.f6162a;
                long j22 = this.e;
                C4445ej c4445ej22 = this.d;
                long j32 = j22 - c4445ej22.b;
                int i22 = c4445ej22.c;
                Intrinsics.checkNotNullParameter(dao, "dao");
                if (!Sc.c.getAndSet(true)) {
                }
                return Unit.INSTANCE;
            }
        }
        return coroutine_suspended;
    }
}

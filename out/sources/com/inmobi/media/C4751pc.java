package com.inmobi.media;

import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: renamed from: com.inmobi.media.pc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4751pc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Mutex[] f6635a;
    public final LinkedHashMap b;

    public C4751pc() {
        Mutex[] mutexArr = new Mutex[16];
        for (int i = 0; i < 16; i++) {
            mutexArr[i] = MutexKt.Mutex$default(false, 1, null);
        }
        this.f6635a = mutexArr;
        this.b = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, vq vqVar, ContinuationImpl continuationImpl) throws Throwable {
        C4694nc c4694nc;
        Mutex mutex;
        Function1 function1;
        Mutex mutex2;
        Object obj;
        String str2;
        if (continuationImpl instanceof C4694nc) {
            c4694nc = (C4694nc) continuationImpl;
            int i = c4694nc.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4694nc.f = i - Integer.MIN_VALUE;
            } else {
                c4694nc = new C4694nc(this, continuationImpl);
            }
        }
        Object obj2 = c4694nc.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4694nc.f;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                mutex = this.f6635a[Math.floorMod(str != null ? str.hashCode() : 0, 16)];
                c4694nc.f6594a = str;
                c4694nc.b = vqVar;
                c4694nc.c = mutex;
                c4694nc.f = 1;
                function1 = vqVar;
                if (mutex.lock(null, c4694nc) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) c4694nc.b;
                str2 = c4694nc.f6594a;
                try {
                    ResultKt.throwOnFailure(obj2);
                    this.b.put(str2, obj2);
                    obj = obj2;
                    mutex = mutex2;
                    mutex.unlock(null);
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            Mutex mutex3 = c4694nc.c;
            Function1 function12 = (Function1) c4694nc.b;
            String str3 = c4694nc.f6594a;
            ResultKt.throwOnFailure(obj2);
            mutex = mutex3;
            str = str3;
            function1 = function12;
            obj = this.b.get(str);
            if (obj == null) {
                c4694nc.f6594a = str;
                c4694nc.b = mutex;
                c4694nc.c = null;
                c4694nc.f = 2;
                Object objInvoke = function1.invoke(c4694nc);
                if (objInvoke != coroutine_suspended) {
                    str2 = str;
                    mutex2 = mutex;
                    obj2 = objInvoke;
                    this.b.put(str2, obj2);
                    obj = obj2;
                    mutex = mutex2;
                }
                return coroutine_suspended;
            }
            mutex.unlock(null);
            return obj;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    public final String toString() {
        String str = this.b.toString();
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        C4723oc c4723oc;
        String str2;
        Mutex mutex;
        if (continuationImpl instanceof C4723oc) {
            c4723oc = (C4723oc) continuationImpl;
            int i = c4723oc.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4723oc.e = i - Integer.MIN_VALUE;
            } else {
                c4723oc = new C4723oc(this, continuationImpl);
            }
        }
        Object obj = c4723oc.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4723oc.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.f6635a[Math.floorMod(str != null ? str.hashCode() : 0, 16)];
            c4723oc.f6616a = str;
            c4723oc.b = mutex2;
            c4723oc.e = 1;
            if (mutex2.lock(null, c4723oc) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            mutex = mutex2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = c4723oc.b;
            str2 = c4723oc.f6616a;
            ResultKt.throwOnFailure(obj);
        }
        try {
            this.b.remove(str2);
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }
}

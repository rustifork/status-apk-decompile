package com.inmobi.media;

import android.content.Context;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes13.dex */
public final class M6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6022a;
    public final E6 b;
    public final Ng c;
    public final C4589jm d;
    public final String e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public final CoroutineScope h;
    public D6 i;
    public Job j;

    public M6(String tableName, E6 mEventDao, Ng mPayloadProvider, D6 eventConfig, C4589jm c4589jm) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(mEventDao, "mEventDao");
        Intrinsics.checkNotNullParameter(mPayloadProvider, "mPayloadProvider");
        Intrinsics.checkNotNullParameter(eventConfig, "eventConfig");
        this.f6022a = tableName;
        this.b = mEventDao;
        this.c = mPayloadProvider;
        this.d = c4589jm;
        this.e = "M6";
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = AbstractC4664ma.d;
        this.i = eventConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(M6 listener, boolean z, ContinuationImpl continuationImpl) throws InterruptedException {
        G6 g6;
        D6 d6;
        boolean z2;
        Nm nm;
        D6 d62;
        boolean z3;
        Nm nm2;
        int i;
        long j;
        Object objA;
        int i2;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        Nm nm3;
        long j2;
        F6 payload;
        listener.getClass();
        if (continuationImpl instanceof G6) {
            g6 = (G6) continuationImpl;
            int i4 = g6.j;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                g6.j = i4 - Integer.MIN_VALUE;
            } else {
                g6 = new G6(listener, continuationImpl);
            }
        }
        G6 g62 = g6;
        Object objA2 = g62.h;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = g62.j;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objA2);
            d6 = listener.i;
            if (listener.g.get() || listener.f.get() || d6 == null) {
                return Unit.INSTANCE;
            }
            String TAG = listener.e;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            long jCurrentTimeMillis = System.currentTimeMillis() - (d6.b * ((long) 1000));
            E6 e6 = listener.b;
            g62.f5887a = null;
            g62.b = d6;
            z2 = z;
            g62.c = z2;
            g62.j = 1;
            if (e6.a(jCurrentTimeMillis, g62) != coroutine_suspended) {
                nm = null;
            }
            return coroutine_suspended;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                boolean z7 = g62.c;
                D6 d63 = g62.b;
                Nm nm4 = g62.f5887a;
                ResultKt.throwOnFailure(objA2);
                d62 = d63;
                nm2 = nm4;
                z3 = z7;
                int iIntValue = ((Number) objA2).intValue();
                Y5.f6284a.getClass();
                int iN = Y5.n();
                D6 d64 = listener.i;
                i = d64 != null ? 0 : (iN == 0 || iN != 1) ? d64.g : d64.e;
                j = d64 != null ? 0L : (iN == 0 || iN != 1) ? d64.j : d64.i;
                long j3 = d62.d;
                g62.f5887a = nm2;
                g62.b = d62;
                g62.c = z3;
                g62.e = iIntValue;
                g62.f = i;
                g62.g = j;
                g62.j = 3;
                objA = listener.a(j3, g62);
                if (objA != coroutine_suspended) {
                    i2 = iIntValue;
                    objA2 = objA;
                    boolean zBooleanValue = ((Boolean) objA2).booleanValue();
                    long j4 = d62.c;
                    long j5 = d62.d;
                    g62.f5887a = nm2;
                    g62.b = d62;
                    g62.c = z3;
                    g62.e = i2;
                    g62.f = i;
                    g62.g = j;
                    g62.d = zBooleanValue;
                    g62.j = 4;
                    objA2 = listener.a(j4, j5, g62);
                    if (objA2 != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i5 == 3) {
                long j6 = g62.g;
                int i6 = g62.f;
                int i7 = g62.e;
                z3 = g62.c;
                d62 = g62.b;
                nm2 = g62.f5887a;
                ResultKt.throwOnFailure(objA2);
                j = j6;
                i = i6;
                i2 = i7;
                boolean zBooleanValue2 = ((Boolean) objA2).booleanValue();
                long j42 = d62.c;
                long j52 = d62.d;
                g62.f5887a = nm2;
                g62.b = d62;
                g62.c = z3;
                g62.e = i2;
                g62.f = i;
                g62.g = j;
                g62.d = zBooleanValue2;
                g62.j = 4;
                objA2 = listener.a(j42, j52, g62);
                if (objA2 != coroutine_suspended) {
                    z4 = z3;
                    z5 = zBooleanValue2;
                    i3 = i;
                    boolean zBooleanValue3 = ((Boolean) objA2).booleanValue();
                    if (i3 > i2) {
                    }
                    Ng ng = listener.c;
                    g62.f5887a = nm2;
                    g62.b = d62;
                    g62.c = z4;
                    g62.g = j;
                    g62.j = 5;
                    objA2 = ng.a(g62);
                    if (objA2 != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i5 != 4) {
                if (i5 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j7 = g62.g;
                boolean z8 = g62.c;
                D6 d65 = g62.b;
                Nm nm5 = g62.f5887a;
                ResultKt.throwOnFailure(objA2);
                z6 = z8;
                d62 = d65;
                nm3 = nm5;
                j2 = j7;
                payload = (F6) objA2;
                if (payload != null) {
                    listener.f.set(true);
                    Lazy lazy = O6.f6070a;
                    String str = d62.k;
                    int i8 = d62.f5817a + 1;
                    Intrinsics.checkNotNullParameter(payload, "payload");
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    O6.a(payload, str, i8, i8, j2, nm3, listener, z6);
                }
                return Unit.INSTANCE;
            }
            z5 = g62.d;
            long j8 = g62.g;
            i3 = g62.f;
            i2 = g62.e;
            boolean z9 = g62.c;
            d62 = g62.b;
            nm2 = g62.f5887a;
            ResultKt.throwOnFailure(objA2);
            j = j8;
            z4 = z9;
            boolean zBooleanValue32 = ((Boolean) objA2).booleanValue();
            if (i3 > i2 || z5 || zBooleanValue32) {
                Ng ng2 = listener.c;
                g62.f5887a = nm2;
                g62.b = d62;
                g62.c = z4;
                g62.g = j;
                g62.j = 5;
                objA2 = ng2.a(g62);
                if (objA2 != coroutine_suspended) {
                    z6 = z4;
                    nm3 = nm2;
                    j2 = j;
                    payload = (F6) objA2;
                    if (payload != null) {
                    }
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        boolean z10 = g62.c;
        d6 = g62.b;
        nm = g62.f5887a;
        ResultKt.throwOnFailure(objA2);
        z2 = z10;
        E6 e62 = listener.b;
        g62.f5887a = nm;
        g62.b = d6;
        g62.c = z2;
        g62.j = 2;
        objA2 = e62.a(g62);
        if (objA2 != coroutine_suspended) {
            d62 = d6;
            z3 = z2;
            nm2 = nm;
            int iIntValue2 = ((Number) objA2).intValue();
            Y5.f6284a.getClass();
            int iN2 = Y5.n();
            D6 d642 = listener.i;
            if (d642 != null) {
            }
            if (d642 != null) {
            }
            long j32 = d62.d;
            g62.f5887a = nm2;
            g62.b = d62;
            g62.c = z3;
            g62.e = iIntValue2;
            g62.f = i;
            g62.g = j;
            g62.j = 3;
            objA = listener.a(j32, g62);
            if (objA != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    public final long a() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return -1L;
        }
        ConcurrentHashMap concurrentHashMap = Db.b;
        Db dbA = Cb.a(context, "batch_processing_info");
        String key = this.f6022a + "_last_batch_process";
        Intrinsics.checkNotNullParameter(key, "key");
        return dbA.f5821a.getLong(key, -1L);
    }

    public final void a(long j) {
        Context context = AbstractC4674mk.f6581a;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = Db.b;
            Cb.a(context, "batch_processing_info").a(this.f6022a + "_last_batch_process", j, false);
        }
    }

    public final void a(boolean z) {
        D6 d6 = this.i;
        if (this.g.get() || d6 == null) {
            return;
        }
        long j = d6.c;
        Job job = this.j;
        if (job == null || !job.isActive()) {
            String TAG = this.e;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            CoroutineScope coroutineScope = this.h;
            D6 d62 = this.i;
            long jA = a();
            if (jA == -1) {
                a(System.currentTimeMillis());
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.j = AbstractC4487g4.a(coroutineScope, Math.max(0L, (timeUnit.toSeconds(jA) + (d62 != null ? d62.c : 0L)) - timeUnit.toSeconds(System.currentTimeMillis())) * 1000, j * 1000, new K6(this, z, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, ContinuationImpl continuationImpl) {
        H6 h6;
        if (continuationImpl instanceof H6) {
            h6 = (H6) continuationImpl;
            int i = h6.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                h6.d = i - Integer.MIN_VALUE;
            } else {
                h6 = new H6(this, continuationImpl);
            }
        }
        Object objB = h6.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = h6.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            E6 e6 = this.b;
            h6.f5910a = j;
            h6.d = 1;
            objB = e6.b(1, h6);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = h6.f5910a;
            ResultKt.throwOnFailure(objB);
        }
        List list = (List) objB;
        return Boxing.boxBoolean(!list.isEmpty() && TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - ((F2) list.get(0)).c) > j);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, long j2, ContinuationImpl continuationImpl) {
        L6 l6;
        long seconds;
        if (continuationImpl instanceof L6) {
            l6 = (L6) continuationImpl;
            int i = l6.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                l6.e = i - Integer.MIN_VALUE;
            } else {
                l6 = new L6(this, continuationImpl);
            }
        }
        Object objB = l6.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = l6.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            seconds = j + TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
            E6 e6 = this.b;
            l6.f6002a = j2;
            l6.b = seconds;
            l6.e = 1;
            objB = e6.b(1, l6);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            seconds = l6.b;
            j2 = l6.f6002a;
            ResultKt.throwOnFailure(objB);
        }
        List list = (List) objB;
        return Boxing.boxBoolean(!list.isEmpty() && seconds - TimeUnit.MILLISECONDS.toSeconds(((F2) list.get(0)).c) >= j2);
    }
}

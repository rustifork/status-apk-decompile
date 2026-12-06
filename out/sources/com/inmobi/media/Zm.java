package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class Zm {
    public static final Mutex c = MutexKt.Mutex$default(false, 1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Of f6317a;
    public final LinkedHashSet b;

    public Zm(Of networkResponse, LinkedHashSet inMobiUnifiedIdInterfaceSet) {
        Intrinsics.checkNotNullParameter(networkResponse, "networkResponse");
        Intrinsics.checkNotNullParameter(inMobiUnifiedIdInterfaceSet, "inMobiUnifiedIdInterfaceSet");
        this.f6317a = networkResponse;
        this.b = inMobiUnifiedIdInterfaceSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3 A[Catch: all -> 0x00cb, TryCatch #0 {all -> 0x00cb, blocks: (B:13:0x002d, B:33:0x0084, B:34:0x009d, B:36:0x00a3, B:38:0x00ab, B:39:0x00b6, B:40:0x00ba, B:22:0x0055, B:26:0x0064, B:29:0x007e, B:43:0x00c5), top: B:49:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(JSONObject jSONObject, ContinuationImpl continuationImpl) {
        Ym ym;
        JSONObject jSONObject2;
        Mutex mutex;
        JSONObject jSONObject3;
        if (continuationImpl instanceof Ym) {
            ym = (Ym) continuationImpl;
            int i = ym.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ym.e = i - Integer.MIN_VALUE;
            } else {
                ym = new Ym(this, continuationImpl);
            }
        }
        Object obj = ym.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ym.e;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = c;
                ym.f6299a = jSONObject;
                ym.b = mutex2;
                ym.e = 1;
                if (mutex2.lock(null, ym) != coroutine_suspended) {
                    jSONObject2 = jSONObject;
                    mutex = mutex2;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex = ym.b;
                JSONObject jSONObject4 = ym.f6299a;
                ResultKt.throwOnFailure(obj);
                jSONObject3 = jSONObject4;
                AbstractC4805ra.b(AbstractC4366bn.a(jSONObject3, AbstractC4805ra.b()));
                JSONObject jSONObjectA = AbstractC4366bn.a(AbstractC4805ra.b());
                for (InMobiUnifiedIdInterface inMobiUnifiedIdInterface : this.b) {
                    if (jSONObjectA == null) {
                        AbstractC4366bn.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.NO_LOCAL_DATA_PRESENT));
                    } else {
                        AbstractC4366bn.a(inMobiUnifiedIdInterface, jSONObjectA, null);
                    }
                }
                this.b.clear();
                Unit unit = Unit.INSTANCE;
                mutex.unlock(null);
                return unit;
            }
            mutex = ym.b;
            JSONObject jSONObject5 = ym.f6299a;
            ResultKt.throwOnFailure(obj);
            jSONObject2 = jSONObject5;
            int iC = this.f6317a.c();
            C5022z6 c5022z6 = B6.b;
            if (iC != 192 && iC != 0) {
                Wm wm = Wm.f6254a;
                ym.f6299a = jSONObject2;
                ym.b = mutex;
                ym.e = 2;
                Object objA = AbstractC4487g4.a(Wm.b, new Rm(null), ym);
                if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objA = Unit.INSTANCE;
                }
                if (objA != coroutine_suspended) {
                    jSONObject3 = jSONObject2;
                    AbstractC4805ra.b(AbstractC4366bn.a(jSONObject3, AbstractC4805ra.b()));
                    JSONObject jSONObjectA2 = AbstractC4366bn.a(AbstractC4805ra.b());
                    while (r0.hasNext()) {
                    }
                    this.b.clear();
                    Unit unit2 = Unit.INSTANCE;
                    mutex.unlock(null);
                    return unit2;
                }
                return coroutine_suspended;
            }
            Unit unit3 = Unit.INSTANCE;
            mutex.unlock(null);
            return unit3;
        } catch (Throwable th) {
            jSONObject.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, String str, ContinuationImpl continuationImpl) throws Throwable {
        Xm xm;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        if (continuationImpl instanceof Xm) {
            xm = (Xm) continuationImpl;
            int i2 = xm.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xm.f = i2 - Integer.MIN_VALUE;
            } else {
                xm = new Xm(this, continuationImpl);
            }
        }
        Object obj = xm.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = xm.f;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = c;
                xm.b = str;
                xm.c = mutex;
                xm.f6274a = i;
                xm.f = 1;
                if (mutex.lock(null, xm) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = xm.c;
                str = xm.b;
                try {
                    ResultKt.throwOnFailure(obj);
                    a(str);
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    mutex = mutex2;
                    mutex.unlock(null);
                    throw th;
                }
            }
            i = xm.f6274a;
            Mutex mutex3 = xm.c;
            String str2 = xm.b;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            str = str2;
            String str3 = "ErrorCode = " + i;
            String str4 = "ErrorMessage = " + str;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("errorCode", Integer.valueOf(i));
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("UnifiedIdNetworkResponseFailure", linkedHashMap, EnumC4704nm.f6602a);
            int iC = this.f6317a.c();
            C5022z6 c5022z6 = B6.b;
            if (iC != 192 && iC != 0) {
                Wm wm = Wm.f6254a;
                xm.b = str;
                xm.c = mutex;
                xm.f = 2;
                Object objA = AbstractC4487g4.a(Wm.b, new Rm(null), xm);
                if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objA = Unit.INSTANCE;
                }
                if (objA != coroutine_suspended) {
                    mutex2 = mutex;
                    a(str);
                    Unit unit2 = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return unit2;
                }
                return coroutine_suspended;
            }
            Unit unit3 = Unit.INSTANCE;
            mutex.unlock(null);
            return unit3;
        } catch (Throwable th3) {
            th = th3;
            mutex.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033 A[Catch: all -> 0x0068, JSONException -> 0x006a, Merged into TryCatch #0 {all -> 0x0068, JSONException -> 0x006a, blocks: (B:4:0x000d, B:6:0x0013, B:8:0x001d, B:9:0x0023, B:11:0x0029, B:16:0x0050, B:12:0x0033, B:13:0x0039, B:15:0x003f, B:22:0x006b), top: B:27:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str) {
        JSONObject jSONObjectA = AbstractC4366bn.a(AbstractC4805ra.b());
        try {
            if (jSONObjectA != null) {
                if (jSONObjectA.has("ufids") && jSONObjectA.getJSONArray("ufids").length() > 0) {
                    Iterator it = this.b.iterator();
                    while (it.hasNext()) {
                        AbstractC4366bn.a((InMobiUnifiedIdInterface) it.next(), jSONObjectA, null);
                    }
                } else {
                    Iterator it2 = this.b.iterator();
                    while (it2.hasNext()) {
                        AbstractC4366bn.a((InMobiUnifiedIdInterface) it2.next(), null, new Error(InMobiUnifiedIdInterface.NETWORK_FAILURE_AND_NO_LOCAL_DATA_PRESENT));
                    }
                }
            }
            String str2 = "Ad fetch failed: " + str;
        } catch (JSONException e) {
            e.printStackTrace();
        } finally {
            this.b.clear();
        }
    }
}

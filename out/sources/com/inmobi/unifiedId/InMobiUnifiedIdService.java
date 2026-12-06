package com.inmobi.unifiedId;

import android.content.Context;
import com.amazon.device.iap.internal.c.b;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.media.AbstractC4366bn;
import com.inmobi.media.AbstractC4487g4;
import com.inmobi.media.AbstractC4664ma;
import com.inmobi.media.AbstractC4674mk;
import com.inmobi.media.AbstractC4700ni;
import com.inmobi.media.AbstractC4805ra;
import com.inmobi.media.AbstractC5020z4;
import com.inmobi.media.C4589jm;
import com.inmobi.media.C4833sa;
import com.inmobi.media.C4861ta;
import com.inmobi.media.C4889ua;
import com.inmobi.media.C4917va;
import com.inmobi.media.C4944wa;
import com.inmobi.media.C4971xa;
import com.inmobi.media.Cb;
import com.inmobi.media.D7;
import com.inmobi.media.Db;
import com.inmobi.media.EnumC4704nm;
import com.inmobi.media.J4;
import com.inmobi.media.Kk;
import com.inmobi.media.Oi;
import com.inmobi.media.Vm;
import com.inmobi.media.Wm;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0081@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/inmobi/unifiedId/InMobiUnifiedIdService;", "", "Lcom/inmobi/unifiedId/InMobiUserDataModel;", "inMobiUserDataModel", "", "push", "(Lcom/inmobi/unifiedId/InMobiUserDataModel;)V", "Lcom/inmobi/unifiedId/InMobiUnifiedIdInterface;", "inMobiUnifiedIdInterface", "fetchUnifiedIds", "(Lcom/inmobi/unifiedId/InMobiUnifiedIdInterface;)V", "fetchUnifiedIdsInternal$media_release", "(Lcom/inmobi/unifiedId/InMobiUnifiedIdInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchUnifiedIdsInternal", b.au, "()V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isPushCalled", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "isPushCalled$annotations", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiUnifiedIdService {
    public static final InMobiUnifiedIdService INSTANCE = new InMobiUnifiedIdService();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f6873a = new AtomicBoolean();
    public static final Mutex b = MutexKt.Mutex$default(false, 1, null);

    public static final Object a(InMobiUnifiedIdInterface inMobiUnifiedIdInterface, Continuation continuation) {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        JSONObject jSONObjectB = AbstractC4805ra.b();
        if (!AbstractC4366bn.b(jSONObjectB) && jSONObjectB != null && AbstractC4366bn.c(jSONObjectB)) {
            Wm wm = Wm.f6254a;
            Object objA = Wm.a(inMobiUnifiedIdInterface, continuation);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
        }
        if (inMobiUnifiedIdInterface != null) {
            if (!AbstractC4366bn.b(jSONObjectB)) {
                AbstractC4366bn.a(inMobiUnifiedIdInterface, jSONObjectB, null);
            } else {
                if (f6873a.get()) {
                    Wm wm2 = Wm.f6254a;
                    Object objA2 = Wm.a(inMobiUnifiedIdInterface, continuation);
                    return objA2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA2 : Unit.INSTANCE;
                }
                AbstractC4366bn.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.PUSH_NEEDS_TO_BE_CALLED_FIRST));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$resetInternal(Continuation continuation) {
        C4971xa c4971xa;
        if (continuation instanceof C4971xa) {
            c4971xa = (C4971xa) continuation;
            int i = c4971xa.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4971xa.b = i - Integer.MIN_VALUE;
            } else {
                c4971xa = new C4971xa(continuation);
            }
        }
        Object obj = c4971xa.f6812a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4971xa.b;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            f6873a.set(false);
            c4971xa.b = 1;
            if (D7.a(null, c4971xa) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AbstractC4805ra.b(null);
            AbstractC4805ra.a(null);
            AbstractC4805ra.d = false;
            AbstractC4805ra.c = false;
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Wm wm = Wm.f6254a;
        c4971xa.b = 2;
        Object objA = AbstractC4487g4.a(Wm.b, new Vm(null), c4971xa);
        if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objA = Unit.INSTANCE;
        }
    }

    @JvmStatic
    public static final void fetchUnifiedIds(InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        if (AbstractC4674mk.c()) {
            BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new C4833sa(inMobiUnifiedIdInterface, null), 3, null);
        } else {
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x012c, code lost:
    
        if (a(r12, r0) == r1) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object fetchUnifiedIdsInternal$media_release(InMobiUnifiedIdInterface inMobiUnifiedIdInterface, Continuation<? super Unit> continuation) throws Throwable {
        C4861ta c4861ta;
        boolean zBooleanValue;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        if (continuation instanceof C4861ta) {
            c4861ta = (C4861ta) continuation;
            int i = c4861ta.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4861ta.d = i - Integer.MIN_VALUE;
            } else {
                c4861ta = new C4861ta(continuation);
            }
        }
        Object obj = c4861ta.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4861ta.d;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
                HashMap map = new HashMap();
                C4589jm c4589jm = C4589jm.f6516a;
                C4589jm.b("FetchApiInvoked", map, EnumC4704nm.f6602a);
                Oi oi = Kk.f5990a;
                J4 j4 = AbstractC5020z4.f6856a;
                Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
                boolean enabled = ((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getUnifiedIdServiceConfig().getEnabled();
                if (!enabled) {
                    reset();
                }
                if (!enabled) {
                    Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
                    AbstractC4366bn.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.UNIFIED_SERVICE_IS_NOT_ENABLED));
                    return Unit.INSTANCE;
                }
                if (AbstractC4366bn.c()) {
                    Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
                    AbstractC4366bn.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.USER_HAS_OPTED_OUT));
                    return Unit.INSTANCE;
                }
                Boolean bool = AbstractC4700ni.b;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    Context context = AbstractC4674mk.f6581a;
                    if (context != null) {
                        ConcurrentHashMap concurrentHashMap = Db.b;
                        Db dbA = Cb.a(context, "user_info_store");
                        Intrinsics.checkNotNullParameter("user_age_restricted", "key");
                        AbstractC4700ni.b = Boolean.valueOf(dbA.f5821a.getBoolean("user_age_restricted", false));
                    }
                    Boolean bool2 = AbstractC4700ni.b;
                    zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
                }
                if (zBooleanValue) {
                    Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
                    AbstractC4366bn.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.USER_HAS_AGE_RESTRICTION));
                    return Unit.INSTANCE;
                }
                mutex = b;
                c4861ta.f6726a = inMobiUnifiedIdInterface;
                c4861ta.b = mutex;
                c4861ta.d = 1;
                if (mutex.lock(null, c4861ta) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) c4861ta.f6726a;
                try {
                    ResultKt.throwOnFailure(obj);
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            Mutex mutex3 = c4861ta.b;
            InMobiUnifiedIdInterface inMobiUnifiedIdInterface2 = (InMobiUnifiedIdInterface) c4861ta.f6726a;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            inMobiUnifiedIdInterface = inMobiUnifiedIdInterface2;
            Wm wm = Wm.f6254a;
            if (Wm.b.b.get() != null) {
                c4861ta.f6726a = mutex;
                c4861ta.b = null;
                c4861ta.d = 2;
                if (Wm.a(inMobiUnifiedIdInterface, c4861ta) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex2 = mutex;
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock(null);
                return unit2;
            }
            c4861ta.f6726a = mutex;
            c4861ta.b = null;
            c4861ta.d = 3;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.unlock(null);
            throw th;
        }
    }

    public static /* synthetic */ void isPushCalled$annotations() {
    }

    @JvmStatic
    public static final void push(InMobiUserDataModel inMobiUserDataModel) {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        String str = "push " + inMobiUserDataModel;
        if (AbstractC4674mk.c()) {
            BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new C4889ua(inMobiUserDataModel, null), 3, null);
        } else {
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    @JvmStatic
    public static final void reset() {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        if (AbstractC4674mk.c()) {
            BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new C4944wa(null), 3, null);
        } else {
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    public final AtomicBoolean isPushCalled() {
        return f6873a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00fe, code lost:
    
        if (r9.a((kotlin.coroutines.jvm.internal.ContinuationImpl) r0) == r1) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(InMobiUserDataModel inMobiUserDataModel, Continuation continuation) {
        C4917va c4917va;
        boolean zBooleanValue;
        InMobiUserDataModel inMobiUserDataModel2;
        if (continuation instanceof C4917va) {
            c4917va = (C4917va) continuation;
            int i = c4917va.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4917va.b = i - Integer.MIN_VALUE;
            } else {
                c4917va = new C4917va(continuation);
            }
        }
        Object obj = c4917va.f6769a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4917va.b;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            String str = "pushInternal " + inMobiUserDataModel;
            Oi oi = Kk.f5990a;
            J4 j4 = AbstractC5020z4.f6856a;
            Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
            boolean enabled = ((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getUnifiedIdServiceConfig().getEnabled();
            if (!enabled) {
                reset();
            }
            if (!enabled) {
                Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
                return Unit.INSTANCE;
            }
            if (AbstractC4366bn.c()) {
                Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
                return Unit.INSTANCE;
            }
            Boolean bool = AbstractC4700ni.b;
            boolean zAreEqual = false;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                Context context = AbstractC4674mk.f6581a;
                if (context != null) {
                    ConcurrentHashMap concurrentHashMap = Db.b;
                    Db dbA = Cb.a(context, "user_info_store");
                    Intrinsics.checkNotNullParameter("user_age_restricted", "key");
                    AbstractC4700ni.b = Boolean.valueOf(dbA.f5821a.getBoolean("user_age_restricted", false));
                }
                Boolean bool2 = AbstractC4700ni.b;
                zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
            }
            if (zBooleanValue) {
                Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
                return Unit.INSTANCE;
            }
            D7 d7 = D7.f5818a;
            if (inMobiUserDataModel == null && D7.b == null) {
                zAreEqual = true;
            } else if (inMobiUserDataModel != null && (inMobiUserDataModel2 = D7.b) != null) {
                zAreEqual = Intrinsics.areEqual(inMobiUserDataModel, inMobiUserDataModel2);
            }
            if (zAreEqual && f6873a.get()) {
                Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
                Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
                return Unit.INSTANCE;
            }
            c4917va.b = 1;
            if (D7.a(inMobiUserDataModel, c4917va) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        f6873a.set(true);
        Wm wm = Wm.f6254a;
        c4917va.b = 2;
    }
}

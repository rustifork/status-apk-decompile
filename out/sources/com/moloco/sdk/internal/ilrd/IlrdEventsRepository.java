package com.moloco.sdk.internal.ilrd;

import android.util.Base64;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.explorestack.protobuf.openrtb.LossReason;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.IlrdRequest;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ilrd.c;
import com.moloco.sdk.internal.services.AbstractC5127c;
import com.moloco.sdk.internal.services.I;
import com.moloco.sdk.internal.services.InterfaceC5128d;
import com.moloco.sdk.internal.services.w;
import io.ktor.http.ContentType;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.zip.GZIPOutputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0006\b\u0001\u0018\u0000 W2\u00020\u0001:\u0001,B\u008d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0004\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b!\u0010 J\u001f\u0010!\u001a\n %*\u0004\u0018\u00010$0$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b!\u0010&J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010(J\u000f\u0010)\u001a\u00020\u001eH\u0002¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b+\u0010 J\u0010\u0010,\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b,\u0010 J\r\u0010-\u001a\u00020\u001e¢\u0006\u0004\b-\u0010*J\u0015\u0010+\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b+\u0010.J\u0017\u00101\u001a\u00020\u001e2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u001eH\u0001¢\u0006\u0004\b3\u0010*J\u000f\u0010!\u001a\u00020\u001eH\u0001¢\u0006\u0004\b!\u0010*J\u000f\u00104\u001a\u00020\u001eH\u0001¢\u0006\u0004\b4\u0010*J\u000f\u00105\u001a\u00020\u001eH\u0001¢\u0006\u0004\b5\u0010*J\u000f\u00107\u001a\u000206H\u0007¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010<R\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010<R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010AR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010BR\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010:R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010:R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010CR\u0017\u0010\u0019\u001a\u00020\u00188G¢\u0006\f\n\u0004\b3\u0010D\u001a\u0004\b?\u0010ER\u0017\u0010\u001a\u001a\u00020\u00188G¢\u0006\f\n\u0004\bF\u0010D\u001a\u0004\b@\u0010ER\u0017\u0010\u001b\u001a\u00020\u00188G¢\u0006\f\n\u0004\bG\u0010D\u001a\u0004\b\u001f\u0010ER\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR(\u0010Q\u001a\u0004\u0018\u00010L2\b\u0010M\u001a\u0004\u0018\u00010L8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\b=\u0010PR&\u0010V\u001a\b\u0012\u0004\u0012\u00020$0R8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bS\u0010T\u0012\u0004\b,\u0010*\u001a\u0004\b+\u0010U¨\u0006X"}, d2 = {"Lcom/moloco/sdk/internal/ilrd/IlrdEventsRepository;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", "url", "Lcom/moloco/sdk/xenoss/sdkdevkit/android/persistenttransport/i;", "persistentHttpRequest", "Lkotlin/time/Duration;", "sessionExp", "", "maxBatchSize", "uploadInterval", "sessionMaxLength", "Lcom/moloco/sdk/internal/services/I;", "timeProvider", "Landroidx/lifecycle/Lifecycle;", "processLifeycle", "Lcom/moloco/sdk/internal/services/d;", "advertisingIdService", "pubId", "appId", "Lcom/moloco/sdk/internal/services/w;", "dataStoreService", "Lcom/moloco/sdk/internal/ilrd/d;", "sessionInactiveScheduler", "sessionMaxLengthScheduler", "scheduledUploadScheduler", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Lcom/moloco/sdk/xenoss/sdkdevkit/android/persistenttransport/i;JIJJLcom/moloco/sdk/internal/services/I;Landroidx/lifecycle/Lifecycle;Lcom/moloco/sdk/internal/services/d;Ljava/lang/String;Ljava/lang/String;Lcom/moloco/sdk/internal/services/w;Lcom/moloco/sdk/internal/ilrd/d;Lcom/moloco/sdk/internal/ilrd/d;Lcom/moloco/sdk/internal/ilrd/d;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/moloco/sdk/internal/ilrd/c$a;", "ilrdData", "Lcom/moloco/sdk/IlrdRequest$ImpressionLevelRevenue;", "kotlin.jvm.PlatformType", "(Lcom/moloco/sdk/internal/ilrd/c$a;)Lcom/moloco/sdk/IlrdRequest$ImpressionLevelRevenue;", TypedValues.TransitionType.S_DURATION, "(J)V", CampaignEx.JSON_KEY_AD_K, "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "i", "(Lcom/moloco/sdk/internal/ilrd/c$a;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onPause", "(Landroidx/lifecycle/LifecycleOwner;)V", "m", "j", "l", "", "h", "()Z", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/lang/String;", "Lcom/moloco/sdk/xenoss/sdkdevkit/android/persistenttransport/i;", "J", "e", "I", "f", "g", "Lcom/moloco/sdk/internal/services/I;", "Lcom/moloco/sdk/internal/services/d;", "Lcom/moloco/sdk/internal/services/w;", "Lcom/moloco/sdk/internal/ilrd/d;", "()Lcom/moloco/sdk/internal/ilrd/d;", "n", "o", "Lkotlinx/coroutines/sync/Mutex;", "p", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lcom/moloco/sdk/internal/ilrd/a;", "value", CampaignEx.JSON_KEY_AD_Q, "Lcom/moloco/sdk/internal/ilrd/a;", "()Lcom/moloco/sdk/internal/ilrd/a;", "session", "", "r", "Ljava/util/List;", "()Ljava/util/List;", "events", "s", "moloco-sdk_release"}, k = 1, mv = {2, 0, 0})
public final class IlrdEventsRepository implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int t = 8;
    public static final String u = "IlrdEventsRepository";
    public static final String v = "ilrd_session_store";
    public static final String w = "ilrd_events_store";

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String url;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i persistentHttpRequest;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long sessionExp;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int maxBatchSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final long uploadInterval;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final long sessionMaxLength;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final I timeProvider;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final InterfaceC5128d advertisingIdService;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String pubId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final String appId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final w dataStoreService;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final com.moloco.sdk.internal.ilrd.d sessionInactiveScheduler;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final com.moloco.sdk.internal.ilrd.d sessionMaxLengthScheduler;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final com.moloco.sdk.internal.ilrd.d scheduledUploadScheduler;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Mutex mutex;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public com.moloco.sdk.internal.ilrd.a session;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final List<IlrdRequest.ImpressionLevelRevenue> events;

    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$1", f = "IlrdEventsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8674a;
        public final /* synthetic */ Lifecycle b;
        public final /* synthetic */ IlrdEventsRepository c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Lifecycle lifecycle, IlrdEventsRepository ilrdEventsRepository, Continuation<? super a> continuation) {
            super(2, continuation);
            this.b = lifecycle;
            this.c = ilrdEventsRepository;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f8674a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.b.addObserver(this.c);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$2", f = "IlrdEventsRepository.kt", i = {0, 1}, l = {499, 119}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8675a;
        public Object b;
        public int c;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IlrdEventsRepository.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            IlrdEventsRepository ilrdEventsRepository;
            Mutex mutex2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.c;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutex = IlrdEventsRepository.this.mutex;
                    ilrdEventsRepository = IlrdEventsRepository.this;
                    this.f8675a = mutex;
                    this.b = ilrdEventsRepository;
                    this.c = 1;
                    if (mutex.lock(null, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) this.f8675a;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Unit unit = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return unit;
                    } catch (Throwable th) {
                        Mutex mutex3 = mutex2;
                        th = th;
                        mutex = mutex3;
                        mutex.unlock(null);
                        throw th;
                    }
                }
                ilrdEventsRepository = (IlrdEventsRepository) this.b;
                Mutex mutex4 = (Mutex) this.f8675a;
                ResultKt.throwOnFailure(obj);
                mutex = mutex4;
                this.f8675a = mutex;
                this.b = null;
                this.c = 2;
                if (ilrdEventsRepository.a(this) != coroutine_suspended) {
                    mutex2 = mutex;
                    Unit unit2 = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return unit2;
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.IlrdEventsRepository$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void a() {
        }

        public static /* synthetic */ void b() {
        }

        public Companion() {
        }

        public final byte[] a(byte[] bArr) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(bArr);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(gZIPOutputStream, null);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    Intrinsics.checkNotNullExpressionValue(byteArray, "use(...)");
                    return byteArray;
                } finally {
                }
            } finally {
            }
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$onEvent$1", f = "IlrdEventsRepository.kt", i = {0, 0, 1, 1, 2, 2}, l = {499, 251, 259, 267}, m = "invokeSuspend", n = {"shouldSend", "$this$withLock_u24default$iv", "shouldSend", "$this$withLock_u24default$iv", "shouldSend", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8676a;
        public Object b;
        public Object c;
        public Object d;
        public int e;
        public final /* synthetic */ c.a g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c.a aVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.g = aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IlrdEventsRepository.this.new d(this.g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x013a, code lost:
        
            if (r0.b(r20) == r2) goto L49;
         */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00ef A[Catch: all -> 0x004e, TryCatch #2 {all -> 0x004e, blocks: (B:17:0x004a, B:33:0x00b2, B:35:0x00ef, B:37:0x00f5), top: B:61:0x004a }] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00f4  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0118  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0121 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0032, B:41:0x011b, B:43:0x0121, B:44:0x0123), top: B:59:0x0032 }] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x012c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Ref.BooleanRef booleanRef;
            IlrdEventsRepository ilrdEventsRepository;
            Mutex mutex;
            c.a aVar;
            Mutex mutex2;
            IlrdEventsRepository ilrdEventsRepository2;
            Ref.BooleanRef booleanRef2;
            Mutex mutex3;
            IlrdEventsRepository ilrdEventsRepository3;
            Ref.BooleanRef booleanRef3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.e;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    booleanRef = new Ref.BooleanRef();
                    Mutex mutex4 = IlrdEventsRepository.this.mutex;
                    ilrdEventsRepository = IlrdEventsRepository.this;
                    c.a aVar2 = this.g;
                    this.f8676a = booleanRef;
                    this.b = mutex4;
                    this.c = ilrdEventsRepository;
                    this.d = aVar2;
                    this.e = 1;
                    if (mutex4.lock(null, this) != coroutine_suspended) {
                        mutex = mutex4;
                        aVar = aVar2;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        ilrdEventsRepository3 = (IlrdEventsRepository) this.c;
                        mutex3 = (Mutex) this.b;
                        booleanRef3 = (Ref.BooleanRef) this.f8676a;
                        try {
                            ResultKt.throwOnFailure(obj);
                            if (ilrdEventsRepository3.h()) {
                                booleanRef3.element = true;
                            }
                            Unit unit = Unit.INSTANCE;
                            mutex3.unlock(null);
                            if (booleanRef3.element) {
                                IlrdEventsRepository ilrdEventsRepository4 = IlrdEventsRepository.this;
                                this.f8676a = null;
                                this.b = null;
                                this.c = null;
                                this.e = 4;
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            mutex3.unlock(null);
                            throw th;
                        }
                    }
                    aVar = (c.a) this.d;
                    ilrdEventsRepository2 = (IlrdEventsRepository) this.c;
                    mutex2 = (Mutex) this.b;
                    booleanRef2 = (Ref.BooleanRef) this.f8676a;
                    try {
                        ResultKt.throwOnFailure(obj);
                        IlrdRequest.ImpressionLevelRevenue impressionLevelRevenueA = ilrdEventsRepository2.a(aVar);
                        List<IlrdRequest.ImpressionLevelRevenue> listB = ilrdEventsRepository2.b();
                        Intrinsics.checkNotNull(impressionLevelRevenueA);
                        listB.add(impressionLevelRevenueA);
                        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                        StringBuilder sbAppend = new StringBuilder("Event id ").append(impressionLevelRevenueA.getEventId()).append(" added. Count: ").append(ilrdEventsRepository2.b().size()).append(", current events in session: ");
                        com.moloco.sdk.internal.ilrd.a session = ilrdEventsRepository2.getSession();
                        MolocoLogger.info$default(molocoLogger, IlrdEventsRepository.u, sbAppend.append(session == null ? session.b() : null).toString(), null, false, 12, null);
                        this.f8676a = booleanRef2;
                        this.b = mutex2;
                        this.c = ilrdEventsRepository2;
                        this.d = null;
                        this.e = 3;
                        if (ilrdEventsRepository2.c(this) != coroutine_suspended) {
                            ilrdEventsRepository3 = ilrdEventsRepository2;
                            mutex3 = mutex2;
                            booleanRef3 = booleanRef2;
                            if (ilrdEventsRepository3.h()) {
                            }
                            Unit unit2 = Unit.INSTANCE;
                            mutex3.unlock(null);
                            if (booleanRef3.element) {
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex3 = mutex2;
                        mutex3.unlock(null);
                        throw th;
                    }
                }
                aVar = (c.a) this.d;
                ilrdEventsRepository = (IlrdEventsRepository) this.c;
                mutex = (Mutex) this.b;
                booleanRef = (Ref.BooleanRef) this.f8676a;
                ResultKt.throwOnFailure(obj);
                ilrdEventsRepository.a();
                ilrdEventsRepository.j();
                com.moloco.sdk.internal.ilrd.a session2 = ilrdEventsRepository.getSession();
                if (session2 != null) {
                    session2.a(aVar);
                }
                this.f8676a = booleanRef;
                this.b = mutex;
                this.c = ilrdEventsRepository;
                this.d = aVar;
                this.e = 2;
                if (ilrdEventsRepository.d(this) != coroutine_suspended) {
                    ilrdEventsRepository2 = ilrdEventsRepository;
                    mutex2 = mutex;
                    booleanRef2 = booleanRef;
                    IlrdRequest.ImpressionLevelRevenue impressionLevelRevenueA2 = ilrdEventsRepository2.a(aVar);
                    List<IlrdRequest.ImpressionLevelRevenue> listB2 = ilrdEventsRepository2.b();
                    Intrinsics.checkNotNull(impressionLevelRevenueA2);
                    listB2.add(impressionLevelRevenueA2);
                    MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                    StringBuilder sbAppend2 = new StringBuilder("Event id ").append(impressionLevelRevenueA2.getEventId()).append(" added. Count: ").append(ilrdEventsRepository2.b().size()).append(", current events in session: ");
                    com.moloco.sdk.internal.ilrd.a session3 = ilrdEventsRepository2.getSession();
                    MolocoLogger.info$default(molocoLogger2, IlrdEventsRepository.u, sbAppend2.append(session3 == null ? session3.b() : null).toString(), null, false, 12, null);
                    this.f8676a = booleanRef2;
                    this.b = mutex2;
                    this.c = ilrdEventsRepository2;
                    this.d = null;
                    this.e = 3;
                    if (ilrdEventsRepository2.c(this) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                th = th3;
                mutex2 = mutex;
                mutex3 = mutex2;
                mutex3.unlock(null);
                throw th;
            }
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository", f = "IlrdEventsRepository.kt", i = {0, 1, 1, 2, 5, 5, 6}, l = {148, 150, 153, 166, 176, 194, 205, LossReason.LOSS_REASON_CREATIVE_FILTERED_CREATIVE_ATTRIBUTE_EXCLUSIONS_VALUE}, m = "restoreSavedSession", n = {"this", "this", "existingSession", "this", "this", "restoredSession", "this"}, s = {"L$0", "L$0", "L$1", "L$0", "L$0", "L$1", "L$0"})
    public static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8677a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return IlrdEventsRepository.this.a(this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$restoreSavedSession$restoredSession$1", f = "IlrdEventsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.internal.ilrd.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8678a;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Continuation<? super f> continuation) {
            super(2, continuation);
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.internal.ilrd.a> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IlrdEventsRepository.this.new f(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f8678a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new com.moloco.sdk.internal.ilrd.a(IlrdEventsRepository.this.timeProvider, this.c);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$scheduleInactiveSessionExpiry$1", f = "IlrdEventsRepository.kt", i = {}, l = {358}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8679a;

        public g(Continuation<? super g> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((g) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return IlrdEventsRepository.this.new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8679a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.internal.ilrd.a session = IlrdEventsRepository.this.getSession();
                if (session != null) {
                    session.a();
                }
                IlrdEventsRepository ilrdEventsRepository = IlrdEventsRepository.this;
                this.f8679a = 1;
                if (ilrdEventsRepository.b(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$scheduleMaxSessionLength$1", f = "IlrdEventsRepository.kt", i = {}, l = {377}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8680a;

        public h(Continuation<? super h> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((h) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return IlrdEventsRepository.this.new h(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8680a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.internal.ilrd.a session = IlrdEventsRepository.this.getSession();
                if (session != null) {
                    session.a();
                }
                IlrdEventsRepository ilrdEventsRepository = IlrdEventsRepository.this;
                this.f8680a = 1;
                if (ilrdEventsRepository.b(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$scheduleUploadIntervalScheduler$1", f = "IlrdEventsRepository.kt", i = {}, l = {392}, m = "invokeSuspend", n = {}, s = {})
    public static final class i extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8681a;

        public i(Continuation<? super i> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((i) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return IlrdEventsRepository.this.new i(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8681a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IlrdEventsRepository ilrdEventsRepository = IlrdEventsRepository.this;
                this.f8681a = 1;
                if (ilrdEventsRepository.b(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$sendEvents$1", f = "IlrdEventsRepository.kt", i = {}, l = {TTAdConstant.LANDING_PAGE_TYPE_CODE}, m = "invokeSuspend", n = {}, s = {})
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8682a;

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IlrdEventsRepository.this.new j(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8682a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IlrdEventsRepository ilrdEventsRepository = IlrdEventsRepository.this;
                this.f8682a = 1;
                if (ilrdEventsRepository.b(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository", f = "IlrdEventsRepository.kt", i = {0, 0, 1, 1, 1}, l = {499, 437}, m = "sendEventsSuspending", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "compressed"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class k extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8683a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return IlrdEventsRepository.this.b(this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$storeEventsToPersistentStorage$2", f = "IlrdEventsRepository.kt", i = {}, l = {448, 455}, m = "invokeSuspend", n = {}, s = {})
    public static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8684a;

        public l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IlrdEventsRepository.this.new l(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
        
            if (r5.a(com.moloco.sdk.internal.ilrd.IlrdEventsRepository.w, r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
        
            if (r2.a(com.moloco.sdk.internal.ilrd.IlrdEventsRepository.w, r5, r4) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8684a;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (IlrdEventsRepository.this.b().isEmpty()) {
                w wVar = IlrdEventsRepository.this.dataStoreService;
                this.f8684a = 1;
            } else {
                String strEncodeToString = Base64.encodeToString(IlrdRequest.ImpressionRevenueRequest.newBuilder().addAllEvents(IlrdEventsRepository.this.b()).build().toByteArray(), 2);
                w wVar2 = IlrdEventsRepository.this.dataStoreService;
                this.f8684a = 2;
            }
            return coroutine_suspended;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$storeSessionToPersistentStorage$2", f = "IlrdEventsRepository.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
    public static final class m extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8685a;
        public final /* synthetic */ com.moloco.sdk.internal.ilrd.a b;
        public final /* synthetic */ IlrdEventsRepository c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(com.moloco.sdk.internal.ilrd.a aVar, IlrdEventsRepository ilrdEventsRepository, Continuation<? super m> continuation) {
            super(2, continuation);
            this.b = aVar;
            this.c = ilrdEventsRepository;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8685a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strF = this.b.f();
                MolocoLogger.info$default(MolocoLogger.INSTANCE, IlrdEventsRepository.u, "Storing current session: " + strF, null, false, 12, null);
                w wVar = this.c.dataStoreService;
                this.f8685a = 1;
                if (wVar.a(IlrdEventsRepository.v, strF, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ IlrdEventsRepository(CoroutineScope coroutineScope, String str, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i iVar, long j2, int i2, long j3, long j4, I i3, Lifecycle lifecycle, InterfaceC5128d interfaceC5128d, String str2, String str3, w wVar, com.moloco.sdk.internal.ilrd.d dVar, com.moloco.sdk.internal.ilrd.d dVar2, com.moloco.sdk.internal.ilrd.d dVar3, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, str, iVar, j2, i2, j3, j4, i3, lifecycle, interfaceC5128d, str2, str3, wVar, dVar, dVar2, dVar3);
    }

    public static /* synthetic */ void c() {
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final com.moloco.sdk.internal.ilrd.a getSession() {
        return this.session;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final com.moloco.sdk.internal.ilrd.d getSessionInactiveScheduler() {
        return this.sessionInactiveScheduler;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final com.moloco.sdk.internal.ilrd.d getSessionMaxLengthScheduler() {
        return this.sessionMaxLengthScheduler;
    }

    public final boolean h() {
        boolean z = this.events.size() >= this.maxBatchSize;
        if (z) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, u, "batch size reached", null, false, 12, null);
        }
        return z;
    }

    public final synchronized void i() {
        a();
        j();
    }

    public final void j() {
        this.sessionInactiveScheduler.a(this.sessionExp, new g(null));
    }

    public final void k() {
        this.scheduledUploadScheduler.a(this.uploadInterval, new i(null));
    }

    public final void l() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new j(null), 3, null);
    }

    public final void m() {
        com.moloco.sdk.internal.ilrd.a aVar = new com.moloco.sdk.internal.ilrd.a(this.timeProvider, null, 2, null);
        this.session = aVar;
        a(this.sessionMaxLength);
        k();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, u, "New session started: sessionId=" + aVar.c() + ", maxBatch=" + this.maxBatchSize + ", uploadInterval=" + ((Object) Duration.m16431toStringimpl(this.uploadInterval)) + ", sessionExp=" + ((Object) Duration.m16431toStringimpl(this.sessionExp)) + ", maxLength=" + ((Object) Duration.m16431toStringimpl(this.sessionMaxLength)), null, false, 12, null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, u, "onPause called, sending events", null, false, 12, null);
        l();
    }

    public IlrdEventsRepository(CoroutineScope scope, String url, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i persistentHttpRequest, long j2, int i2, long j3, long j4, I timeProvider, Lifecycle processLifeycle, InterfaceC5128d advertisingIdService, String pubId, String appId, w dataStoreService, com.moloco.sdk.internal.ilrd.d sessionInactiveScheduler, com.moloco.sdk.internal.ilrd.d sessionMaxLengthScheduler, com.moloco.sdk.internal.ilrd.d scheduledUploadScheduler) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(persistentHttpRequest, "persistentHttpRequest");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(processLifeycle, "processLifeycle");
        Intrinsics.checkNotNullParameter(advertisingIdService, "advertisingIdService");
        Intrinsics.checkNotNullParameter(pubId, "pubId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(dataStoreService, "dataStoreService");
        Intrinsics.checkNotNullParameter(sessionInactiveScheduler, "sessionInactiveScheduler");
        Intrinsics.checkNotNullParameter(sessionMaxLengthScheduler, "sessionMaxLengthScheduler");
        Intrinsics.checkNotNullParameter(scheduledUploadScheduler, "scheduledUploadScheduler");
        this.scope = scope;
        this.url = url;
        this.persistentHttpRequest = persistentHttpRequest;
        this.sessionExp = j2;
        this.maxBatchSize = i2;
        this.uploadInterval = j3;
        this.sessionMaxLength = j4;
        this.timeProvider = timeProvider;
        this.advertisingIdService = advertisingIdService;
        this.pubId = pubId;
        this.appId = appId;
        this.dataStoreService = dataStoreService;
        this.sessionInactiveScheduler = sessionInactiveScheduler;
        this.sessionMaxLengthScheduler = sessionMaxLengthScheduler;
        this.scheduledUploadScheduler = scheduledUploadScheduler;
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this.events = new ArrayList();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, u, "ILRD repository initialized - url=" + url + ", uploadInterval=" + ((Object) Duration.m16431toStringimpl(j3)) + ", maxBatchSize=" + i2 + ", sessionExpiry=" + ((Object) Duration.m16431toStringimpl(j2)) + ", maxSessionLength=" + ((Object) Duration.m16431toStringimpl(j4)), null, false, 12, null);
        BuildersKt__Builders_commonKt.launch$default(scope, com.moloco.sdk.internal.scheduling.b.a().getMainImmediate(), null, new a(processLifeycle, this, null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new b(null), 3, null);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final com.moloco.sdk.internal.ilrd.d getScheduledUploadScheduler() {
        return this.scheduledUploadScheduler;
    }

    public final List<IlrdRequest.ImpressionLevelRevenue> b() {
        return this.events;
    }

    public final Object d(Continuation<? super Unit> continuation) {
        Object objWithContext;
        com.moloco.sdk.internal.ilrd.a aVar = this.session;
        return (aVar != null && (objWithContext = BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getDefault(), new m(aVar, this, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0125, code lost:
    
        if (r0.a(com.moloco.sdk.internal.ilrd.IlrdEventsRepository.w, r2) == r3) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x015a, code lost:
    
        if (r0.a(com.moloco.sdk.internal.ilrd.IlrdEventsRepository.w, r2) == r3) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x027c, code lost:
    
        if (r0.a(com.moloco.sdk.internal.ilrd.IlrdEventsRepository.w, r2) == r3) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x029a, code lost:
    
        if (r0.a(com.moloco.sdk.internal.ilrd.IlrdEventsRepository.w, r2) != r3) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e3 A[PHI: r0 r4
      0x00e3: PHI (r0v15 java.lang.Object) = (r0v13 java.lang.Object), (r0v1 java.lang.Object) binds: [B:36:0x00df, B:21:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r4v11 com.moloco.sdk.internal.ilrd.IlrdEventsRepository) = (r4v7 com.moloco.sdk.internal.ilrd.IlrdEventsRepository), (r4v15 com.moloco.sdk.internal.ilrd.IlrdEventsRepository) binds: [B:36:0x00df, B:21:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.moloco.sdk.internal.ilrd.IlrdEventsRepository, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Continuation<? super Unit> continuation) {
        e eVar;
        IlrdEventsRepository ilrdEventsRepository;
        String str;
        long duration;
        com.moloco.sdk.internal.ilrd.a aVar;
        String str2;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.e = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        Object objD = eVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r4 = eVar.e;
        try {
        } catch (Exception e2) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, u, "Failed to restore persisted ILRD events", e2, false, 8, null);
            w wVar = r4.dataStoreService;
            eVar.f8677a = null;
            eVar.b = null;
            eVar.e = 8;
        }
        switch (r4) {
            case 0:
                ResultKt.throwOnFailure(objD);
                w wVar2 = this.dataStoreService;
                eVar.f8677a = this;
                eVar.e = 1;
                objD = wVar2.d(v, eVar);
                if (objD != coroutine_suspended) {
                    ilrdEventsRepository = this;
                    str = (String) objD;
                    if (str != null) {
                        return Unit.INSTANCE;
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, u, "Existing session found: " + str, null, false, 12, null);
                    w wVar3 = ilrdEventsRepository.dataStoreService;
                    eVar.f8677a = ilrdEventsRepository;
                    eVar.b = str;
                    eVar.e = 2;
                    if (wVar3.a(v, eVar) != coroutine_suspended) {
                        CoroutineContext coroutineContext = com.moloco.sdk.internal.scheduling.b.a().getDefault();
                        f fVar = ilrdEventsRepository.new f(str, null);
                        eVar.f8677a = ilrdEventsRepository;
                        eVar.b = null;
                        eVar.e = 3;
                        objD = BuildersKt.withContext(coroutineContext, fVar, eVar);
                        if (objD != coroutine_suspended) {
                            com.moloco.sdk.internal.ilrd.a aVar2 = (com.moloco.sdk.internal.ilrd.a) objD;
                            long jA = ilrdEventsRepository.timeProvider.a();
                            Duration.Companion companion = Duration.INSTANCE;
                            long jD = jA - aVar2.d();
                            DurationUnit durationUnit = DurationUnit.MILLISECONDS;
                            duration = DurationKt.toDuration(jD, durationUnit);
                            long jI = aVar2.b().i();
                            if (Duration.m16390compareToLRDsOJo(duration, ilrdEventsRepository.sessionMaxLength) <= 0) {
                                MolocoLogger.info$default(MolocoLogger.INSTANCE, u, "Discarding restored session - exceeded maximum length.", null, false, 12, null);
                                w wVar4 = ilrdEventsRepository.dataStoreService;
                                eVar.f8677a = null;
                                eVar.e = 4;
                            } else if (jI > 0 && jA - jI > Duration.m16402getInWholeMillisecondsimpl(ilrdEventsRepository.sessionExp)) {
                                MolocoLogger.info$default(MolocoLogger.INSTANCE, u, "Discarding restored session - exceeded inactivity timeout", null, false, 12, null);
                                w wVar5 = ilrdEventsRepository.dataStoreService;
                                eVar.f8677a = null;
                                eVar.e = 5;
                            } else {
                                MolocoLogger.info$default(MolocoLogger.INSTANCE, u, "ILRD session restored successfully - sessionId=" + aVar2.c() + ", age=" + ((Object) Duration.m16431toStringimpl(DurationKt.toDuration(jA - aVar2.d(), durationUnit))) + ", impressions=" + aVar2.b(), null, false, 12, null);
                                ilrdEventsRepository.session = aVar2;
                                ilrdEventsRepository.k();
                                ilrdEventsRepository.a(Duration.m16419minusLRDsOJo(ilrdEventsRepository.sessionMaxLength, duration));
                                w wVar6 = ilrdEventsRepository.dataStoreService;
                                eVar.f8677a = ilrdEventsRepository;
                                eVar.b = aVar2;
                                eVar.e = 6;
                                Object objD2 = wVar6.d(w, eVar);
                                if (objD2 != coroutine_suspended) {
                                    aVar = aVar2;
                                    objD = objD2;
                                    str2 = (String) objD;
                                    if (str2 != null) {
                                        List<IlrdRequest.ImpressionLevelRevenue> eventsList = IlrdRequest.ImpressionRevenueRequest.parseFrom(Base64.decode(str2, 0)).getEventsList();
                                        Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
                                        ArrayList arrayList = new ArrayList();
                                        for (Object obj : eventsList) {
                                            if (Intrinsics.areEqual(((IlrdRequest.ImpressionLevelRevenue) obj).getSessionId(), aVar.c())) {
                                                arrayList.add(obj);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            ilrdEventsRepository.events.addAll(arrayList);
                                            MolocoLogger.info$default(MolocoLogger.INSTANCE, u, "Restored " + arrayList.size() + " pending ILRD events for sessionId=" + aVar.c(), null, false, 12, null);
                                        } else {
                                            MolocoLogger.info$default(MolocoLogger.INSTANCE, u, "No pending ILRD events matched restored sessionId=" + aVar.c() + "; clearing persisted events", null, false, 12, null);
                                            w wVar7 = ilrdEventsRepository.dataStoreService;
                                            eVar.f8677a = ilrdEventsRepository;
                                            eVar.b = null;
                                            eVar.e = 7;
                                        }
                                        break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 1:
                ilrdEventsRepository = (IlrdEventsRepository) eVar.f8677a;
                ResultKt.throwOnFailure(objD);
                str = (String) objD;
                if (str != null) {
                }
                break;
            case 2:
                String str3 = (String) eVar.b;
                IlrdEventsRepository ilrdEventsRepository2 = (IlrdEventsRepository) eVar.f8677a;
                ResultKt.throwOnFailure(objD);
                str = str3;
                ilrdEventsRepository = ilrdEventsRepository2;
                CoroutineContext coroutineContext2 = com.moloco.sdk.internal.scheduling.b.a().getDefault();
                f fVar2 = ilrdEventsRepository.new f(str, null);
                eVar.f8677a = ilrdEventsRepository;
                eVar.b = null;
                eVar.e = 3;
                objD = BuildersKt.withContext(coroutineContext2, fVar2, eVar);
                if (objD != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 3:
                ilrdEventsRepository = (IlrdEventsRepository) eVar.f8677a;
                ResultKt.throwOnFailure(objD);
                com.moloco.sdk.internal.ilrd.a aVar22 = (com.moloco.sdk.internal.ilrd.a) objD;
                long jA2 = ilrdEventsRepository.timeProvider.a();
                Duration.Companion companion2 = Duration.INSTANCE;
                long jD2 = jA2 - aVar22.d();
                DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
                duration = DurationKt.toDuration(jD2, durationUnit2);
                long jI2 = aVar22.b().i();
                if (Duration.m16390compareToLRDsOJo(duration, ilrdEventsRepository.sessionMaxLength) <= 0) {
                }
                return coroutine_suspended;
            case 4:
                ResultKt.throwOnFailure(objD);
                return Unit.INSTANCE;
            case 5:
                ResultKt.throwOnFailure(objD);
                return Unit.INSTANCE;
            case 6:
                com.moloco.sdk.internal.ilrd.a aVar3 = (com.moloco.sdk.internal.ilrd.a) eVar.b;
                IlrdEventsRepository ilrdEventsRepository3 = (IlrdEventsRepository) eVar.f8677a;
                ResultKt.throwOnFailure(objD);
                aVar = aVar3;
                ilrdEventsRepository = ilrdEventsRepository3;
                str2 = (String) objD;
                if (str2 != null) {
                }
                return Unit.INSTANCE;
            case 7:
                ResultKt.throwOnFailure(objD);
                return Unit.INSTANCE;
            case 8:
                ResultKt.throwOnFailure(objD);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void b(c.a ilrdData) {
        Intrinsics.checkNotNullParameter(ilrdData, "ilrdData");
        BuildersKt.launch(this.scope, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new d(ilrdData, null));
    }

    public final Object c(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getDefault(), new l(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public /* synthetic */ IlrdEventsRepository(CoroutineScope coroutineScope, String str, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i iVar, long j2, int i2, long j3, long j4, I i3, Lifecycle lifecycle, InterfaceC5128d interfaceC5128d, String str2, String str3, w wVar, com.moloco.sdk.internal.ilrd.d dVar, com.moloco.sdk.internal.ilrd.d dVar2, com.moloco.sdk.internal.ilrd.d dVar3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, str, iVar, j2, i2, j3, j4, i3, lifecycle, interfaceC5128d, str2, str3, wVar, (i4 & 8192) != 0 ? new com.moloco.sdk.internal.ilrd.d(coroutineScope, i3, "SessionInactiveScheduler") : dVar, (i4 & 16384) != 0 ? new com.moloco.sdk.internal.ilrd.d(coroutineScope, i3, "SessionMaxLengthScheduler") : dVar2, (i4 & 32768) != 0 ? new com.moloco.sdk.internal.ilrd.d(coroutineScope, i3, "UploadIntervalScheduler") : dVar3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Continuation<? super Unit> continuation) throws Throwable {
        k kVar;
        Mutex mutex;
        IlrdEventsRepository ilrdEventsRepository;
        Mutex mutex2;
        byte[] bArrA;
        IlrdEventsRepository ilrdEventsRepository2;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i2 = kVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kVar.f = i2 - Integer.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        }
        Object obj = kVar.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = kVar.f;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                k();
                mutex = this.mutex;
                kVar.f8683a = this;
                kVar.b = mutex;
                kVar.f = 1;
                if (mutex.lock(null, kVar) != coroutine_suspended) {
                    ilrdEventsRepository = this;
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bArrA = (byte[]) kVar.c;
                mutex2 = (Mutex) kVar.b;
                ilrdEventsRepository2 = (IlrdEventsRepository) kVar.f8683a;
                try {
                    ResultKt.throwOnFailure(obj);
                    mutex2.unlock(null);
                    if (bArrA != null) {
                        ilrdEventsRepository2.persistentHttpRequest.a(ilrdEventsRepository2.url, bArrA, ContentType.Application.INSTANCE.getProtoBuf(), "gzip");
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    mutex2.unlock(null);
                    throw th2;
                }
            }
            Mutex mutex3 = (Mutex) kVar.b;
            ilrdEventsRepository = (IlrdEventsRepository) kVar.f8683a;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            if (ilrdEventsRepository.events.isEmpty()) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, u, "Request for sendEvent came, but event list is empty. Returning", null, false, 12, null);
                mutex2 = mutex;
                ilrdEventsRepository2 = ilrdEventsRepository;
                bArrA = null;
            } else {
                IlrdRequest.ImpressionRevenueRequest.Builder builderNewBuilder = IlrdRequest.ImpressionRevenueRequest.newBuilder();
                builderNewBuilder.setOs("Android");
                builderNewBuilder.setPublisherId(ilrdEventsRepository.pubId);
                builderNewBuilder.setPublisherAppId(ilrdEventsRepository.appId);
                AbstractC5127c abstractC5127cA = ilrdEventsRepository.advertisingIdService.a();
                AbstractC5127c.a aVar = abstractC5127cA instanceof AbstractC5127c.a ? (AbstractC5127c.a) abstractC5127cA : null;
                if (aVar != null) {
                    builderNewBuilder.setDeviceId(aVar.b());
                }
                builderNewBuilder.addAllEvents(ilrdEventsRepository.events);
                IlrdRequest.ImpressionRevenueRequest impressionRevenueRequestBuild = builderNewBuilder.build();
                MolocoLogger.info$default(MolocoLogger.INSTANCE, u, "Ilrd request created now sending it with " + impressionRevenueRequestBuild.getEventsList().size() + " events", null, false, 12, null);
                Companion companion = INSTANCE;
                byte[] byteArray = impressionRevenueRequestBuild.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                bArrA = companion.a(byteArray);
                ilrdEventsRepository.events.clear();
                w wVar = ilrdEventsRepository.dataStoreService;
                kVar.f8683a = ilrdEventsRepository;
                kVar.b = mutex;
                kVar.c = bArrA;
                kVar.f = 2;
                if (wVar.a(w, kVar) != coroutine_suspended) {
                    mutex2 = mutex;
                    ilrdEventsRepository2 = ilrdEventsRepository;
                }
                return coroutine_suspended;
            }
            mutex2.unlock(null);
            if (bArrA != null) {
            }
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            Throwable th22 = th;
            mutex2.unlock(null);
            throw th22;
        }
    }

    public final IlrdRequest.ImpressionLevelRevenue a(c.a ilrdData) {
        IlrdRequest.ImpressionLevelRevenue.Builder eventId = IlrdRequest.ImpressionLevelRevenue.newBuilder().setEventId(UUID.randomUUID().toString());
        com.moloco.sdk.internal.ilrd.a aVar = this.session;
        if (aVar != null) {
            eventId.setSessionId(aVar.c());
            Duration.Companion companion = Duration.INSTANCE;
            MolocoLogger.info$default(MolocoLogger.INSTANCE, u, "Event created: sessionId=" + aVar.c() + ", sessionAge=" + ((Object) Duration.m16431toStringimpl(DurationKt.toDuration(this.timeProvider.a() - aVar.d(), DurationUnit.MILLISECONDS))), null, false, 12, null);
        }
        if (ilrdData instanceof c.a.b) {
            eventId.setMax(((c.a.b) ilrdData).b());
        } else {
            if (!(ilrdData instanceof c.a.C1503a)) {
                throw new NoWhenBranchMatchedException();
            }
            eventId.setLevelplay(((c.a.C1503a) ilrdData).b());
        }
        return eventId.build();
    }

    public final void a() {
        com.moloco.sdk.internal.ilrd.a aVar = this.session;
        if (aVar != null && !aVar.e()) {
            Duration.Companion companion = Duration.INSTANCE;
            MolocoLogger.info$default(MolocoLogger.INSTANCE, u, "Session validation - age: " + ((Object) Duration.m16431toStringimpl(DurationKt.toDuration(this.timeProvider.a() - aVar.d(), DurationUnit.MILLISECONDS))) + ", limit: " + ((Object) Duration.m16431toStringimpl(this.sessionMaxLength)), null, false, 12, null);
            return;
        }
        m();
    }

    public final void a(long duration) {
        this.sessionMaxLengthScheduler.a(duration, new h(null));
    }
}

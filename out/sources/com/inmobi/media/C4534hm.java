package com.inmobi.media;

import io.ktor.sse.ServerSentEventKt;
import java.util.Map;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.hm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4534hm extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f6477a;
    public Mutex b;
    public int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Map e;
    public final /* synthetic */ EnumC4704nm f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4534hm(String str, Map map, EnumC4704nm enumC4704nm, Continuation continuation) {
        super(2, continuation);
        this.d = str;
        this.e = map;
        this.f = enumC4704nm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4534hm(this.d, this.e, this.f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4534hm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0176, code lost:
    
        if (r13.a(r1, r12) == r3) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v9, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int iA;
        String str;
        C4817rm c4817rm;
        Mutex mutex;
        ?? r0 = "toString(...)";
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.c;
        try {
            try {
            } catch (Throwable th) {
                r0.unlock(null);
                throw th;
            }
        } catch (Exception e) {
            C4589jm c4589jm = C4589jm.f6516a;
            String str2 = "Error in submitting telemetry event : (" + e.getMessage() + ")";
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            C4589jm c4589jm2 = C4589jm.f6516a;
            String str3 = "Telemetry event submitting: " + this.d + ServerSentEventKt.SPACE + this.e + ", evenType: " + this.f;
            if (C4589jm.h == null) {
                return Unit.INSTANCE;
            }
            if (C4589jm.a(this.d, this.e, this.f)) {
                String str4 = "skipping Event " + this.d;
                return Unit.INSTANCE;
            }
            C4956wm c4956wm = C4589jm.h;
            if (c4956wm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTelemetryValidator");
                c4956wm = null;
            }
            EnumC4704nm telemetryEventType = this.f;
            String eventType = this.d;
            c4956wm.getClass();
            Intrinsics.checkNotNullParameter(telemetryEventType, "telemetryEventType");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            int iOrdinal = telemetryEventType.ordinal();
            if (iOrdinal == 0) {
                iA = c4956wm.b.a(eventType);
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                iA = c4956wm.c.a(eventType);
            }
            if (iA != 0) {
                if (iA != 1) {
                    return Unit.INSTANCE;
                }
                if (this.e.get("samplingRate") == null) {
                    this.e.put("samplingRate", Boxing.boxInt(100));
                }
            } else if (this.e.get("samplingRate") == null) {
                this.e.put("samplingRate", Boxing.boxInt(MathKt.roundToInt((((double) 1) - C4589jm.b().getSamplingFactor()) * ((double) 100))));
            }
            String str5 = this.d;
            int iOrdinal2 = this.f.ordinal();
            if (iOrdinal2 == 0) {
                str = "sdk";
            } else {
                if (iOrdinal2 != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "template";
            }
            C4817rm c4817rm2 = new C4817rm(str5, null, str);
            this.e.put("eventType", c4817rm2.f5858a);
            Map map = this.e;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            map.put("eventId", string);
            this.e.put("isTemplateEvent", Boxing.boxBoolean(this.f == EnumC4704nm.b));
            Map map2 = this.e;
            Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            String payload = new JSONObject(map2).toString();
            Intrinsics.checkNotNullExpressionValue(payload, "toString(...)");
            Intrinsics.checkNotNullParameter(payload, "payload");
            c4817rm2.b = payload;
            Mutex mutex2 = C4589jm.b;
            this.f6477a = c4817rm2;
            this.b = mutex2;
            this.c = 1;
            if (mutex2.lock(null, this) != coroutine_suspended) {
                c4817rm = c4817rm2;
                mutex = mutex2;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex3 = (Mutex) this.f6477a;
            ResultKt.throwOnFailure(obj);
            r0 = mutex3;
            C4589jm.f6516a.a();
            Unit unit = Unit.INSTANCE;
            r0.unlock(null);
            return Unit.INSTANCE;
        }
        Mutex mutex4 = this.b;
        c4817rm = (C4817rm) this.f6477a;
        ResultKt.throwOnFailure(obj);
        mutex = mutex4;
        C4589jm c4589jm3 = C4589jm.f6516a;
        this.f6477a = mutex;
        this.b = null;
        this.c = 2;
        r0 = mutex;
    }
}

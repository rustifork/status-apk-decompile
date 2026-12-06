package com.inmobi.media;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.qb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4778qb extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4890ub f6656a;
    public final /* synthetic */ EnumC4423dp b;
    public final /* synthetic */ JSONObject c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4778qb(C4890ub c4890ub, EnumC4423dp enumC4423dp, JSONObject jSONObject, Continuation continuation) {
        super(2, continuation);
        this.f6656a = c4890ub;
        this.b = enumC4423dp;
        this.c = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4778qb(this.f6656a, this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4778qb) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c8  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Ej ej = this.f6656a.f6748a;
        EnumC4423dp action = this.b;
        JSONObject jSONObject = this.c;
        ej.getClass();
        Intrinsics.checkNotNullParameter(action, "action");
        C4351b9 c4351b9 = ej.a1;
        if (c4351b9 != null) {
            Intrinsics.checkNotNullParameter(action, "action");
            boolean zB = false;
            switch (action.ordinal()) {
                case 0:
                    zB = c4351b9.b(true);
                    if (zB) {
                        ej.a(V8.l, jSONObject);
                    }
                    break;
                case 1:
                    zB = c4351b9.b(false);
                    if (zB) {
                    }
                    break;
                case 2:
                    Y8[] y8Arr = {Y8.c, Y8.f, Y8.g};
                    G8[] g8Arr = G8.f5889a;
                    if (c4351b9.a(y8Arr, "executeVideoPlayerActions", "play", Y8.e)) {
                        c4351b9.j.e();
                        zB = true;
                    }
                    if (zB) {
                    }
                    break;
                case 3:
                    Y8[] y8Arr2 = {Y8.c, Y8.g, Y8.e};
                    G8[] g8Arr2 = G8.f5889a;
                    if (c4351b9.a(y8Arr2, "executeVideoPlayerActions", CampaignEx.JSON_NATIVE_VIDEO_PAUSE, Y8.f)) {
                        c4351b9.j.d();
                        zB = true;
                    }
                    if (zB) {
                    }
                    break;
                case 4:
                    zB = c4351b9.a(true);
                    if (zB) {
                    }
                    break;
                case 5:
                    zB = c4351b9.a(false);
                    if (zB) {
                    }
                    break;
                case 6:
                    Y8[] y8Arr3 = {Y8.c, Y8.g, Y8.e};
                    G8[] g8Arr3 = G8.f5889a;
                    if (c4351b9.a(y8Arr3, "executeVideoPlayerActions", CampaignEx.JSON_NATIVE_VIDEO_PAUSE, Y8.f)) {
                        c4351b9.j.d();
                        zB = true;
                    }
                    Ag ag = c4351b9.o;
                    if (ag != null) {
                        C4986xp videoEvent = new C4986xp((long) c4351b9.j.b().getTime());
                        Intrinsics.checkNotNullParameter(videoEvent, "videoEvent");
                        Bf bf = ag.e;
                        if (bf != null) {
                            bf.a(videoEvent);
                        }
                    }
                    if (zB) {
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            G8[] g8Arr4 = G8.f5889a;
            B8 obj2 = new B8(jSONObject);
            Intrinsics.checkNotNullParameter(obj2, "obj");
            JSONObject jSONObjectA = AbstractC4635lb.a(obj2, B8.class);
            if (jSONObjectA == null) {
                jSONObjectA = new JSONObject();
            }
            V8 v8 = V8.b;
            ej.a("VideoCommandError", jSONObjectA);
        }
        return Unit.INSTANCE;
    }
}

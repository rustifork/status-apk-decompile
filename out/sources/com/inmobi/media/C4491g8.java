package com.inmobi.media;

import android.os.Looper;
import androidx.media3.exoplayer.ExoPlayer;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: renamed from: com.inmobi.media.g8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4491g8 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6445a;
    public final /* synthetic */ C4803r8 b;
    public final /* synthetic */ ArrayList c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4491g8(C4803r8 c4803r8, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.b = c4803r8;
        this.c = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4491g8(this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4491g8(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C4491g8 c4491g8;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6445a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            C4803r8 c4803r8 = this.b;
            if (!c4803r8.f.get()) {
                c4803r8.f.set(true);
                if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    c4803r8.f6679n.addListener(c4803r8.B);
                } else {
                    BuildersKt__Builders_commonKt.launch$default(c4803r8.c, null, null, new V7(null, c4803r8), 3, null);
                }
            }
            this.b.s = System.currentTimeMillis();
            C4803r8 c4803r82 = this.b;
            ExoPlayer exoPlayer = c4803r82.f6679n;
            ArrayList arrayList = this.c;
            Y9 y9 = c4803r82.b;
            C4543i3 c4543i3 = c4803r82.w;
            boolean isCache = c4803r82.f6678a.getIsCache();
            this.f6445a = 1;
            c4491g8 = this;
            obj = AbstractC4339ap.a(exoPlayer, arrayList, y9, c4543i3, isCache, c4491g8);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            c4491g8 = this;
        }
        c4491g8.b.a((K8) obj);
        return Unit.INSTANCE;
    }
}

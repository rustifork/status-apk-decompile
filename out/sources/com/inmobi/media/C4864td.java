package com.inmobi.media;

import android.content.Context;
import android.media.AudioManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.td, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4864td extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4893ud f6729a;
    public final /* synthetic */ C4947wd b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4864td(C4893ud c4893ud, C4947wd c4947wd, boolean z, Continuation continuation) {
        super(2, continuation);
        this.f6729a = c4893ud;
        this.b = c4947wd;
        this.c = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4864td(this.f6729a, this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4864td) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Context context = this.f6729a.b;
        if (context != null) {
            AudioManager audioManager = null;
            try {
                Object systemService = context.getSystemService("audio");
                if (!(systemService instanceof AudioManager)) {
                    systemService = null;
                }
                audioManager = (AudioManager) systemService;
            } catch (Throwable unused) {
            }
            if (audioManager != null) {
                try {
                    int streamVolume = audioManager.getStreamVolume(3);
                    C4893ud c4893ud = this.f6729a;
                    if (streamVolume != c4893ud.c) {
                        c4893ud.c = streamVolume;
                        Y9 y9 = this.b.b;
                        if (y9 != null) {
                            ((Z9) y9).a("MraidMediaProcessor", "volume change detected - " + this.c);
                        }
                        this.b.a(this.f6729a.f6750a, streamVolume);
                    }
                } catch (Exception e) {
                    Y9 y92 = this.b.b;
                    if (y92 != null) {
                        ((Z9) y92).a("MraidMediaProcessor", "Unexpected error in volume listener", e);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}

package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes13.dex */
public final class J4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L4 f5954a;
    public final K4 b;

    public J4(L4 configManagerState, K4 configManagerDI) {
        Intrinsics.checkNotNullParameter(configManagerState, "configManagerState");
        Intrinsics.checkNotNullParameter(configManagerDI, "configManagerDI");
        this.f5954a = configManagerState;
        this.b = configManagerDI;
    }

    public final Config a(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        String strA = U4.a(clazz);
        Config config = (Config) this.f5954a.b.get(strA);
        if (config == null) {
            String str = strA + " config is null";
            String[] strArr = S4.f6155a;
            for (int i = 0; i < 5; i++) {
                String str2 = strArr[i];
                if (this.f5954a.b.get(str2) == null) {
                    this.f5954a.b.put(str2, N5.a(str2));
                }
            }
            config = (Config) this.f5954a.b.get(strA);
            BuildersKt__Builders_commonKt.launch$default(this.b.f5976a, null, null, new G4(this, null), 3, null);
        }
        Intrinsics.checkNotNull(config, "null cannot be cast to non-null type T of com.inmobi.media.core.config.manager.ConfigManager.getConfig");
        return config;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ContinuationImpl continuationImpl) {
        H4 h4;
        if (continuationImpl instanceof H4) {
            h4 = (H4) continuationImpl;
            int i = h4.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                h4.c = i - Integer.MIN_VALUE;
            } else {
                h4 = new H4(this, continuationImpl);
            }
        }
        Object obj = h4.f5908a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = h4.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f5954a.f6000a.getAndSet(true)) {
                return Unit.INSTANCE;
            }
            h4.c = 1;
            if (a(h4) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String[] strArr = S4.f6155a;
        for (int i3 = 0; i3 < 5; i3++) {
            String str = strArr[i3];
            if (this.f5954a.b.get(str) == null) {
                this.f5954a.b.put(str, N5.a(str));
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.b.f5976a, null, null, new I4(this, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) {
        E4 e4;
        if (continuationImpl instanceof E4) {
            e4 = (E4) continuationImpl;
            int i = e4.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                e4.c = i - Integer.MIN_VALUE;
            } else {
                e4 = new E4(this, continuationImpl);
            }
        }
        Object objA = e4.f5838a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = e4.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            B4 b4 = (B4) this.b.b.getValue();
            e4.c = 1;
            objA = b4.a(e4);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        for (Config config : (Iterable) objA) {
            String str = "Fetched config from DB: " + config.getType();
            this.f5954a.b.put(config.getType(), config);
        }
        return Unit.INSTANCE;
    }
}

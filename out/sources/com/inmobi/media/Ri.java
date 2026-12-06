package com.inmobi.media;

import android.content.ContentValues;
import android.content.Context;
import com.inmobi.media.core.config.models.Config;
import com.inmobi.media.core.config.models.RootConfig;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes13.dex */
public final class Ri implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ti f6143a;
    public final /* synthetic */ FlowCollector b;
    public final /* synthetic */ Ref.ObjectRef c;

    public Ri(Ti ti, FlowCollector flowCollector, Ref.ObjectRef objectRef) {
        this.f6143a = ti;
        this.b = flowCollector;
        this.c = objectRef;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x011f, code lost:
    
        if (r1.emit(r13, r6) == r0) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v23, types: [T, java.util.ArrayList] */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Q4 q4, Continuation continuation) {
        Qi qi;
        Object objA;
        if (continuation instanceof Qi) {
            qi = (Qi) continuation;
            int i = qi.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                qi.d = i - Integer.MIN_VALUE;
            } else {
                qi = new Qi(this, continuation);
            }
        }
        Qi qi2 = qi;
        Object obj = qi2.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = qi2.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!(q4 instanceof R4)) {
                if (!(q4 instanceof C4)) {
                    throw new NoWhenBranchMatchedException();
                }
                return Unit.INSTANCE;
            }
            Ti ti = this.f6143a;
            R4 r4 = (R4) q4;
            qi2.f6119a = q4;
            qi2.d = 1;
            int i3 = r4.f6131a;
            if (i3 == 200) {
                B4 b4 = ti.f6189a;
                Config config = r4.b;
                S9 s9 = b4.f5778a;
                Intrinsics.checkNotNullParameter(config, "<this>");
                ContentValues contentValues = new ContentValues();
                contentValues.put("config_value", config.toJson().toString());
                contentValues.put("config_type", config.getType());
                contentValues.put("update_ts", Long.valueOf(config.getLastUpdateTimeStamp()));
                objA = s9.a("config_db", contentValues, 5, qi2);
                if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objA = Unit.INSTANCE;
                }
                if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objA = Unit.INSTANCE;
                }
            } else if (i3 == 304) {
                B4 b42 = ti.f6189a;
                String type = r4.b.getType();
                long lastUpdateTimeStamp = r4.b.getLastUpdateTimeStamp();
                b42.getClass();
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("update_ts", Boxing.boxLong(lastUpdateTimeStamp));
                objA = S9.a(b42.f5778a, "config_db", contentValues2, "config_type=?", new String[]{type}, qi2, 16);
                if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objA = Unit.INSTANCE;
                }
                if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objA = Unit.INSTANCE;
                }
            } else {
                objA = Unit.INSTANCE;
            }
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q4 = qi2.f6119a;
            ResultKt.throwOnFailure(obj);
            if (((R4) q4).b instanceof RootConfig) {
                this.c.element = Ti.a(this.f6143a);
            }
            return Unit.INSTANCE;
        }
        q4 = qi2.f6119a;
        ResultKt.throwOnFailure(obj);
        R4 r42 = (R4) q4;
        Config config2 = r42.b;
        Context context = AbstractC4674mk.f6581a;
        if (context != null && (config2 instanceof RootConfig)) {
            RootConfig rootConfig = (RootConfig) config2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(rootConfig, "rootConfig");
            AbstractC4900uk.a(context, rootConfig.getPreInit(), rootConfig.getAccountIdResetEnabled());
        }
        FlowCollector flowCollector = this.b;
        Config config3 = r42.b;
        qi2.f6119a = q4;
        qi2.d = 2;
    }
}

package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: renamed from: com.inmobi.media.rg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4811rg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4811rg f6687a = new C4811rg();
    public static final AtomicInteger b = new AtomicInteger(0);
    public static C4896ug c;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) {
        C4698ng c4698ng;
        AdConfig.OmidConfig omidConfig;
        Context context;
        if (continuationImpl instanceof C4698ng) {
            c4698ng = (C4698ng) continuationImpl;
            int i = c4698ng.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4698ng.e = i - Integer.MIN_VALUE;
            } else {
                c4698ng = new C4698ng(this, continuationImpl);
            }
        }
        Object obj = c4698ng.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4698ng.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            J4 j4 = AbstractC5020z4.f6856a;
            Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
            AdConfig.OmidConfig omidConfig2 = ((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getViewability().getOmidConfig();
            Context context2 = AbstractC4674mk.f6581a;
            if (context2 == null) {
                return Unit.INSTANCE;
            }
            c4698ng.f6596a = omidConfig2;
            c4698ng.b = context2;
            c4698ng.e = 1;
            Object objA = a(context2, omidConfig2, c4698ng);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            omidConfig = omidConfig2;
            obj = objA;
            context = context2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = c4698ng.b;
            omidConfig = c4698ng.f6596a;
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return Unit.INSTANCE;
        }
        b.set(2);
        BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new C4727og(omidConfig, context, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, AdConfig.OmidConfig omidConfig, ContinuationImpl continuationImpl) {
        C4783qg c4783qg;
        if (continuationImpl instanceof C4783qg) {
            c4783qg = (C4783qg) continuationImpl;
            int i = c4783qg.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4783qg.c = i - Integer.MIN_VALUE;
            } else {
                c4783qg = new C4783qg(this, continuationImpl);
            }
        }
        Object objWithContext = c4783qg.f6660a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4783qg.c;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            AtomicInteger atomicInteger = b;
            if (atomicInteger.get() != 1 && atomicInteger.get() != 2) {
                C4896ug c4896ug = c;
                if (c4896ug == null) {
                    c4896ug = new C4896ug(context);
                    c = c4896ug;
                }
                c4783qg.c = 1;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C4839sg(c4896ug, omidConfig, null), c4783qg);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objWithContext);
        if (((Boolean) objWithContext).booleanValue()) {
            z = false;
        }
        return Boxing.boxBoolean(z);
    }
}

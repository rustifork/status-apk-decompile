package com.inmobi.media;

import android.net.Network;
import android.os.SystemClock;
import com.inmobi.media.core.config.models.AdConfig;
import java.net.InetAddress;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class A5 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Network f5758a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A5(Network network, Continuation continuation) {
        super(2, continuation);
        this.f5758a = network;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new A5(this.f5758a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new A5(this.f5758a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        AdConfig.CustomNetworkValidation customNetworkValidationA;
        String urlDomain;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            try {
                customNetworkValidationA = B5.a();
            } catch (Throwable th) {
                B5.e.set(false);
                throw th;
            }
        } catch (Exception unused) {
        }
        if (customNetworkValidationA == null || (urlDomain = customNetworkValidationA.getUrlDomain()) == null) {
            z = false;
        } else {
            if (urlDomain.length() <= 0) {
                urlDomain = null;
            }
            if (urlDomain != null) {
                z = !Intrinsics.areEqual(InetAddress.getByName(urlDomain).toString(), "");
            }
        }
        try {
            B5.b = z;
            B5.f5779a = this.f5758a;
            B5.c = SystemClock.elapsedRealtime();
            String str = "CustomNetworkValidator updated Internet status: " + B5.b;
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(e));
        }
        B5.e.set(false);
        return Unit.INSTANCE;
    }
}

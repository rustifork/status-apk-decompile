package com.superwall.sdk.store;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AutomaticPurchaseController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.superwall.sdk.store.AutomaticPurchaseController", f = "AutomaticPurchaseController.kt", i = {}, l = {TTAdConstant.VIDEO_COVER_URL_CODE}, m = "queryPurchasesOfType-gIAlu-s", n = {}, s = {})
final class AutomaticPurchaseController$queryPurchasesOfType$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutomaticPurchaseController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutomaticPurchaseController$queryPurchasesOfType$1(AutomaticPurchaseController automaticPurchaseController, Continuation<? super AutomaticPurchaseController$queryPurchasesOfType$1> continuation) {
        super(continuation);
        this.this$0 = automaticPurchaseController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM13756queryPurchasesOfTypegIAlus = this.this$0.m13756queryPurchasesOfTypegIAlus(null, this);
        return objM13756queryPurchasesOfTypegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM13756queryPurchasesOfTypegIAlus : Result.m15023boximpl(objM13756queryPurchasesOfTypegIAlus);
    }
}

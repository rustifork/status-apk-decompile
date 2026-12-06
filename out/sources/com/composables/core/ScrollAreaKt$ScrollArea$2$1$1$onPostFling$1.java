package com.composables.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ScrollArea.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.composables.core.ScrollAreaKt$ScrollArea$2$1$1", f = "ScrollArea.kt", i = {0}, l = {241, 245}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"})
final class ScrollAreaKt$ScrollArea$2$1$1$onPostFling$1 extends ContinuationImpl {
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScrollAreaKt$ScrollArea$2$1$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollAreaKt$ScrollArea$2$1$1$onPostFling$1(ScrollAreaKt$ScrollArea$2$1$1 scrollAreaKt$ScrollArea$2$1$1, Continuation<? super ScrollAreaKt$ScrollArea$2$1$1$onPostFling$1> continuation) {
        super(continuation);
        this.this$0 = scrollAreaKt$ScrollArea$2$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo902onPostFlingRZ2iAVY(0L, 0L, this);
    }
}

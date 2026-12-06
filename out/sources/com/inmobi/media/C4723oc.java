package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: renamed from: com.inmobi.media.oc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4723oc extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6616a;
    public Mutex b;
    public /* synthetic */ Object c;
    public final /* synthetic */ C4751pc d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4723oc(C4751pc c4751pc, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.d = c4751pc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a(null, this);
    }
}

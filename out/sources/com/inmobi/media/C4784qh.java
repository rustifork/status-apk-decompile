package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.qh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4784qh extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4388ch f6661a;
    public InterfaceC4728oh b;
    public Vg c;
    public /* synthetic */ Object d;
    public final /* synthetic */ AbstractC4840sh e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4784qh(AbstractC4840sh abstractC4840sh, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.e = abstractC4840sh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, null, this);
    }
}

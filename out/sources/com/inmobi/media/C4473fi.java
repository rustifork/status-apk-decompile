package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.fi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4473fi extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f6435a;
    public Mutex b;
    public /* synthetic */ Object c;
    public final /* synthetic */ C4530hi d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4473fi(C4530hi c4530hi, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.d = c4530hi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a((JSONObject) null, this);
    }
}

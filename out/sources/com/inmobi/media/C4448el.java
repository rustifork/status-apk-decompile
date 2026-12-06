package com.inmobi.media;

import android.widget.ImageView;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.inmobi.media.el, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4448el extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f6417a;
    public ImageView b;
    public Ref.BooleanRef c;
    public /* synthetic */ Object d;
    public final /* synthetic */ C4560il e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4448el(C4560il c4560il, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.e = c4560il;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a((List) null, (ImageView) null, this);
    }
}

package com.inmobi.media;

import android.content.Context;
import android.widget.FrameLayout;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: classes13.dex */
public abstract class G2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5883a;

    public G2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5883a = context;
    }

    public abstract Object a(FrameLayout frameLayout, C4609kd c4609kd);

    public abstract Object a(ContinuationImpl continuationImpl);

    public abstract void a();

    public abstract void a(MutableStateFlow mutableStateFlow);

    public abstract void b();
}

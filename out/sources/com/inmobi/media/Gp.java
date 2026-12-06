package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes13.dex */
public final class Gp implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProducerScope f5901a;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewGroup c;

    public Gp(ProducerScope producerScope, View view, ViewGroup viewGroup) {
        this.f5901a = producerScope;
        this.b = view;
        this.c = viewGroup;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.f5901a.mo14942trySendJP2dKIU(Boolean.valueOf(Jp.a(this.b, this.c)));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.f5901a.mo14942trySendJP2dKIU(Boolean.FALSE);
    }
}

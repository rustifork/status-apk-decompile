package com.posthog.android.internal;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainHandler.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/posthog/android/internal/MainHandler;", "", "mainLooper", "Landroid/os/Looper;", "<init>", "(Landroid/os/Looper;)V", "getMainLooper", "()Landroid/os/Looper;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MainHandler {
    private final Handler handler;
    private final Looper mainLooper;

    /* JADX WARN: Multi-variable type inference failed */
    public MainHandler() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public MainHandler(Looper mainLooper) {
        Intrinsics.checkNotNullParameter(mainLooper, "mainLooper");
        this.mainLooper = mainLooper;
        this.handler = new Handler(mainLooper);
    }

    public /* synthetic */ MainHandler(Looper looper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Looper.getMainLooper() : looper);
    }

    public final Looper getMainLooper() {
        return this.mainLooper;
    }

    public final Handler getHandler() {
        return this.handler;
    }
}

package com.inmobi.media;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.na, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class ThreadFactoryC4692na implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6592a;
    public final String b;

    public ThreadFactoryC4692na(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f6592a = z;
        this.b = "TIM-" + name;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        try {
            Thread thread = new Thread(r, this.b);
            thread.setDaemon(this.f6592a);
            return thread;
        } catch (InternalError e) {
            String str = "Error occurred initialising thread for thread pool - " + e;
            return null;
        }
    }
}

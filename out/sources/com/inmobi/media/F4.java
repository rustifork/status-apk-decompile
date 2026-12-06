package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes13.dex */
public final class F4 implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4 f5860a;

    public F4(J4 j4) {
        this.f5860a = j4;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Config config = (Config) obj;
        this.f5860a.f5954a.b.put(config.getType(), config);
        J4 j4 = this.f5860a;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) j4.f5954a.c.get(config.getType());
        if (concurrentLinkedQueue != null) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                T4 t4 = (T4) ((WeakReference) it.next()).get();
                if (t4 != null) {
                    t4.a(config);
                }
            }
        }
        j4.f5954a.c.remove(config.getType());
        return Unit.INSTANCE;
    }
}

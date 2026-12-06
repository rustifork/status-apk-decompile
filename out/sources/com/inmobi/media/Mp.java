package com.inmobi.media;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes13.dex */
public final class Mp implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CoroutineScope f6040a;
    public final /* synthetic */ Pp b;

    public Mp(CoroutineScope coroutineScope, Pp pp) {
        this.b = pp;
        this.f6040a = coroutineScope;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        CoroutineScope coroutineScope = this.f6040a;
        if (((EnumC4340aq) obj) == EnumC4340aq.b) {
            Qp qp = this.b.d;
            if (!qp.b) {
                Job job = qp.f6125a;
                if (!(job != null ? job.isActive() : false)) {
                    this.b.d.f6125a = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new Op(this.b, null), 3, null);
                }
            }
        } else {
            Pp pp = this.b;
            Job job2 = pp.d.f6125a;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            pp.d.f6125a = null;
        }
        return Unit.INSTANCE;
    }
}

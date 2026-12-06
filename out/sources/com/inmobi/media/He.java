package com.inmobi.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes13.dex */
public final class He implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Je f5916a;
    public final /* synthetic */ ProducerScope b;

    public He(Je je, ProducerScope producerScope) {
        this.f5916a = je;
        this.b = producerScope;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        AbstractC4355bd abstractC4355bd = (AbstractC4355bd) obj;
        if (abstractC4355bd instanceof C4651lp) {
            Je je = this.f5916a;
            C4651lp c4651lp = (C4651lp) abstractC4355bd;
            ProducerScope producerScope = this.b;
            if (!je.c) {
                Long l = je.d;
                if (l != null) {
                    if (c4651lp.f6562a >= l.longValue() + je.f5963a.b && ChannelResult.m16574isSuccessimpl(producerScope.mo14942trySendJP2dKIU(Unit.INSTANCE))) {
                        je.c = true;
                        je.d = null;
                        je.b.set(false);
                    }
                } else {
                    je.d = Long.valueOf(c4651lp.f6562a);
                    je.b.set(true);
                }
            }
        } else if ((abstractC4355bd instanceof C5013yp) || (abstractC4355bd instanceof C4396cp)) {
            Je je2 = this.f5916a;
            je2.d = null;
            je2.b.set(false);
        }
        return Unit.INSTANCE;
    }
}

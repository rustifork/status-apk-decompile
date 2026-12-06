package com.inmobi.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.inmobi.media.ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4470ff implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4895uf f6432a;

    public C4470ff(CoroutineScope coroutineScope, C4895uf c4895uf) {
        this.f6432a = c4895uf;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        AbstractC4355bd mediaEvent = (AbstractC4355bd) obj;
        Nd nd = this.f6432a.b.f;
        nd.getClass();
        Intrinsics.checkNotNullParameter(mediaEvent, "mediaEvent");
        if (mediaEvent instanceof So) {
            nd.f6055a.d = AbstractC4874tn.a(((So) mediaEvent).f6173a);
        } else if (mediaEvent instanceof C4651lp) {
            nd.f6055a.e = ((C4651lp) mediaEvent).f6562a;
        }
        if (!(mediaEvent instanceof C4651lp)) {
            Y9 y9L = this.f6432a.l();
            if (y9L != null) {
                ((Z9) y9L).a("NativeRenderedState", "listenMediaEvents - processing media event: " + mediaEvent);
            }
            ((Sd) this.f6432a.b.m.getValue()).a(mediaEvent);
            Pj pj = (Pj) this.f6432a.b.f6774n.getValue();
            pj.getClass();
            Intrinsics.checkNotNullParameter(mediaEvent, "event");
            if (mediaEvent instanceof AbstractC4451eo) {
                pj.b.a((AbstractC4451eo) mediaEvent);
            }
            Pj pj2 = (Pj) this.f6432a.b.f6774n.getValue();
            pj2.getClass();
            Intrinsics.checkNotNullParameter(mediaEvent, "event");
            Ad ad = pj2.c.c;
            if (mediaEvent instanceof C5013yp) {
                ad.f();
            } else if (mediaEvent instanceof C4932vp) {
                ad.i();
            } else if (mediaEvent instanceof C4396cp) {
                ad.b();
            } else if (mediaEvent instanceof C4367bo) {
                ad.h();
            } else if (mediaEvent instanceof C4626l2) {
                ad.a(((C4626l2) mediaEvent).f6542a);
            }
            Pj pj3 = (Pj) this.f6432a.b.f6774n.getValue();
            pj3.getClass();
            Intrinsics.checkNotNullParameter(mediaEvent, "mediaEvent");
            if (mediaEvent instanceof C4367bo) {
                pj3.f6099a.g();
            }
        }
        return Unit.INSTANCE;
    }
}

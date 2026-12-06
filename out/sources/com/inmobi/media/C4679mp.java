package com.inmobi.media;

import android.widget.ProgressBar;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.inmobi.media.mp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4679mp implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4764pp f6583a;

    public C4679mp(CoroutineScope coroutineScope, C4764pp c4764pp) {
        this.f6583a = c4764pp;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ProgressBar progressBar;
        AbstractC4451eo abstractC4451eo = (AbstractC4451eo) obj;
        C4764pp c4764pp = this.f6583a;
        c4764pp.getClass();
        if (abstractC4451eo instanceof C5013yp) {
            ProgressBar progressBar2 = c4764pp.e;
            if (progressBar2 != null) {
                progressBar2.setVisibility(0);
            }
        } else if (abstractC4451eo instanceof C4651lp) {
            int i = ((C4651lp) abstractC4451eo).b;
            ProgressBar progressBar3 = c4764pp.e;
            if (progressBar3 != null) {
                AbstractC4547i7.a(c4764pp.f);
                c4764pp.f = AbstractC4772q5.a(c4764pp.f6646a, new C4736op(progressBar3, c4764pp, i, null));
            }
        } else if ((abstractC4451eo instanceof C4367bo) && c4764pp.c.b && (progressBar = c4764pp.e) != null) {
            progressBar.setVisibility(8);
        }
        return Unit.INSTANCE;
    }
}

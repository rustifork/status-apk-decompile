package com.inmobi.media;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RegionIterator;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes13.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ej f6216a;
    public final Set b;
    public final long c;
    public final O d;
    public final Y9 e;
    public final Context f;
    public M g;
    public C4462f7 h;
    public final CoroutineScope i;
    public final AtomicBoolean j;
    public Job k;
    public Lq l;
    public final P m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f6217n;
    public final U o;

    public V(Ej adView, Set friendlyViews, long j, O listener, Y9 y9) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(friendlyViews, "friendlyViews");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f6216a = adView;
        this.b = friendlyViews;
        this.c = j;
        this.d = listener;
        this.e = y9;
        this.f = adView.getContext();
        this.i = AbstractC4664ma.e;
        this.j = new AtomicBoolean(false);
        this.m = new P(this);
        this.o = new U(this);
    }

    public static final N a(V v) {
        Pair pair;
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        RectF rectF4;
        v.getClass();
        Rect rect = new Rect();
        if (v.f6216a.getRootView() == null || v.f6216a.getVisibility() != 0 || !v.f6216a.hasWindowFocus() || !v.f6217n || !v.f6216a.getGlobalVisibleRect(rect)) {
            return null;
        }
        Context context = v.f;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            pair = new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
        } catch (Exception unused) {
            pair = new Pair(0, 0);
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        Rect rect2 = new Rect();
        if (!v.f6216a.getLocalVisibleRect(rect2) || rect2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        View rootView = v.f6216a.getRootView();
        Set set = v.b;
        if (rootView instanceof ViewGroup) {
            ArrayList arrayList2 = new ArrayList();
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.push(rootView);
            boolean z = false;
            while (!arrayDeque.isEmpty()) {
                View view = (View) arrayDeque.pop();
                if (view.getVisibility() == 0) {
                    if (Intrinsics.areEqual(view, v.f6216a)) {
                        z = true;
                    } else if (!set.contains(view)) {
                        Rect rect3 = new Rect();
                        if (view.getLocalVisibleRect(rect3) && !rect3.isEmpty()) {
                            Rect rect4 = new Rect();
                            boolean globalVisibleRect = view.getGlobalVisibleRect(rect4);
                            if (Intrinsics.areEqual(view, v.f6216a) || (globalVisibleRect && rect4.intersect(rect))) {
                                Y5.f6284a.getClass();
                                boolean z2 = !Y5.y() || view.getZ() >= v.f6216a.getZ();
                                if (z && z2) {
                                    arrayList2.add(rect4);
                                }
                                if (view instanceof ViewGroup) {
                                    ViewGroup viewGroup = (ViewGroup) view;
                                    for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                                        arrayDeque.push(viewGroup.getChildAt(childCount));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            M m = v.g;
            if (m != null && (rectF4 = m.b) != null) {
                a(rect, arrayList2, rectF4);
            }
            M m2 = v.g;
            if (m2 != null && (rectF3 = m2.b) != null) {
                a(rect, arrayList2, rectF3);
            }
            M m3 = v.g;
            if (m3 != null && (rectF2 = m3.c) != null) {
                a(rect, arrayList2, rectF2);
            }
            M m4 = v.g;
            if (m4 != null && (rectF = m4.d) != null) {
                a(rect, arrayList2, rectF);
            }
            if (arrayList2.size() == 1) {
                arrayList.add(new RectF((Rect) arrayList2.get(0)));
            } else {
                Region region = new Region();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    region.op((Rect) it.next(), Region.Op.UNION);
                }
                RegionIterator regionIterator = new RegionIterator(region);
                Rect rect5 = new Rect();
                while (regionIterator.next(rect5)) {
                    arrayList.add(new RectF(rect5));
                }
            }
        }
        return new N(new RectF(rect2), arrayList, iIntValue, iIntValue2);
    }

    public static final Unit b(V v) {
        v.getClass();
        Y5.f6284a.getClass();
        if (Y5.u()) {
            v.l = new Lq(v.f6216a, v.o, v.e);
        } else {
            Y9 y9 = v.e;
            if (y9 != null) {
                ((Z9) y9).c("AdExposureTracker", "Cannot calculate curved areas for this Android OS");
            }
        }
        v.k = AbstractC4487g4.a(v.i, 0L, v.c, new T(v, null));
        return Unit.INSTANCE;
    }

    public static final Unit c(V v) {
        Job job = v.k;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Lq lq = v.l;
        if (lq != null) {
            lq.a();
        }
        v.l = null;
        v.k = null;
        C4462f7 c4462f7 = new C4462f7(0.0f, null, null);
        if (!Intrinsics.areEqual(c4462f7, v.h)) {
            ((C4814rj) v.d).a(c4462f7);
            v.h = c4462f7;
        }
        return Unit.INSTANCE;
    }

    public final void b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Y9 y9 = this.e;
        if (y9 != null) {
            ((Z9) y9).c("AdExposureTracker", "Removing friendly view: " + view);
        }
        this.b.remove(view);
    }

    public final void b() {
        Y9 y9;
        if (this.j.compareAndSet(true, false)) {
            Object objA = AbstractC4544i4.a(new Function0() { // from class: com.inmobi.media.V$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return V.c(this.f$0);
                }
            });
            Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objA);
            if (thM15027exceptionOrNullimpl != null && (y9 = this.e) != null) {
                ((Z9) y9).b("AdExposureTracker", "Error stopping exposure tracking - " + thM15027exceptionOrNullimpl.getMessage());
            }
            Result.m15023boximpl(objA);
            return;
        }
        Y9 y92 = this.e;
        if (y92 != null) {
            ((Z9) y92).c("AdExposureTracker", "Exposure tracking is already stopped");
        }
    }

    public final void a() {
        if (this.j.compareAndSet(false, true)) {
            Object objA = AbstractC4544i4.a(new Function0() { // from class: com.inmobi.media.V$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return V.b(this.f$0);
                }
            });
            Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objA);
            if (thM15027exceptionOrNullimpl != null) {
                Y9 y9 = this.e;
                if (y9 != null) {
                    ((Z9) y9).b("AdExposureTracker", "Error starting exposure tracking - " + thM15027exceptionOrNullimpl.getMessage());
                }
                this.j.set(false);
                Lazy lazy = Ba.f5784a;
                Ba.a(new C4570j3(thM15027exceptionOrNullimpl));
            }
            Result.m15023boximpl(objA);
            return;
        }
        Y9 y92 = this.e;
        if (y92 != null) {
            ((Z9) y92).c("AdExposureTracker", "Exposure tracking is already started");
        }
    }

    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Y9 y9 = this.e;
        if (y9 != null) {
            ((Z9) y9).c("AdExposureTracker", "Adding friendly view: " + view);
        }
        this.b.add(view);
    }

    public final void a(Throwable th) {
        Y9 y9 = this.e;
        if (y9 != null) {
            ((Z9) y9).b("AdExposureTracker", "Error calculating exposure metrics - " + th.getMessage());
        }
    }

    public static final void a(Rect rect, ArrayList arrayList, RectF rectF) {
        if (rectF.intersect(new RectF(rect))) {
            arrayList.add(new Rect(AbstractC4487g4.b(rectF.left), AbstractC4487g4.b(rectF.top), AbstractC4487g4.b(rectF.right), AbstractC4487g4.b(rectF.bottom)));
        }
    }
}

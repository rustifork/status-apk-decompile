package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.inmobi.media.ads.nativeAd.MediaView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: loaded from: classes13.dex */
public final class Ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f5870a;
    public final Ip b;
    public final Cf c;
    public final AtomicBoolean d;
    public final ArrayList e;

    public Ff(CoroutineScope coroutineScope, Ip viewabilityModel) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(viewabilityModel, "viewabilityModel");
        this.f5870a = coroutineScope;
        this.b = viewabilityModel;
        this.d = new AtomicBoolean(false);
        this.e = new ArrayList();
        Gf gf = new Gf(new Kp(viewabilityModel.f5949a, viewabilityModel.c), new Kp(viewabilityModel.b, viewabilityModel.d));
        ViewGroup parentView = viewabilityModel.e.f6579a.getParentView();
        ImageView iconView = viewabilityModel.e.f6579a.getIconView();
        C4672mi c4672mi = viewabilityModel.e;
        MediaView mediaView = c4672mi.b;
        Intrinsics.checkNotNullParameter(c4672mi, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        MediaView mediaView2 = c4672mi.b;
        if (mediaView2 != null) {
            linkedHashSet.add(mediaView2);
        }
        View view = c4672mi.c;
        if (view != null) {
            linkedHashSet.add(view);
        }
        View ctaView = c4672mi.f6579a.getCtaView();
        if (ctaView != null) {
            linkedHashSet.add(ctaView);
        }
        ImageView iconView2 = c4672mi.f6579a.getIconView();
        if (iconView2 != null) {
            linkedHashSet.add(iconView2);
        }
        View titleView = c4672mi.f6579a.getTitleView();
        if (titleView != null) {
            linkedHashSet.add(titleView);
        }
        View descriptionView = c4672mi.f6579a.getDescriptionView();
        if (descriptionView != null) {
            linkedHashSet.add(descriptionView);
        }
        View ratingView = c4672mi.f6579a.getRatingView();
        if (ratingView != null) {
            linkedHashSet.add(ratingView);
        }
        View advertiserView = c4672mi.f6579a.getAdvertiserView();
        if (advertiserView != null) {
            linkedHashSet.add(advertiserView);
        }
        linkedHashSet.addAll(c4672mi.f6579a.getExtraViews$media_release());
        this.c = new Cf(parentView, iconView, mediaView, CollectionsKt.toList(linkedHashSet), gf);
    }

    public static final Unit b(Ff ff, boolean z) {
        ff.c.e.b.b = z;
        return Unit.INSTANCE;
    }

    public final void a() {
        if (this.d.getAndSet(true)) {
            return;
        }
        ViewGroup parentView = this.b.e.f6579a.getParentView();
        a(this.b.e.f6579a.getIconView(), parentView, this.b.f5949a, new Function1() { // from class: com.inmobi.media.Ff$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Ff.a(this.f$0, ((Boolean) obj).booleanValue());
            }
        });
        Ip ip = this.b;
        a(ip.e.b, parentView, ip.b, new Function1() { // from class: com.inmobi.media.Ff$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Ff.b(this.f$0, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void b() {
        if (this.d.getAndSet(false)) {
            ArrayList arrayList = this.e;
            Intrinsics.checkNotNullParameter(arrayList, "<this>");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractC4547i7.a((Job) it.next());
            }
            arrayList.clear();
            this.e.clear();
        }
    }

    public static final Unit a(Ff ff, boolean z) {
        ff.c.e.f5896a.b = z;
        return Unit.INSTANCE;
    }

    public final void a(View view, ViewGroup parentView, boolean z, Function1 function1) {
        if (view == null || !z) {
            return;
        }
        CoroutineScope coroutineScope = this.f5870a;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.e.add(BuildersKt__Builders_commonKt.launch$default(this.f5870a, null, null, new Ef(FlowKt.stateIn(FlowKt.flowOn(FlowKt.callbackFlow(new Hp(view, parentView, null)), Dispatchers.getMain()), coroutineScope, SharingStarted.INSTANCE.getLazily(), Boolean.valueOf(Jp.b(view, parentView))), null, function1), 3, null));
    }
}

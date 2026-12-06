package com.moloco.sdk.internal.publisher.nativead;

import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.ortb.model.C5107e;
import com.moloco.sdk.internal.ortb.model.D;
import com.moloco.sdk.internal.publisher.A;
import com.moloco.sdk.internal.publisher.C;
import com.moloco.sdk.internal.publisher.C5121k;
import com.moloco.sdk.internal.publisher.nativead.model.b;
import com.moloco.sdk.internal.services.InterfaceC5130f;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class d {
    public static final int l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8854a;
    public final C5107e b;
    public final com.moloco.sdk.internal.publisher.nativead.model.b c;
    public final InterfaceC5130f d;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a e;
    public final AdFormatType f;
    public final i g;
    public final r h;
    public final MetricsRecorder i;
    public final A j;
    public final a k;

    public d(String adUnitId, C5107e bid, com.moloco.sdk.internal.publisher.nativead.model.b ortbResponse, InterfaceC5130f appLifecycleTrackerService, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, AdFormatType adFormatType, i persistentHttpRequest, r externalLinkHandler, MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(ortbResponse, "ortbResponse");
        Intrinsics.checkNotNullParameter(appLifecycleTrackerService, "appLifecycleTrackerService");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(adFormatType, "adFormatType");
        Intrinsics.checkNotNullParameter(persistentHttpRequest, "persistentHttpRequest");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f8854a = adUnitId;
        this.b = bid;
        this.c = ortbResponse;
        this.d = appLifecycleTrackerService;
        this.e = customUserEventBuilderService;
        this.f = adFormatType;
        this.g = persistentHttpRequest;
        this.h = externalLinkHandler;
        this.i = metricsRecorder;
        this.j = a();
        this.k = b();
    }

    public final A a() {
        final C5107e c5107e = this.b;
        return C.a(null, this.d, this.e, new Function0() { // from class: com.moloco.sdk.internal.publisher.nativead.d$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return d.a(c5107e);
            }
        }, new Function0() { // from class: com.moloco.sdk.internal.publisher.nativead.d$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return d.a(this.f$0);
            }
        }, null, null, this.f, this.i, null, null, 1632, null);
    }

    public final a b() {
        com.moloco.sdk.internal.publisher.nativead.model.b bVar = this.c;
        return new a(bVar.c(), bVar.b(), this.g);
    }

    public final void c() {
        b.c cVarD = this.c.d();
        if (cVarD != null) {
            this.k.a(cVarD.a());
            this.h.a(cVarD.c());
        }
        this.j.onAdClicked(MolocoAdKt.createAdInfo$default(this.f8854a, null, null, 6, null));
    }

    public final void d() {
        this.k.a();
        A.a.a(this.j, MolocoAdKt.createAdInfo$default(this.f8854a, null, null, 6, null), null, 2, null);
    }

    public static final D a(C5107e c5107e) {
        return c5107e.getExt().getSdkEvents();
    }

    public static final C5121k a(d dVar) {
        String burl = dVar.b.getBurl();
        if (burl != null) {
            return new C5121k(burl, Float.valueOf(dVar.b.getPrice()));
        }
        return null;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<String> f8855a;
        public List<b.C1521b> b;
        public final i c;
        public final Set<String> d;

        /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.d$a$a, reason: collision with other inner class name */
        public static final class C1518a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C1518a f8856a = new C1518a();
            public static final int b = 1;
            public static final int c = 0;
        }

        public static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f8857a = new b();
            public static final int b = 1;
            public static final int c = 0;
        }

        public a(List<String> list, List<b.C1521b> list2, i persistentHttpRequest) {
            Intrinsics.checkNotNullParameter(persistentHttpRequest, "persistentHttpRequest");
            this.f8855a = list;
            this.b = list2;
            this.c = persistentHttpRequest;
            this.d = new LinkedHashSet();
        }

        public final void a() {
            List<String> list = this.f8855a;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    this.c.a((String) it.next());
                }
            }
            this.f8855a = null;
            List<b.C1521b> list2 = this.b;
            if (list2 != null) {
                for (b.C1521b c1521b : list2) {
                    if (c1521b.c() != null && c1521b.a() == 1 && c1521b.b() == 1) {
                        this.c.a(c1521b.c());
                    }
                }
            }
            this.b = null;
        }

        public final void a(List<String> urls) {
            Intrinsics.checkNotNullParameter(urls, "urls");
            for (String str : urls) {
                if (!this.d.contains(str)) {
                    this.c.a(str);
                    this.d.add(str);
                }
            }
        }
    }
}

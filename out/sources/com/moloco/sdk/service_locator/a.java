package com.moloco.sdk.service_locator;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.Init;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.C;
import com.moloco.sdk.internal.C5099b;
import com.moloco.sdk.internal.D;
import com.moloco.sdk.internal.InterfaceC5098a;
import com.moloco.sdk.internal.services.B;
import com.moloco.sdk.internal.services.C5124b;
import com.moloco.sdk.internal.services.C5129e;
import com.moloco.sdk.internal.services.C5131g;
import com.moloco.sdk.internal.services.C5133i;
import com.moloco.sdk.internal.services.F;
import com.moloco.sdk.internal.services.G;
import com.moloco.sdk.internal.services.I;
import com.moloco.sdk.internal.services.InterfaceC5123a;
import com.moloco.sdk.internal.services.InterfaceC5128d;
import com.moloco.sdk.internal.services.InterfaceC5130f;
import com.moloco.sdk.internal.services.InterfaceC5135k;
import com.moloco.sdk.internal.services.J;
import com.moloco.sdk.internal.services.K;
import com.moloco.sdk.internal.services.SingleObserverBackgroundThenForegroundAnalyticsListener;
import com.moloco.sdk.internal.services.init.g;
import com.moloco.sdk.internal.services.l;
import com.moloco.sdk.internal.services.n;
import com.moloco.sdk.internal.services.o;
import com.moloco.sdk.internal.services.q;
import com.moloco.sdk.internal.services.r;
import com.moloco.sdk.internal.services.s;
import com.moloco.sdk.internal.services.t;
import com.moloco.sdk.internal.services.u;
import com.moloco.sdk.internal.services.v;
import com.moloco.sdk.internal.services.y;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5161o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5164s;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.InterfaceC5159m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.Q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.S;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w;
import io.ktor.client.HttpClient;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes14.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f9073a = new a();
    public static final int b = 0;

    /* JADX INFO: renamed from: com.moloco.sdk.service_locator.a$a, reason: collision with other inner class name */
    public static final class C1535a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1535a f9074a = new C1535a();
        public static final Lazy b = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$a$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.C1535a.c();
            }
        });
        public static final int c = 8;

        public static final K c() {
            return new K(a.f9073a.a(), MetricsRecorder.INSTANCE.withNoMediation());
        }

        public final InterfaceC5159m a() {
            return C5161o.a(g.f9080a.a(), b.f9075a.f());
        }

        public final K b() {
            return (K) b.getValue();
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f9075a = new b();
        public static final Lazy b = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$b$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.b.a();
            }
        });
        public static final Lazy c = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$b$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.b.j();
            }
        });
        public static final Lazy d = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$b$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.b.b();
            }
        });
        public static final Lazy e = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$b$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.b.c();
            }
        });
        public static final Lazy f = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$b$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.b.i();
            }
        });
        public static final int g = 8;

        public static final com.moloco.sdk.internal.services.analytics.b a() {
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i iVarC = i.f9082a.c();
            k kVar = k.f9084a;
            return new com.moloco.sdk.internal.services.analytics.b(iVarC, kVar.b(), kVar.c());
        }

        public static final C5131g b() {
            return new C5131g(ProcessLifecycleOwner.INSTANCE.get().getLifecycle(), f9075a.h());
        }

        public static final com.moloco.sdk.internal.error.c c() {
            return new com.moloco.sdk.internal.error.c(c.f9076a.b(), new com.moloco.sdk.internal.error.api.b(h.f9081a.i(), com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c.a()));
        }

        public static final com.moloco.sdk.internal.ilrd.b i() {
            return new com.moloco.sdk.internal.ilrd.b(a.f9073a.a());
        }

        public static final SingleObserverBackgroundThenForegroundAnalyticsListener j() {
            return new SingleObserverBackgroundThenForegroundAnalyticsListener(f9075a.d(), h.f9081a.i());
        }

        public final com.moloco.sdk.internal.services.analytics.a d() {
            return (com.moloco.sdk.internal.services.analytics.a) b.getValue();
        }

        public final InterfaceC5130f e() {
            return (InterfaceC5130f) d.getValue();
        }

        public final com.moloco.sdk.internal.error.b f() {
            return (com.moloco.sdk.internal.error.b) e.getValue();
        }

        public final com.moloco.sdk.internal.ilrd.b g() {
            return (com.moloco.sdk.internal.ilrd.b) f.getValue();
        }

        public final SingleObserverBackgroundThenForegroundAnalyticsListener h() {
            return (SingleObserverBackgroundThenForegroundAnalyticsListener) c.getValue();
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f9076a = new c();
        public static final Lazy b = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$c$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.c.a();
            }
        });
        public static final int c = 8;

        public static final com.moloco.sdk.internal.services.config.b a() {
            return new com.moloco.sdk.internal.services.config.b();
        }

        public final com.moloco.sdk.internal.services.config.a b() {
            return (com.moloco.sdk.internal.services.config.a) b.getValue();
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f9077a = new d();
        public static final Lazy b = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$d$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.d.a();
            }
        });
        public static final int c = 8;

        public static final com.moloco.sdk.internal.error.crash.b a() {
            return new com.moloco.sdk.internal.error.crash.b(new com.moloco.sdk.internal.error.crash.d(CollectionsKt.listOf(new com.moloco.sdk.internal.error.crash.filters.b()), new com.moloco.sdk.internal.error.api.b(h.f9081a.i(), com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c.a()), MetricsRecorder.INSTANCE.withNoMediation()));
        }

        public final com.moloco.sdk.internal.error.crash.a b() {
            return (com.moloco.sdk.internal.error.crash.a) b.getValue();
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f9078a = new e();
        public static final Lazy b = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$e$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.e.b();
            }
        });
        public static final Lazy c = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$e$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.e.f();
            }
        });
        public static final Lazy d = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$e$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.e.c();
            }
        });
        public static final Lazy e = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$e$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.e.n();
            }
        });
        public static final Lazy f = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$e$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.e.e();
            }
        });
        public static final Lazy g = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$e$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.e.d();
            }
        });
        public static final Lazy h = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$e$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.e.a();
            }
        });
        public static final int i = 8;

        public static final C5124b a() {
            return new C5124b(a.f9073a.a());
        }

        public static final l b() {
            return new l(a.f9073a.a());
        }

        public static final o c() {
            return new o(a.f9073a.a());
        }

        public static final r d() {
            return new r(a.f9073a.a());
        }

        public static final v e() {
            return new v(a.f9073a.a());
        }

        public static final C5133i f() {
            return new C5133i(a.f9073a.a());
        }

        public static final G n() {
            return new G(a.f9073a.a());
        }

        public final InterfaceC5123a g() {
            return (InterfaceC5123a) h.getValue();
        }

        public final InterfaceC5135k h() {
            return (InterfaceC5135k) b.getValue();
        }

        public final n i() {
            return (n) d.getValue();
        }

        public final q j() {
            return (q) g.getValue();
        }

        public final u k() {
            return (u) f.getValue();
        }

        public final y l() {
            return (y) c.getValue();
        }

        public final F m() {
            return (F) e.getValue();
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f9080a = new g();
        public static final Lazy b = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$g$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.g.d();
            }
        });
        public static final Lazy c = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$g$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.g.c();
            }
        });
        public static final int d = 8;

        public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j c() {
            g gVar = f9080a;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l lVarB = gVar.b();
            e eVar = e.f9078a;
            u uVarK = eVar.k();
            b bVar = b.f9075a;
            com.moloco.sdk.internal.error.b bVarF = bVar.f();
            i iVar = i.f9082a;
            return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j(gVar.b(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d(eVar.k(), bVar.f(), iVar.a()), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b(lVarB, uVarK, bVarF, iVar.a()), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.g(a.f9073a.a(), com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.k.f9225a));
        }

        public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l d() {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l) c.f9076a.b().a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l.class, m.a());
        }

        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i a() {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i) c.getValue();
        }

        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l b() {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l) b.getValue();
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f9081a = new h();
        public static final Lazy b = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$h$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.h.m();
            }
        });
        public static final Lazy c = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$h$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.h.l();
            }
        });
        public static final Lazy d = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$h$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.h.b();
            }
        });
        public static final Lazy e = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$h$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.h.n();
            }
        });
        public static final Lazy f = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$h$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.h.a();
            }
        });
        public static final int g = 8;

        public static final ActivityManager a() {
            Object systemService = a.f9073a.a().getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            return (ActivityManager) systemService;
        }

        public static final C5129e b() {
            return new C5129e(a.f9073a.a());
        }

        public static final com.moloco.sdk.internal.services.proto.b l() {
            return new com.moloco.sdk.internal.services.proto.b();
        }

        public static final J m() {
            return new J();
        }

        public static final D n() {
            return new D();
        }

        public final ActivityManager c() {
            return (ActivityManager) f.getValue();
        }

        public final InterfaceC5128d d() {
            return (InterfaceC5128d) d.getValue();
        }

        public final s e() {
            return new t(f(), k.f9084a.b());
        }

        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r f() {
            return new C5164s(a.f9073a.a());
        }

        public final Q g() {
            return new w();
        }

        public final com.moloco.sdk.internal.services.proto.a h() {
            return (com.moloco.sdk.internal.services.proto.a) c.getValue();
        }

        public final I i() {
            return (I) b.getValue();
        }

        public final C j() {
            return (C) e.getValue();
        }

        public final Q k() {
            return new S();
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f9082a = new i();
        public static final Lazy b = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$i$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.i.e();
            }
        });
        public static final Lazy c = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$i$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.i.f();
            }
        });
        public static final Lazy d = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$i$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.i.h();
            }
        });
        public static final Lazy e = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$i$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.i.g();
            }
        });
        public static final int f = 8;

        public static final HttpClient e() {
            e eVar = e.f9078a;
            return com.moloco.sdk.internal.http.a.a(eVar.h().invoke(), eVar.l().invoke());
        }

        public static final com.moloco.sdk.internal.services.C f() {
            return new com.moloco.sdk.internal.services.C(a.f9073a.a(), e.f9078a.l());
        }

        public static final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i g() {
            return com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i.f9850a.a(f9082a.d());
        }

        public static final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m h() {
            return new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m(a.f9073a.a());
        }

        public final HttpClient a() {
            return (HttpClient) b.getValue();
        }

        public final B b() {
            return (B) c.getValue();
        }

        public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i c() {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i) e.getValue();
        }

        public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.l d() {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.l) d.getValue();
        }
    }

    public static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f9083a = new j();
        public static final Lazy b = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$j$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.j.a();
            }
        });
        public static final int c = 8;

        public static final com.moloco.sdk.internal.services.D a() {
            SharedPreferences sharedPreferences = a.f9073a.a().getSharedPreferences("moloco_sdk_preferences", 0);
            Intrinsics.checkNotNull(sharedPreferences);
            return new com.moloco.sdk.internal.services.D(sharedPreferences);
        }

        public final com.moloco.sdk.internal.services.w b() {
            return (com.moloco.sdk.internal.services.w) b.getValue();
        }
    }

    public static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f9084a = new k();
        public static final Lazy b = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$k$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.k.g();
            }
        });
        public static final Lazy c = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$k$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.k.h();
            }
        });
        public static final Lazy d = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$k$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.k.a();
            }
        });
        public static final int e = 8;

        public static final com.moloco.sdk.internal.services.events.c a() {
            return new com.moloco.sdk.internal.services.events.c();
        }

        public static final com.moloco.sdk.internal.services.usertracker.c g() {
            return new com.moloco.sdk.internal.services.usertracker.c(j.f9083a.b());
        }

        public static final com.moloco.sdk.internal.services.usertracker.g h() {
            k kVar = f9084a;
            return new com.moloco.sdk.internal.services.usertracker.g(kVar.e(), kVar.d());
        }

        public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a b() {
            e eVar = e.f9078a;
            InterfaceC5135k interfaceC5135kH = eVar.h();
            B b2 = i.f9082a.b();
            y yVarL = eVar.l();
            F fM = eVar.m();
            com.moloco.sdk.internal.services.usertracker.f fVarF = f();
            h hVar = h.f9081a;
            return new com.moloco.sdk.internal.services.events.a(interfaceC5135kH, b2, yVarL, fM, fVarF, hVar.d(), hVar.h(), c(), BuildConfig.SDK_VERSION_NAME);
        }

        public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c c() {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) d.getValue();
        }

        public final com.moloco.sdk.internal.services.usertracker.b d() {
            return (com.moloco.sdk.internal.services.usertracker.b) b.getValue();
        }

        public final com.moloco.sdk.internal.services.usertracker.e e() {
            return new com.moloco.sdk.internal.services.usertracker.a();
        }

        public final com.moloco.sdk.internal.services.usertracker.f f() {
            return (com.moloco.sdk.internal.services.usertracker.f) c.getValue();
        }
    }

    public final Context a() {
        return com.moloco.sdk.internal.android_context.b.a(null, 1, null);
    }

    public static final class f {
        public static volatile InterfaceC5098a b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f9079a = new f();
        public static final Lazy c = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$f$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.f.f();
            }
        });
        public static final Lazy d = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$f$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.f.d();
            }
        });
        public static final Lazy e = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.service_locator.a$f$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a.f.e();
            }
        });
        public static final int f = 8;

        public static final com.moloco.sdk.internal.services.init.e d() {
            e eVar = e.f9078a;
            return new com.moloco.sdk.internal.services.init.e(eVar.l(), eVar.h(), k.f9084a.f(), BuildConfig.SDK_VERSION_NAME, BuildConfig.MOLOCO_ENDPOINT_INIT_CONFIG, 3000L, i.f9082a.a());
        }

        public static final com.moloco.sdk.internal.services.init.l e() {
            com.moloco.sdk.internal.services.init.d dVarA = f9079a.a();
            g.a aVar = com.moloco.sdk.internal.services.init.g.f9016a;
            SharedPreferences sharedPreferences = a.f9073a.a().getSharedPreferences("moloco_sdk_init_cache", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return new com.moloco.sdk.internal.services.init.l(dVarA, aVar.a(sharedPreferences), CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getIo().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))));
        }

        public static final com.moloco.sdk.internal.services.init.o f() {
            return new com.moloco.sdk.internal.services.init.o(BuildConfig.MOLOCO_ENDPOINT_INIT_TRACKING, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c.a());
        }

        public final InterfaceC5098a a(Init.SDKInitResponse initResponse) {
            InterfaceC5098a c5099b;
            Intrinsics.checkNotNullParameter(initResponse, "initResponse");
            InterfaceC5098a interfaceC5098a = b;
            if (interfaceC5098a != null) {
                return interfaceC5098a;
            }
            synchronized (this) {
                c5099b = b;
                if (c5099b == null) {
                    c5099b = new C5099b(initResponse, k.f9084a.b(), h.f9081a.e());
                    b = c5099b;
                }
            }
            return c5099b;
        }

        public final com.moloco.sdk.internal.services.init.k b() {
            return (com.moloco.sdk.internal.services.init.k) e.getValue();
        }

        public final com.moloco.sdk.internal.services.init.n c() {
            return (com.moloco.sdk.internal.services.init.n) c.getValue();
        }

        public final com.moloco.sdk.internal.services.init.d a() {
            return (com.moloco.sdk.internal.services.init.d) d.getValue();
        }
    }
}

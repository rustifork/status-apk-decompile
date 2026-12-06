package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes13.dex */
public final class S5 implements Ok {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Fd f6156a;
    public AbstractC4880u1 b;
    public InterfaceC4380c9 c;

    public S5(InterfaceC4380c9 interfaceC4380c9) {
        this.f6156a = null;
        this.b = null;
        this.c = interfaceC4380c9;
    }

    @Override // com.inmobi.media.Ok
    public final void a() {
        CoroutineScope coroutineScopeA;
        Job jobLaunch$default;
        Y9 y9C;
        InterfaceC4380c9 interfaceC4380c9 = this.c;
        if (interfaceC4380c9 != null && (y9C = interfaceC4380c9.c()) != null) {
            ((Z9) y9C).a("AUM-DestroyedState", "Initialize Called");
        }
        InterfaceC4380c9 interfaceC4380c92 = this.c;
        if (interfaceC4380c92 == null || (coroutineScopeA = interfaceC4380c92.a()) == null || (jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScopeA, null, null, new R5(this, null), 3, null)) == null) {
            return;
        }
        jobLaunch$default.invokeOnCompletion(new Function1() { // from class: com.inmobi.media.S5$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return S5.a(this.f$0, (Throwable) obj);
            }
        });
    }

    @Override // com.inmobi.media.Ok
    public final void c() {
    }

    public S5(Fd fd, AbstractC4880u1 abstractC4880u1, InterfaceC4380c9 interfaceC4380c9) {
        this.f6156a = fd;
        this.b = abstractC4880u1;
        this.c = interfaceC4380c9;
    }

    public static final Unit a(S5 s5, Throwable th) {
        Y9 y9C;
        InterfaceC4380c9 interfaceC4380c9 = s5.c;
        if (interfaceC4380c9 != null && (y9C = interfaceC4380c9.c()) != null) {
            ((Z9) y9C).a();
        }
        InterfaceC4380c9 interfaceC4380c92 = s5.c;
        AbstractC4487g4.a(interfaceC4380c92 != null ? interfaceC4380c92.a() : null);
        s5.b = null;
        s5.c = null;
        s5.f6156a = null;
        return Unit.INSTANCE;
    }
}

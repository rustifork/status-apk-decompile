package com.inmobi.media;

import android.content.Context;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.unifiedId.InMobiUnifiedIdService;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.ka, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4605ka extends SuspendLambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6529a;
    public final /* synthetic */ EnumC4539i b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Ref.ObjectRef f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4605ka(EnumC4539i enumC4539i, Context context, boolean z, String str, Ref.ObjectRef objectRef, Continuation continuation) {
        super(1, continuation);
        this.b = enumC4539i;
        this.c = context;
        this.d = z;
        this.e = str;
        this.f = objectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(Ref.ObjectRef objectRef) {
        InMobiSdk.access$onInitCompleted(InMobiSdk.INSTANCE, (Pa) objectRef.element, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(Ref.ObjectRef objectRef) {
        InMobiSdk.access$onInitCompleted(InMobiSdk.INSTANCE, (Pa) objectRef.element, "SDK could not be initialized; an unexpected error was encountered.");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C4605ka(this.b, this.c, this.d, this.e, this.f, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C4605ka) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6529a;
        int i2 = 0;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.b == EnumC4539i.c) {
                    C4619kn c4619kn = C4619kn.f6536a;
                    C4619kn.c(this.c);
                }
                C4619kn c4619kn2 = C4619kn.f6536a;
                C4619kn.a(this.c);
                if (this.d) {
                    Context context = AbstractC4674mk.f6581a;
                    String primaryAccountId = this.e;
                    Intrinsics.checkNotNullParameter(primaryAccountId, "primaryAccountId");
                    Context context2 = AbstractC4674mk.f6581a;
                    if (context2 != null) {
                        ConcurrentHashMap concurrentHashMap = Db.b;
                        Cb.a(context2, "coppa_store").a("im_accid", primaryAccountId, false);
                    }
                }
                Context context3 = AbstractC4674mk.f6581a;
                if (context3 != null) {
                    File file = new File(context3.getFilesDir(), "im_cached_content");
                    if (file.mkdir() || !file.isDirectory()) {
                        Intrinsics.checkNotNullExpressionValue("mk", "TAG");
                    } else {
                        Intrinsics.checkNotNullExpressionValue("mk", "TAG");
                    }
                }
                Context context4 = this.c;
                this.f6529a = 1;
                if (BuildersKt__BuildersKt.runBlocking$default(null, new C4590jn(context4, null), 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            byte b = AbstractC4787qk.f;
            final Ref.ObjectRef objectRef = this.f;
            byte b2 = ((Pa) objectRef.element).c;
            byte b3 = b;
            if (b2 == 1 && b3 == 1) {
                i2 = 2;
            } else if (b2 == 2 && b3 == 2) {
                i2 = 3;
            } else if (b2 == 1) {
                i2 = 1;
            }
            AbstractC4674mk.j = 2;
            AbstractC4364bm.a(new Runnable() { // from class: com.inmobi.media.ka$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C4605ka.a(objectRef);
                }
            });
            C4530hi.f6473a.getClass();
            CoroutineScope coroutineScope = AbstractC4664ma.f;
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C4389ci(null), 3, null);
            if (!C4530hi.j.getAndSet(true)) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C4501gi(null), 3, null);
            }
            Ta ta = Ta.f6183a;
            LinkedHashMap linkedHashMapA = Ta.a(((Pa) this.f.element).f, (short) i2);
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("SdkInitialized", linkedHashMapA, EnumC4704nm.f6602a);
            InMobiUnifiedIdService.push(D7.b);
        } catch (Exception unused) {
            AbstractC4674mk.c = null;
            AbstractC4674mk.f6581a = null;
            AbstractC4674mk.j = 3;
            final Ref.ObjectRef objectRef2 = this.f;
            AbstractC4364bm.a(new Runnable() { // from class: com.inmobi.media.ka$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    C4605ka.b(objectRef2);
                }
            });
        }
        return Unit.INSTANCE;
    }
}

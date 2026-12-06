package com.inmobi.media;

import android.content.Context;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.di, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4417di extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f6398a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4417di(Context context, Continuation continuation) {
        super(2, continuation);
        this.f6398a = context;
    }

    public static final boolean a(String str) {
        Intrinsics.checkNotNull(str);
        return StringsKt.startsWith$default(str, "auto_", false, 2, (Object) null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4417di(this.f6398a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4417di(this.f6398a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            C4530hi c4530hi = C4530hi.f6473a;
            Context context = this.f6398a;
            c4530hi.getClass();
            if (C4530hi.d == null) {
                C4530hi.d = new Rh(context, "pub_signals_store");
            }
            Rh rh = null;
            try {
                Rh rh2 = C4530hi.d;
                if (rh2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefDao");
                    rh2 = null;
                }
                String strA = rh2.a("saved_signals");
                if (strA != null) {
                    JSONObject jSONObject = new JSONObject(strA);
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    Iterator it = SequencesKt.toList(SequencesKt.filterNot(SequencesKt.asSequence(itKeys), new Function1() { // from class: com.inmobi.media.di$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(C4417di.a((String) obj2));
                        }
                    })).iterator();
                    while (it.hasNext()) {
                        jSONObject.remove((String) it.next());
                    }
                    Rh rh3 = C4530hi.d;
                    if (rh3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("prefDao");
                        rh3 = null;
                    }
                    String value = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(value, "toString(...)");
                    rh3.getClass();
                    Intrinsics.checkNotNullParameter("saved_signals", "key");
                    Intrinsics.checkNotNullParameter(value, "value");
                    rh3.f6142a.a("saved_signals", value, true);
                }
            } catch (Exception e) {
                Rh rh4 = C4530hi.d;
                if (rh4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefDao");
                } else {
                    rh = rh4;
                }
                rh.getClass();
                Intrinsics.checkNotNullParameter("saved_signals", "key");
                rh.f6142a.a("saved_signals");
                C4530hi.f6473a.getClass();
                C4530hi.e.a();
                Kc.a((byte) 1, "PubSignals", "Publisher signals could not be reset.");
                Lazy lazy = Ba.f5784a;
                Ba.a(new C4570j3(e));
            }
            C4530hi c4530hi2 = C4530hi.f6473a;
            c4530hi2.getClass();
            C4530hi.b();
            C4530hi.a(c4530hi2);
            C4344b2 c4344b2 = C4530hi.e;
            c4344b2.c = c4344b2.f6347a.invoke();
            C4344b2 c4344b22 = C4530hi.f;
            c4344b22.c = c4344b22.f6347a.invoke();
        } catch (Exception e2) {
            Kc.a((byte) 1, "PubSignals", "Publisher signals could not be reset.");
            Lazy lazy2 = Ba.f5784a;
            U9.a(e2);
        }
        C4530hi.f6473a.getClass();
        C4344b2 c4344b23 = C4530hi.e;
        c4344b23.c = c4344b23.f6347a.invoke();
        C4344b2 c4344b24 = C4530hi.f;
        c4344b24.c = c4344b24.f6347a.invoke();
        return Unit.INSTANCE;
    }
}

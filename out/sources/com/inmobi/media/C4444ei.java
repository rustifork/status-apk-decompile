package com.inmobi.media;

import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ei, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4444ei extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f6415a;
    public int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ SignalsConfig.PublisherConfig d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4444ei(Map map, SignalsConfig.PublisherConfig publisherConfig, Continuation continuation) {
        super(2, continuation);
        this.c = map;
        this.d = publisherConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4444ei(this.c, this.d, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4444ei(this.c, this.d, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0186, code lost:
    
        if (com.inmobi.media.C4530hi.b(r13, r1, r0, r12) == r2) goto L70;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Map signals;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.b;
        try {
        } catch (Exception unused) {
            Kc.a((byte) 1, "PubSignals", "Publisher signals could not be saved due to an Internal Error.");
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = "Received new publisher signals: " + this.c;
            Pair pairB = AbstractC4557ii.b(this.c);
            Map map = (Map) pairB.component1();
            Map map2 = (Map) pairB.component2();
            if (!map.isEmpty()) {
                C4530hi c4530hi = C4530hi.f6473a;
                JSONObject jSONObjectB = AbstractC4557ii.b(AbstractC4557ii.a(AbstractC4557ii.d(MapsKt.plus(AbstractC4557ii.a(c4530hi.c(), C4530hi.d()), map), this.d)), this.d);
                if (jSONObjectB != null) {
                    JSONObject jsonObject = C4530hi.b(c4530hi);
                    Intrinsics.checkNotNullParameter(jSONObjectB, "<this>");
                    Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                    Iterator<String> itKeys = jSONObjectB.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jsonObject.put(next, jSONObjectB.opt(next));
                    }
                    C4530hi c4530hi2 = C4530hi.f6473a;
                    this.f6415a = map2;
                    this.b = 1;
                    if (c4530hi2.a(jsonObject, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            signals = map2;
        } else {
            if (i != 1) {
                if (i != 2 && i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            signals = this.f6415a;
            ResultKt.throwOnFailure(obj);
        }
        if (!signals.isEmpty()) {
            Map map3 = AbstractC4557ii.f6493a;
            Intrinsics.checkNotNullParameter(signals, "signals");
            Set setKeySet = signals.keySet();
            if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    if (!StringsKt.startsWith$default((String) it.next(), "dir_", false, 2, (Object) null)) {
                        Intrinsics.checkNotNullParameter(signals, "signals");
                        Set setKeySet2 = signals.keySet();
                        if (!(setKeySet2 instanceof Collection) || !setKeySet2.isEmpty()) {
                            Iterator it2 = setKeySet2.iterator();
                            while (it2.hasNext()) {
                                if (!StringsKt.startsWith$default((String) it2.next(), "obj_", false, 2, (Object) null)) {
                                    Intrinsics.checkNotNullParameter(signals, "signals");
                                    Set setKeySet3 = signals.keySet();
                                    if (!(setKeySet3 instanceof Collection) || !setKeySet3.isEmpty()) {
                                        Iterator it3 = setKeySet3.iterator();
                                        while (it3.hasNext()) {
                                            if (!StringsKt.startsWith$default((String) it3.next(), "auto_", false, 2, (Object) null)) {
                                                Kc.a((byte) 1, "PubSignals", "Publisher signals could not be saved due to unsupported or mixed keys = " + signals + ". Each call must contain only one type of new flow signals (obj_* or dir_*)");
                                                break;
                                            }
                                        }
                                    }
                                    C4530hi c4530hi3 = C4530hi.f6473a;
                                    SignalsConfig.PublisherConfig publisherConfig = this.d;
                                    this.f6415a = null;
                                    this.b = 4;
                                    if (C4530hi.a(c4530hi3, signals, publisherConfig, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            }
                        }
                        C4530hi c4530hi4 = C4530hi.f6473a;
                        SignalsConfig.PublisherConfig publisherConfig2 = this.d;
                        this.f6415a = null;
                        this.b = 3;
                        if (C4530hi.c(c4530hi4, signals, publisherConfig2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            }
            C4530hi c4530hi5 = C4530hi.f6473a;
            SignalsConfig.PublisherConfig publisherConfig3 = this.d;
            this.f6415a = null;
            this.b = 2;
        }
        return Unit.INSTANCE;
    }
}

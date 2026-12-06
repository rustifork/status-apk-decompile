package com.inmobi.media;

import com.inmobi.media.core.config.models.RootConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes13.dex */
public final class Vi extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6231a;
    public final /* synthetic */ List b;
    public final /* synthetic */ Zi c;
    public final /* synthetic */ String d;
    public final /* synthetic */ RootConfig e;
    public final /* synthetic */ ProducerScope f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Vi(List list, Zi zi, String str, RootConfig rootConfig, ProducerScope producerScope, Continuation continuation) {
        super(2, continuation);
        this.b = list;
        this.c = zi;
        this.d = str;
        this.e = rootConfig;
        this.f = producerScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Vi vi = new Vi(this.b, this.c, this.d, this.e, this.f, continuation);
        vi.f6231a = obj;
        return vi;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Vi) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.f6231a;
        List list = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : list) {
            String str = ((N4) obj2).f6047a;
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add(obj2);
        }
        Zi zi = this.c;
        String str2 = this.d;
        RootConfig rootConfig = this.e;
        ProducerScope producerScope = this.f;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new Ui(zi, (String) entry.getKey(), str2, rootConfig, (List) entry.getValue(), producerScope, null), 3, null);
        }
        return Unit.INSTANCE;
    }
}

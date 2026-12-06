package com.inmobi.media;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: renamed from: com.inmobi.media.xb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4972xb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f6813a;
    public final String b;
    public final Map c;

    public C4972xb(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.f6813a = coroutineScope;
        this.b = "xb";
        this.c = Collections.synchronizedMap(new LinkedHashMap());
    }

    public final void a(final String id, Function2 block) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(block, "block");
        final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.f6813a, null, null, new C4945wb(block, null), 3, null);
        Map jobMap = this.c;
        Intrinsics.checkNotNullExpressionValue(jobMap, "jobMap");
        Object copyOnWriteArrayList = jobMap.get(id);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            jobMap.put(id, copyOnWriteArrayList);
        }
        ((List) copyOnWriteArrayList).add(jobLaunch$default);
        jobLaunch$default.invokeOnCompletion(new Function1() { // from class: com.inmobi.media.xb$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4972xb.a(this.f$0, id, jobLaunch$default, (Throwable) obj);
            }
        });
    }

    public static final Unit a(C4972xb c4972xb, String str, Job job, Throwable th) {
        String tag = c4972xb.b;
        Intrinsics.checkNotNullExpressionValue(tag, "tag");
        List list = (List) c4972xb.c.get(str);
        if (list != null) {
            list.remove(job);
        }
        return Unit.INSTANCE;
    }
}

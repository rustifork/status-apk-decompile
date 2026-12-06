package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.f5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4460f5 implements T4 {
    @Override // com.inmobi.media.T4
    public final void a(Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        synchronized (this) {
            C4629l5 c4629l5 = C4629l5.f6545a;
            Intrinsics.checkNotNullExpressionValue("l5", "access$getTAG$p(...)");
            C4629l5 c4629l52 = C4629l5.f6545a;
            String str = C4629l5.f;
            List<String> skipFields = C4629l5.c().getContextualData().getSkipFields();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(C4659m5.j);
            arrayList.removeAll(skipFields);
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, com.amazon.a.a.o.b.f.f4369a, null, null, 0, null, null, 62, null);
            C4629l5.f = strJoinToString$default;
            if (!Intrinsics.areEqual(strJoinToString$default, str)) {
                c4629l52.f();
            }
            C4629l5.a();
            Unit unit = Unit.INSTANCE;
        }
    }
}

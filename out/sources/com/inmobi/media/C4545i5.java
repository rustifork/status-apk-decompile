package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.core.config.models.Config;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.i5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4545i5 implements T4 {
    @Override // com.inmobi.media.T4
    public final void a(Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        synchronized (this) {
            C4629l5 c4629l5 = C4629l5.f6545a;
            Intrinsics.checkNotNullExpressionValue("l5", "access$getTAG$p(...)");
            C4629l5 c4629l52 = C4629l5.f6545a;
            J4 j4 = AbstractC5020z4.f6856a;
            Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
            J4 j42 = AbstractC5020z4.f6856a;
            C4629l5.e = AbstractC4994y6.a(((SignalsConfig) j42.a(SignalsConfig.class)).getKA());
            Context context = AbstractC4674mk.f6581a;
            if (context != null) {
                Intrinsics.checkNotNullExpressionValue("l5", "TAG");
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db dbA = Cb.a(context, "c_data_store");
                Context context2 = AbstractC4674mk.f6581a;
                int i = 1;
                if (context2 != null) {
                    Db dbA2 = Cb.a(context2, "c_data_store");
                    Intrinsics.checkNotNullParameter("akv", "key");
                    i = dbA2.f5821a.getInt("akv", 1);
                }
                Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
                if (((SignalsConfig) j42.a(SignalsConfig.class)).getVAK() != i) {
                    Intrinsics.checkNotNullExpressionValue("l5", "TAG");
                    Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
                    dbA.a("akv", ((SignalsConfig) j42.a(SignalsConfig.class)).getVAK(), false);
                    c4629l52.f();
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}

package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ꭻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0786 {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static final Map f2127;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final ExecutorService f2128;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final List f2129;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final C0835 f2130;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0952 f2131;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Context f2132;

    static {
        HashMap map = new HashMap();
        map.put(StringFog.decrypt("NRk9GnR/FeIyEi4IaX0MzTUI\n", "W3xJbRsNfqQ=\n"), 1);
        map.put(StringFog.decrypt("l+1Xd8bcX76X7VVN19JfvZfx\n", "8oMhHrSzMdM=\n"), 2);
        map.put(StringFog.decrypt("dYH9l59wf2BclfubjX95bH6J+4o=\n", "HeCP8+gRDQU=\n"), 1);
        map.put(StringFog.decrypt("z1E8rbgnrTDMWAepoD2tMA==\n", "rTRUzM5OwkI=\n"), 2);
        f2127 = Collections.unmodifiableMap(map);
    }

    public C0786(Context context, List list) {
        C0952 c0952 = new C0952();
        C0835 c0835 = new C0835();
        this.f2132 = context;
        this.f2131 = c0952;
        this.f2130 = c0835;
        this.f2129 = Collections.unmodifiableList(new ArrayList(list));
        this.f2128 = Executors.newSingleThreadExecutor();
    }
}

package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5154h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5154h f9201a = new C5154h();
    public static final Regex b = new Regex("<meta\\s+name=[\"']templateName[\"']\\s+content=[\"']([^\"']+)[\"']", RegexOption.IGNORE_CASE);
    public static final int c = 8;

    public final boolean a(String adm) {
        Intrinsics.checkNotNullParameter(adm, "adm");
        return StringsKt.contains((CharSequence) adm, (CharSequence) com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.w.k, true);
    }

    public final boolean b(String adm) {
        Intrinsics.checkNotNullParameter(adm, "adm");
        return StringsKt.contains((CharSequence) adm, (CharSequence) "<VAST", true);
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j c(String adm) {
        Intrinsics.checkNotNullParameter(adm, "adm");
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j jVarE = e(adm);
        return jVarE == null ? d(adm) : jVarE;
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j d(String str) {
        return b(str) ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.f9826a : a(str) ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.b : com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.c;
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j e(String str) {
        List<String> groupValues;
        String str2;
        MatchResult matchResultFind$default = Regex.find$default(b, str, 0, 2, null);
        if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str2 = groupValues.get(1)) == null) {
            return null;
        }
        if (StringsKt.startsWith(str2, "video", true)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.d;
        }
        if (StringsKt.equals(str2, "mraid", true)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.e;
        }
        if (StringsKt.equals(str2, "static", true)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.f;
        }
        MetricsRecorder.INSTANCE.withNoMediation().recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.Y.c()).withTag("template_name", str2));
        return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.f;
    }
}

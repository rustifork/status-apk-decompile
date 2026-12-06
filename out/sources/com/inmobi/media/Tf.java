package com.inmobi.media;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Tf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final IntRange f6187a = RangesKt.until(TTAdConstant.DOWNLOAD_URL_CODE, 600);
    public static final IntRange b = RangesKt.until(300, 500);

    public static final String a(String url, Map map) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (map == null) {
            return url;
        }
        return url + (StringsKt.contains$default((CharSequence) url, (CharSequence) "?", false, 2, (Object) null) ? new StringBuilder("&") : new StringBuilder("?")).append(CollectionsKt.joinToString$default(map.entrySet(), "&", null, null, 0, null, new Function1() { // from class: com.inmobi.media.Tf$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Tf.a((Map.Entry) obj);
            }
        }, 30, null)).toString();
    }

    public static final CharSequence a(Map.Entry entry) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        String str = (String) entry.getKey();
        String str2 = (String) entry.getValue();
        Charset charset = Charsets.UTF_8;
        return URLEncoder.encode(str, charset.name()) + com.amazon.a.a.o.b.f.b + URLEncoder.encode(str2, charset.name());
    }
}

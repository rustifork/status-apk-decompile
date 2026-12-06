package com.posthog.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogFeatureFlagCalledCache.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003H\u0000\u001a\u001c\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b2\u0006\u0010\t\u001a\u00020\u0001H\u0002¨\u0006\n"}, d2 = {"canonicalGroupsRepr", "", "groups", "", "appendEscaped", "", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "value", "posthog"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PostHogFeatureFlagCalledCacheKt {
    public static final String canonicalGroupsRepr(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : CollectionsKt.sorted(map.keySet())) {
            appendEscaped(sb, str);
            sb.append('=');
            String str2 = map.get(str);
            if (str2 == null) {
                str2 = "";
            }
            appendEscaped(sb, str2);
            sb.append(';');
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private static final void appendEscaped(StringBuilder sb, String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == ';' || cCharAt == '=' || cCharAt == '\\') {
                sb.append('\\').append(cCharAt);
            } else {
                sb.append(cCharAt);
            }
        }
    }
}

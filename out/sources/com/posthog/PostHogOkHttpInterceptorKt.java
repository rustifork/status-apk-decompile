package com.posthog;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import okhttp3.Request;

/* JADX INFO: compiled from: PostHogOkHttpInterceptor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\u001a2\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0002\u001a \u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"POSTHOG_DISTINCT_ID_HEADER", "", "POSTHOG_SESSION_ID_HEADER", "addTracingHeadersToRequest", "Lokhttp3/Request;", "request", "hostnames", "", "distinctId", "sessionId", "normalizeTracingHeaderHostnames", "", "posthog"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PostHogOkHttpInterceptorKt {
    private static final String POSTHOG_DISTINCT_ID_HEADER = "X-POSTHOG-DISTINCT-ID";
    private static final String POSTHOG_SESSION_ID_HEADER = "X-POSTHOG-SESSION-ID";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Request addTracingHeadersToRequest(Request request, List<String> list, String str, String str2) {
        Set<String> setNormalizeTracingHeaderHostnames;
        String str3 = str2;
        if (((str3 != null && !StringsKt.isBlank(str3)) || !StringsKt.isBlank(str)) && (setNormalizeTracingHeaderHostnames = normalizeTracingHeaderHostnames(list)) != null && !setNormalizeTracingHeaderHostnames.isEmpty()) {
            String lowerCase = request.url().host().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (setNormalizeTracingHeaderHostnames.contains(lowerCase)) {
                Request.Builder builderNewBuilder = request.newBuilder();
                if (str3 != null && !StringsKt.isBlank(str3)) {
                    builderNewBuilder.header(POSTHOG_SESSION_ID_HEADER, str2);
                }
                if (!StringsKt.isBlank(str)) {
                    builderNewBuilder.header(POSTHOG_DISTINCT_ID_HEADER, str);
                }
                return builderNewBuilder.build();
            }
        }
        return request;
    }

    private static final Set<String> normalizeTracingHeaderHostnames(List<String> list) {
        Sequence sequenceAsSequence;
        Sequence map;
        Sequence sequenceFilter;
        if (list == null || (sequenceAsSequence = CollectionsKt.asSequence(list)) == null || (map = SequencesKt.map(sequenceAsSequence, new Function1() { // from class: com.posthog.PostHogOkHttpInterceptorKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostHogOkHttpInterceptorKt.normalizeTracingHeaderHostnames$lambda$0((String) obj);
            }
        })) == null || (sequenceFilter = SequencesKt.filter(map, new Function1() { // from class: com.posthog.PostHogOkHttpInterceptorKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PostHogOkHttpInterceptorKt.normalizeTracingHeaderHostnames$lambda$1((String) obj));
            }
        })) == null) {
            return null;
        }
        return SequencesKt.toSet(sequenceFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String normalizeTracingHeaderHostnames$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String lowerCase = StringsKt.trim((CharSequence) it).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean normalizeTracingHeaderHostnames$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() > 0;
    }
}

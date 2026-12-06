package com.posthog.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogContext.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"personPropertiesContext", "", "", "", "Lcom/posthog/internal/PostHogContext;", "posthog"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PostHogContextKt {
    public static final Map<String, Object> personPropertiesContext(PostHogContext postHogContext) {
        Intrinsics.checkNotNullParameter(postHogContext, "<this>");
        Map<String, Object> sdkInfo = postHogContext.getSdkInfo();
        Map<String, Object> staticContext = postHogContext.getStaticContext();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = staticContext.get("$app_version");
        if (obj != null) {
            linkedHashMap.put("$app_version", obj);
        }
        Object obj2 = staticContext.get("$app_build");
        if (obj2 != null) {
            linkedHashMap.put("$app_build", obj2);
        }
        Object obj3 = staticContext.get("$app_namespace");
        if (obj3 != null) {
            linkedHashMap.put("$app_namespace", obj3);
        }
        Object obj4 = staticContext.get("$os_name");
        if (obj4 != null) {
            linkedHashMap.put("$os_name", obj4);
        }
        Object obj5 = staticContext.get("$os_version");
        if (obj5 != null) {
            linkedHashMap.put("$os_version", obj5);
        }
        Object obj6 = staticContext.get("$device_type");
        if (obj6 != null) {
            linkedHashMap.put("$device_type", obj6);
        }
        Object obj7 = sdkInfo.get("$lib");
        if (obj7 != null) {
            linkedHashMap.put("$lib", obj7);
        }
        Object obj8 = sdkInfo.get("$lib_version");
        if (obj8 != null) {
            linkedHashMap.put("$lib_version", obj8);
        }
        return linkedHashMap;
    }
}

package com.posthog.internal;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.posthog.PostHogConfig;
import com.posthog.logs.PostHogLogsConfig;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: EndpointSpec.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0000\u001a\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0000\u001a\u001c\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u000f"}, d2 = {"DEFAULT_EVENTS_RETRYABLE_STATUS_CODES", "", "", "getDEFAULT_EVENTS_RETRYABLE_STATUS_CODES", "()Ljava/util/Set;", "isEventsRetriableStatusCode", "", "code", "isLogsRetriableStatusCode", "buildLogsResourceAttributes", "", "", "", "config", "Lcom/posthog/PostHogConfig;", "posthog"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class EndpointSpecKt {
    private static final Set<Integer> DEFAULT_EVENTS_RETRYABLE_STATUS_CODES = SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(TTAdConstant.DOWNLOAD_URL_CODE), Integer.valueOf(CommonGatewayClient.CODE_TOO_MANY_REQUESTS), 500, 502, 503, 504});

    public static final boolean isLogsRetriableStatusCode(int i) {
        if (i == 408 || i == 429) {
            return true;
        }
        return 500 <= i && i < 600;
    }

    public static final Set<Integer> getDEFAULT_EVENTS_RETRYABLE_STATUS_CODES() {
        return DEFAULT_EVENTS_RETRYABLE_STATUS_CODES;
    }

    public static final boolean isEventsRetriableStatusCode(int i) {
        return DEFAULT_EVENTS_RETRYABLE_STATUS_CODES.contains(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Object> buildLogsResourceAttributes(PostHogConfig postHogConfig) {
        PostHogLogsConfig logs = postHogConfig.getLogs();
        PostHogContext context = postHogConfig.getContext();
        String str = null;
        Map<String, Object> staticContext = context != null ? context.getStaticContext() : null;
        if (staticContext == null) {
            staticContext = MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(logs.getResourceAttributes());
        Object obj = staticContext.get("$os_name");
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 != null) {
            linkedHashMap.put("os.name", str2);
        }
        Object obj2 = staticContext.get("$os_version");
        String str3 = obj2 instanceof String ? (String) obj2 : null;
        if (str3 != null) {
            linkedHashMap.put("os.version", str3);
        }
        String serviceName = logs.getServiceName();
        if (serviceName == null) {
            Object obj3 = staticContext.get("$app_namespace");
            serviceName = obj3 instanceof String ? (String) obj3 : null;
            if (serviceName == null) {
                serviceName = "unknown_service";
            }
        }
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        linkedHashMap2.put("service.name", serviceName);
        String serviceVersion = logs.getServiceVersion();
        if (serviceVersion == null) {
            Object obj4 = staticContext.get("$app_version");
            if (obj4 instanceof String) {
                str = (String) obj4;
            }
        } else {
            str = serviceVersion;
        }
        if (str != null) {
            linkedHashMap2.put("service.version", str);
        }
        String environment = logs.getEnvironment();
        if (environment != null) {
            linkedHashMap2.put("deployment.environment", environment);
        }
        return linkedHashMap2;
    }
}

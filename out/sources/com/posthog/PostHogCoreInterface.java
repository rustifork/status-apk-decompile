package com.posthog;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogCoreInterface.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0004H&¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H&J@\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\rH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0013H&J\u0012\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0013H&¨\u0006\u0016"}, d2 = {"Lcom/posthog/PostHogCoreInterface;", "", "setup", "", "T", "Lcom/posthog/PostHogConfig;", "config", "(Lcom/posthog/PostHogConfig;)V", "close", "identify", "distinctId", "", "userProperties", "", "userPropertiesSetOnce", "flush", "optIn", "optOut", "isOptOut", "", "debug", "enable", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogCoreInterface {
    void close();

    void debug(boolean enable);

    void flush();

    void identify(String distinctId, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce);

    boolean isOptOut();

    void optIn();

    void optOut();

    <T extends PostHogConfig> void setup(T config);

    /* JADX INFO: compiled from: PostHogCoreInterface.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void identify$default(PostHogCoreInterface postHogCoreInterface, String str, Map map, Map map2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: identify");
            }
            if ((i & 2) != 0) {
                map = null;
            }
            if ((i & 4) != 0) {
                map2 = null;
            }
            postHogCoreInterface.identify(str, map, map2);
        }

        public static /* synthetic */ void debug$default(PostHogCoreInterface postHogCoreInterface, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: debug");
            }
            if ((i & 1) != 0) {
                z = true;
            }
            postHogCoreInterface.debug(z);
        }
    }
}

package com.posthog.android.internal;

import android.content.Context;
import com.posthog.android.PostHogAndroidConfig;
import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogMetaPropertiesApplier.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u0010"}, d2 = {"Lcom/posthog/android/internal/PostHogMetaPropertiesApplier;", "", "<init>", "()V", "loadMetaProperties", "", "Ljava/util/Properties;", "context", "Landroid/content/Context;", "config", "Lcom/posthog/android/PostHogAndroidConfig;", "applyToConfig", "", "releaseIdentifierFallback", "", "Companion", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogMetaPropertiesApplier {
    private static final String POSTHOG_META_PROPERTIES_OUTPUT = "posthog-meta.properties";
    private static final String POSTHOG_PROGUARD_MAPPING_MAP_ID_PROPERTY = "io.posthog.proguard.mapid";

    private final List<Properties> loadMetaProperties(Context context, PostHogAndroidConfig config) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(context.getAssets().open(POSTHOG_META_PROPERTIES_OUTPUT));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                List<Properties> listListOf = CollectionsKt.listOf(properties);
                CloseableKt.closeFinally(bufferedInputStream, null);
                return listListOf;
            } finally {
            }
        } catch (FileNotFoundException unused) {
            return null;
        } catch (Throwable th) {
            config.getLogger().log("Failed reading the meta properties: " + th + '.');
            return null;
        }
    }

    public final void applyToConfig(Context context, PostHogAndroidConfig config, String releaseIdentifierFallback) {
        List<Properties> list;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(releaseIdentifierFallback, "releaseIdentifierFallback");
        List<Properties> listLoadMetaProperties = loadMetaProperties(context, config);
        String releaseIdentifier = config.getReleaseIdentifier();
        if ((releaseIdentifier != null && releaseIdentifier.length() != 0) || (list = listLoadMetaProperties) == null || list.isEmpty()) {
            config.getLogger().log("releaseIdentifier not found, using fallback: " + releaseIdentifierFallback);
            config.setReleaseIdentifier(releaseIdentifierFallback);
            return;
        }
        Iterator<Properties> it = listLoadMetaProperties.iterator();
        while (it.hasNext()) {
            String property = it.next().getProperty(POSTHOG_PROGUARD_MAPPING_MAP_ID_PROPERTY);
            String str = property;
            if (str != null && str.length() != 0) {
                config.getLogger().log("releaseIdentifier found: " + property);
                config.setReleaseIdentifier(property);
                return;
            }
        }
    }
}

package com.posthog.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.hermes.intl.Constants;
import com.google.gson.reflect.TypeToken;
import com.posthog.FeatureFlagResult;
import com.posthog.PostHogConfig;
import com.posthog.PostHogOnFeatureFlags;
import com.posthog.internal.PostHogFeatureFlagsInterface;
import com.posthog.internal.PostHogPreferences;
import com.posthog.surveys.Survey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PostHogRemoteConfig.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\u0002\u008a\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ2\u00108\u001a\u00020,2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00150!2\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00150!H\u0002J\u001c\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=2\b\u0010>\u001a\u0004\u0018\u00010=H\u0002JF\u0010?\u001a\u00020;2\u0006\u0010@\u001a\u00020\u001d2\b\u0010A\u001a\u0004\u0018\u00010\u001d2\u0014\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=J\b\u0010C\u001a\u00020;H\u0002J\u0012\u0010D\u001a\u00020;2\b\u0010(\u001a\u0004\u0018\u00010\u0015H\u0002J\u0019\u0010E\u001a\u0004\u0018\u0001032\b\u0010F\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0002\u0010GJ\u001a\u0010H\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001062\b\u0010I\u001a\u0004\u0018\u00010\u0015H\u0002J\u0019\u0010J\u001a\u0004\u0018\u00010&2\b\u0010F\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0002\u0010KJ\b\u0010L\u001a\u00020;H\u0002J\u001c\u0010M\u001a\u00020;2\b\u00109\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010N\u001a\u00020,H\u0002J\b\u0010O\u001a\u00020;H\u0002J\u001c\u0010P\u001a\u00020;2\b\u0010Q\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010N\u001a\u00020,H\u0002J\b\u0010R\u001a\u00020;H\u0002J\b\u0010S\u001a\u00020;H\u0002J\b\u0010T\u001a\u00020;H\u0002J\u001c\u0010U\u001a\u00020;2\b\u0010V\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010N\u001a\u00020,H\u0002J\b\u0010W\u001a\u00020;H\u0002J\b\u0010X\u001a\u00020;H\u0002J\u0006\u0010Y\u001a\u00020,J\u0006\u0010Z\u001a\u00020,J\u0006\u0010[\u001a\u00020,JN\u0010\\\u001a\u00020;2\u0006\u0010@\u001a\u00020\u001d2\b\u0010A\u001a\u0004\u0018\u00010\u001d2\u0014\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\b\u0010<\u001a\u0004\u0018\u00010=2\b\u0010>\u001a\u0004\u0018\u00010=2\b\b\u0002\u0010]\u001a\u00020,H\u0002JF\u0010^\u001a\u00020;2\u0006\u0010@\u001a\u00020\u001d2\b\u0010A\u001a\u0004\u0018\u00010\u001d2\u0014\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=J\b\u0010_\u001a\u00020;H\u0002J\b\u0010`\u001a\u00020;H\u0002J\b\u0010a\u001a\u00020;H\u0002J.\u0010b\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00150!2\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010!H\u0002J\u0010\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020dH\u0002J\b\u0010f\u001a\u00020;H\u0002Jn\u0010g\u001a\u0004\u0018\u00010h2\u0006\u0010i\u001a\u00020\u001d2\b\u0010@\u001a\u0004\u0018\u00010\u001d2\u0014\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\u0016\u0010j\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010!2\"\u0010k\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00150!\u0018\u00010!H\u0016J\u0080\u0001\u0010l\u001a\u0004\u0018\u00010\u00152\u0006\u0010i\u001a\u00020\u001d2\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u001d2\u0016\b\u0002\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\u0018\b\u0002\u0010j\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010!2$\b\u0002\u0010k\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00150!\u0018\u00010!J\u0080\u0001\u0010n\u001a\u0004\u0018\u00010\u00152\u0006\u0010i\u001a\u00020\u001d2\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u001d2\u0016\b\u0002\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\u0018\b\u0002\u0010j\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010!2$\b\u0002\u0010k\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00150!\u0018\u00010!Jr\u0010o\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0015\u0018\u00010!2\b\u0010@\u001a\u0004\u0018\u00010\u001d2\u0014\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\u0016\u0010j\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010!2\"\u0010k\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00150!\u0018\u00010!H\u0016J\u000e\u0010p\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010)J\u0006\u0010q\u001a\u00020,J\u000e\u0010r\u001a\u00020,2\u0006\u0010s\u001a\u00020\u001dJ\r\u0010t\u001a\u0004\u0018\u000103¢\u0006\u0002\u0010uJ\u000e\u0010v\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u000106J\r\u0010w\u001a\u0004\u0018\u00010&¢\u0006\u0002\u0010xJf\u0010y\u001a\u0004\u0018\u00010\u001d2\b\u0010@\u001a\u0004\u0018\u00010\u001d2\u0014\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\u0016\u0010j\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010!2\"\u0010k\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00150!\u0018\u00010!H\u0016Jk\u0010z\u001a\u0004\u0018\u00010&2\b\u0010@\u001a\u0004\u0018\u00010\u001d2\u0014\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\u0016\u0010j\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010!2\"\u0010k\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00150!\u0018\u00010!H\u0016¢\u0006\u0002\u0010{J\u0010\u0010|\u001a\u0004\u0018\u00010}2\u0006\u0010i\u001a\u00020\u001dJ\u000e\u0010~\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)J\b\u0010\u007f\u001a\u00020;H\u0002J\u001c\u0010\u0080\u0001\u001a\u00020;2\u0013\u0010\u0081\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00150!J\u0007\u0010\u0082\u0001\u001a\u00020;J$\u0010\u0083\u0001\u001a\u00020;2\u0007\u0010\u0084\u0001\u001a\u00020\u001d2\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00150!J\u0014\u0010\u0085\u0001\u001a\u00020;2\u000b\b\u0002\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u001dJ\u0015\u0010\u0086\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00150!H\u0007J!\u0010\u0087\u0001\u001a\u001a\u0012\u0004\u0012\u00020\u001d\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00150!0!H\u0002J\t\u0010\u0088\u0001\u001a\u00020;H\u0002J\t\u0010\u0089\u0001\u001a\u00020;H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00150\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u001f\u001a\u001a\u0012\u0004\u0012\u00020\u001d\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00150\u001c0\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0015\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0015\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0004\n\u0002\u0010'R\u0016\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0004\n\u0002\u00104R\u0016\u00105\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00107\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0004\n\u0002\u0010'¨\u0006\u008b\u0001"}, d2 = {"Lcom/posthog/internal/PostHogRemoteConfig;", "Lcom/posthog/internal/PostHogFeatureFlagsInterface;", "config", "Lcom/posthog/PostHogConfig;", "api", "Lcom/posthog/internal/PostHogApi;", "executor", "Ljava/util/concurrent/ExecutorService;", "defaultPersonPropertiesProvider", "Lcom/posthog/internal/PostHogDefaultPersonPropertiesProvider;", "featureFlagCalledProvider", "Lcom/posthog/internal/PostHogFeatureFlagCalledProvider;", "onRemoteConfigLoaded", "Lcom/posthog/internal/PostHogOnRemoteConfigLoaded;", "<init>", "(Lcom/posthog/PostHogConfig;Lcom/posthog/internal/PostHogApi;Ljava/util/concurrent/ExecutorService;Lcom/posthog/internal/PostHogDefaultPersonPropertiesProvider;Lcom/posthog/internal/PostHogFeatureFlagCalledProvider;Lcom/posthog/internal/PostHogOnRemoteConfigLoaded;)V", "isLoadingFeatureFlags", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isLoadingRemoteConfig", "pendingFeatureFlagsReload", "pendingFeatureFlagsLock", "", "pendingFeatureFlagsRequest", "Lcom/posthog/internal/PostHogRemoteConfig$PendingFeatureFlagsRequest;", "featureFlagsLock", "remoteConfigLock", "personPropertiesForFlagsLock", "personPropertiesForFlags", "", "", "groupPropertiesForFlagsLock", "groupPropertiesForFlags", "featureFlags", "", "featureFlagPayloads", "flags", "requestId", "evaluatedAt", "", "Ljava/lang/Long;", "surveys", "", "Lcom/posthog/surveys/Survey;", "isFeatureFlagsLoaded", "", "sessionReplayFlagActive", "hasSurveys", "autoCaptureExceptions", "consoleLogRecordingEnabled", "captureNetworkTiming", "sessionRecordingSampleRate", "", "Ljava/lang/Double;", "sessionRecordingEventTriggers", "", "sessionRecordingMinimumDurationMs", "isRecordingActive", "sessionRecording", "runOnFeatureFlagsCallbacks", "", "internalOnFeatureFlags", "Lcom/posthog/PostHogOnFeatureFlags;", "onFeatureFlags", "loadRemoteConfig", "distinctId", "anonymousId", "groups", "clearSurveys", "processSurveys", "parseSampleRate", "raw", "(Ljava/lang/Object;)Ljava/lang/Double;", "parseEventTriggers", "eventTriggers", "parseMinimumDurationMs", "(Ljava/lang/Object;)Ljava/lang/Long;", "reevaluateSessionReplayFromCachedConfig", "processSessionRecordingConfig", "persist", "clearErrorTracking", "processErrorTrackingConfig", "errorTracking", "preloadErrorTrackingConfig", "reevaluateErrorTrackingFromCachedConfig", "clearCapturePerformance", "processCapturePerformanceConfig", "capturePerformance", "preloadCapturePerformanceConfig", "reevaluateCapturePerformanceFromCachedConfig", "isAutocaptureExceptionsEnabled", "isConsoleLogRecordingEnabled", "isCaptureNetworkTimingEnabled", "executeFeatureFlags", "notifyRemoteConfigLoaded", "loadFeatureFlags", "preloadSurveys", "preloadSessionRecordingConfig", "loadFeatureFlagsFromCache", "normalizePayloads", "normalizeFlagsResponse", "Lcom/posthog/internal/PostHogFlagsResponse;", "flagsResponse", "loadFeatureFlagsFromCacheIfNeeded", "getFeatureFlagResult", "Lcom/posthog/FeatureFlagResult;", "key", "personProperties", "groupProperties", "getFeatureFlag", "defaultValue", "getFeatureFlagPayload", "getFeatureFlags", "getActiveFeatureFlagKeys", "isSessionReplayFlagActive", "makeSamplingDecision", "sessionId", "getSessionRecordingSampleRate", "()Ljava/lang/Double;", "getEventTriggers", "getRecordingMinimumDurationMs", "()Ljava/lang/Long;", "getRequestId", "getEvaluatedAt", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Ljava/lang/Long;", "getFlagDetails", "Lcom/posthog/internal/FeatureFlag;", "getSurveys", "clearFlags", "setPersonPropertiesForFlags", "userProperties", "resetPersonPropertiesForFlags", "setGroupPropertiesForFlags", "type", "resetGroupPropertiesForFlags", "getPersonPropertiesForFlags", "getGroupPropertiesForFlags", "loadCachedPropertiesForFlags", "clear", "PendingFeatureFlagsRequest", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogRemoteConfig implements PostHogFeatureFlagsInterface {
    private final PostHogApi api;
    private volatile boolean autoCaptureExceptions;
    private volatile boolean captureNetworkTiming;
    private final PostHogConfig config;
    private volatile boolean consoleLogRecordingEnabled;
    private final PostHogDefaultPersonPropertiesProvider defaultPersonPropertiesProvider;
    private Long evaluatedAt;
    private final ExecutorService executor;
    private final PostHogFeatureFlagCalledProvider featureFlagCalledProvider;
    private Map<String, ? extends Object> featureFlagPayloads;
    private Map<String, ? extends Object> featureFlags;
    private final Object featureFlagsLock;
    private Map<String, ? extends Object> flags;
    private Map<String, Map<String, Object>> groupPropertiesForFlags;
    private final Object groupPropertiesForFlagsLock;
    private volatile boolean hasSurveys;
    private volatile boolean isFeatureFlagsLoaded;
    private AtomicBoolean isLoadingFeatureFlags;
    private AtomicBoolean isLoadingRemoteConfig;
    private final PostHogOnRemoteConfigLoaded onRemoteConfigLoaded;
    private final Object pendingFeatureFlagsLock;
    private AtomicBoolean pendingFeatureFlagsReload;
    private PendingFeatureFlagsRequest pendingFeatureFlagsRequest;
    private Map<String, Object> personPropertiesForFlags;
    private final Object personPropertiesForFlagsLock;
    private final Object remoteConfigLock;
    private String requestId;
    private volatile Set<String> sessionRecordingEventTriggers;
    private volatile Long sessionRecordingMinimumDurationMs;
    private volatile Double sessionRecordingSampleRate;
    private volatile boolean sessionReplayFlagActive;
    private List<Survey> surveys;

    @Override // com.posthog.internal.PostHogFeatureFlagsInterface
    public FeatureFlag getFeatureFlagDetails(String str, String str2, Map<String, String> map, Map<String, ? extends Object> map2, Map<String, ? extends Map<String, ? extends Object>> map3) {
        return PostHogFeatureFlagsInterface.DefaultImpls.getFeatureFlagDetails(this, str, str2, map, map2, map3);
    }

    @Override // com.posthog.internal.PostHogFeatureFlagsInterface
    public String getFeatureFlagError(String str, String str2, Map<String, String> map, Map<String, ? extends Object> map2, Map<String, ? extends Map<String, ? extends Object>> map3) {
        return PostHogFeatureFlagsInterface.DefaultImpls.getFeatureFlagError(this, str, str2, map, map2, map3);
    }

    @Override // com.posthog.internal.PostHogFeatureFlagsInterface
    public void shutDown() {
        PostHogFeatureFlagsInterface.DefaultImpls.shutDown(this);
    }

    public PostHogRemoteConfig(PostHogConfig config, PostHogApi api, ExecutorService executor, PostHogDefaultPersonPropertiesProvider defaultPersonPropertiesProvider, PostHogFeatureFlagCalledProvider featureFlagCalledProvider, PostHogOnRemoteConfigLoaded postHogOnRemoteConfigLoaded) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(defaultPersonPropertiesProvider, "defaultPersonPropertiesProvider");
        Intrinsics.checkNotNullParameter(featureFlagCalledProvider, "featureFlagCalledProvider");
        this.config = config;
        this.api = api;
        this.executor = executor;
        this.defaultPersonPropertiesProvider = defaultPersonPropertiesProvider;
        this.featureFlagCalledProvider = featureFlagCalledProvider;
        this.onRemoteConfigLoaded = postHogOnRemoteConfigLoaded;
        this.isLoadingFeatureFlags = new AtomicBoolean(false);
        this.isLoadingRemoteConfig = new AtomicBoolean(false);
        this.pendingFeatureFlagsReload = new AtomicBoolean(false);
        this.pendingFeatureFlagsLock = new Object();
        this.featureFlagsLock = new Object();
        this.remoteConfigLock = new Object();
        this.personPropertiesForFlagsLock = new Object();
        this.personPropertiesForFlags = new LinkedHashMap();
        this.groupPropertiesForFlagsLock = new Object();
        this.groupPropertiesForFlags = new LinkedHashMap();
        this.consoleLogRecordingEnabled = true;
        this.captureNetworkTiming = true;
        preloadSessionRecordingConfig();
        preloadSurveys();
        preloadErrorTrackingConfig();
        preloadCapturePerformanceConfig();
        loadCachedPropertiesForFlags();
    }

    public /* synthetic */ PostHogRemoteConfig(PostHogConfig postHogConfig, PostHogApi postHogApi, ExecutorService executorService, PostHogDefaultPersonPropertiesProvider postHogDefaultPersonPropertiesProvider, PostHogFeatureFlagCalledProvider postHogFeatureFlagCalledProvider, PostHogOnRemoteConfigLoaded postHogOnRemoteConfigLoaded, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(postHogConfig, postHogApi, executorService, (i & 8) != 0 ? new PostHogDefaultPersonPropertiesProvider() { // from class: com.posthog.internal.PostHogRemoteConfig$$ExternalSyntheticLambda1
            @Override // com.posthog.internal.PostHogDefaultPersonPropertiesProvider
            public final Map getDefaultPersonProperties() {
                return MapsKt.emptyMap();
            }
        } : postHogDefaultPersonPropertiesProvider, (i & 16) != 0 ? new PostHogFeatureFlagCalledProvider() { // from class: com.posthog.internal.PostHogRemoteConfig$$ExternalSyntheticLambda2
            @Override // com.posthog.internal.PostHogFeatureFlagCalledProvider
            public final void onFeatureFlagCalled(String str, Object obj) {
                Intrinsics.checkNotNullParameter(str, "<unused var>");
            }
        } : postHogFeatureFlagCalledProvider, (i & 32) != 0 ? null : postHogOnRemoteConfigLoaded);
    }

    /* JADX INFO: compiled from: PostHogRemoteConfig.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003JO\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, d2 = {"Lcom/posthog/internal/PostHogRemoteConfig$PendingFeatureFlagsRequest;", "", "distinctId", "", "anonymousId", "groups", "", "internalOnFeatureFlags", "Lcom/posthog/PostHogOnFeatureFlags;", "onFeatureFlags", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/posthog/PostHogOnFeatureFlags;Lcom/posthog/PostHogOnFeatureFlags;)V", "getDistinctId", "()Ljava/lang/String;", "getAnonymousId", "getGroups", "()Ljava/util/Map;", "getInternalOnFeatureFlags", "()Lcom/posthog/PostHogOnFeatureFlags;", "getOnFeatureFlags", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class PendingFeatureFlagsRequest {
        private final String anonymousId;
        private final String distinctId;
        private final Map<String, String> groups;
        private final PostHogOnFeatureFlags internalOnFeatureFlags;
        private final PostHogOnFeatureFlags onFeatureFlags;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PendingFeatureFlagsRequest copy$default(PendingFeatureFlagsRequest pendingFeatureFlagsRequest, String str, String str2, Map map, PostHogOnFeatureFlags postHogOnFeatureFlags, PostHogOnFeatureFlags postHogOnFeatureFlags2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pendingFeatureFlagsRequest.distinctId;
            }
            if ((i & 2) != 0) {
                str2 = pendingFeatureFlagsRequest.anonymousId;
            }
            if ((i & 4) != 0) {
                map = pendingFeatureFlagsRequest.groups;
            }
            if ((i & 8) != 0) {
                postHogOnFeatureFlags = pendingFeatureFlagsRequest.internalOnFeatureFlags;
            }
            if ((i & 16) != 0) {
                postHogOnFeatureFlags2 = pendingFeatureFlagsRequest.onFeatureFlags;
            }
            PostHogOnFeatureFlags postHogOnFeatureFlags3 = postHogOnFeatureFlags2;
            Map map2 = map;
            return pendingFeatureFlagsRequest.copy(str, str2, map2, postHogOnFeatureFlags, postHogOnFeatureFlags3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDistinctId() {
            return this.distinctId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAnonymousId() {
            return this.anonymousId;
        }

        public final Map<String, String> component3() {
            return this.groups;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PostHogOnFeatureFlags getInternalOnFeatureFlags() {
            return this.internalOnFeatureFlags;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final PostHogOnFeatureFlags getOnFeatureFlags() {
            return this.onFeatureFlags;
        }

        public final PendingFeatureFlagsRequest copy(String distinctId, String anonymousId, Map<String, String> groups, PostHogOnFeatureFlags internalOnFeatureFlags, PostHogOnFeatureFlags onFeatureFlags) {
            Intrinsics.checkNotNullParameter(distinctId, "distinctId");
            return new PendingFeatureFlagsRequest(distinctId, anonymousId, groups, internalOnFeatureFlags, onFeatureFlags);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingFeatureFlagsRequest)) {
                return false;
            }
            PendingFeatureFlagsRequest pendingFeatureFlagsRequest = (PendingFeatureFlagsRequest) other;
            return Intrinsics.areEqual(this.distinctId, pendingFeatureFlagsRequest.distinctId) && Intrinsics.areEqual(this.anonymousId, pendingFeatureFlagsRequest.anonymousId) && Intrinsics.areEqual(this.groups, pendingFeatureFlagsRequest.groups) && Intrinsics.areEqual(this.internalOnFeatureFlags, pendingFeatureFlagsRequest.internalOnFeatureFlags) && Intrinsics.areEqual(this.onFeatureFlags, pendingFeatureFlagsRequest.onFeatureFlags);
        }

        public int hashCode() {
            int iHashCode = this.distinctId.hashCode() * 31;
            String str = this.anonymousId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Map<String, String> map = this.groups;
            int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
            PostHogOnFeatureFlags postHogOnFeatureFlags = this.internalOnFeatureFlags;
            int iHashCode4 = (iHashCode3 + (postHogOnFeatureFlags == null ? 0 : postHogOnFeatureFlags.hashCode())) * 31;
            PostHogOnFeatureFlags postHogOnFeatureFlags2 = this.onFeatureFlags;
            return iHashCode4 + (postHogOnFeatureFlags2 != null ? postHogOnFeatureFlags2.hashCode() : 0);
        }

        public String toString() {
            return "PendingFeatureFlagsRequest(distinctId=" + this.distinctId + ", anonymousId=" + this.anonymousId + ", groups=" + this.groups + ", internalOnFeatureFlags=" + this.internalOnFeatureFlags + ", onFeatureFlags=" + this.onFeatureFlags + ')';
        }

        public PendingFeatureFlagsRequest(String distinctId, String str, Map<String, String> map, PostHogOnFeatureFlags postHogOnFeatureFlags, PostHogOnFeatureFlags postHogOnFeatureFlags2) {
            Intrinsics.checkNotNullParameter(distinctId, "distinctId");
            this.distinctId = distinctId;
            this.anonymousId = str;
            this.groups = map;
            this.internalOnFeatureFlags = postHogOnFeatureFlags;
            this.onFeatureFlags = postHogOnFeatureFlags2;
        }

        public final String getDistinctId() {
            return this.distinctId;
        }

        public final String getAnonymousId() {
            return this.anonymousId;
        }

        public final Map<String, String> getGroups() {
            return this.groups;
        }

        public final PostHogOnFeatureFlags getInternalOnFeatureFlags() {
            return this.internalOnFeatureFlags;
        }

        public final PostHogOnFeatureFlags getOnFeatureFlags() {
            return this.onFeatureFlags;
        }
    }

    private final boolean isRecordingActive(Map<String, ? extends Object> featureFlags, Map<String, ? extends Object> sessionRecording) {
        Object obj;
        String str;
        Object obj2 = sessionRecording.get("linkedFlag");
        boolean zAreEqual = false;
        if (obj2 instanceof String) {
            obj = featureFlags.get(obj2);
            str = (String) obj2;
            if (obj instanceof Boolean) {
                zAreEqual = ((Boolean) obj).booleanValue();
            } else if (obj instanceof String) {
                zAreEqual = true;
            }
        } else {
            if (obj2 instanceof Map) {
                Map map = (Map) obj2;
                Object obj3 = map.get("flag");
                String str2 = obj3 instanceof String ? (String) obj3 : null;
                Object obj4 = map.get(Constants.SENSITIVITY_VARIANT);
                String str3 = obj4 instanceof String ? (String) obj4 : null;
                if (str2 != null && str3 != null) {
                    Object obj5 = featureFlags.get(str2);
                    obj = obj5 instanceof String ? (String) obj5 : null;
                    zAreEqual = Intrinsics.areEqual(obj, str3);
                    str = str2;
                }
            } else {
                zAreEqual = true;
            }
            obj = null;
            str = null;
        }
        if (str != null && obj != null) {
            this.featureFlagCalledProvider.onFeatureFlagCalled(str, obj);
        }
        return zAreEqual;
    }

    private final void runOnFeatureFlagsCallbacks(PostHogOnFeatureFlags internalOnFeatureFlags, PostHogOnFeatureFlags onFeatureFlags) {
        if (internalOnFeatureFlags != null) {
            try {
                internalOnFeatureFlags.loaded();
            } catch (Throwable th) {
                this.config.getLogger().log("Executing the feature flags callback failed: " + th);
                return;
            }
        }
        if (onFeatureFlags != null) {
            onFeatureFlags.loaded();
        }
    }

    public static /* synthetic */ void loadRemoteConfig$default(PostHogRemoteConfig postHogRemoteConfig, String str, String str2, Map map, PostHogOnFeatureFlags postHogOnFeatureFlags, PostHogOnFeatureFlags postHogOnFeatureFlags2, int i, Object obj) {
        if ((i & 8) != 0) {
            postHogOnFeatureFlags = null;
        }
        if ((i & 16) != 0) {
            postHogOnFeatureFlags2 = null;
        }
        postHogRemoteConfig.loadRemoteConfig(str, str2, map, postHogOnFeatureFlags, postHogOnFeatureFlags2);
    }

    public final void loadRemoteConfig(final String distinctId, final String anonymousId, final Map<String, String> groups, final PostHogOnFeatureFlags internalOnFeatureFlags, final PostHogOnFeatureFlags onFeatureFlags) {
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        PostHogUtilsKt.executeSafely(this.executor, new Runnable() { // from class: com.posthog.internal.PostHogRemoteConfig$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PostHogRemoteConfig.loadRemoteConfig$lambda$6(this.f$0, internalOnFeatureFlags, onFeatureFlags, distinctId, anonymousId, groups);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadRemoteConfig$lambda$6(PostHogRemoteConfig postHogRemoteConfig, PostHogOnFeatureFlags postHogOnFeatureFlags, PostHogOnFeatureFlags postHogOnFeatureFlags2, String str, String str2, Map map) {
        PostHogNetworkStatus networkStatus = postHogRemoteConfig.config.getNetworkStatus();
        if (networkStatus != null && !networkStatus.isConnected()) {
            postHogRemoteConfig.config.getLogger().log("Network isn't connected.");
            postHogRemoteConfig.runOnFeatureFlagsCallbacks(postHogOnFeatureFlags, postHogOnFeatureFlags2);
            return;
        }
        if (postHogRemoteConfig.isLoadingRemoteConfig.getAndSet(true)) {
            postHogRemoteConfig.config.getLogger().log("Remote Config is being loaded already.");
            return;
        }
        try {
            PostHogRemoteConfigResponse postHogRemoteConfigResponseRemoteConfig = postHogRemoteConfig.api.remoteConfig();
            if (postHogRemoteConfigResponseRemoteConfig != null) {
                synchronized (postHogRemoteConfig.remoteConfigLock) {
                    processSessionRecordingConfig$default(postHogRemoteConfig, postHogRemoteConfigResponseRemoteConfig.getSessionRecording(), false, 2, null);
                    postHogRemoteConfig.processSurveys(postHogRemoteConfigResponseRemoteConfig.getSurveys());
                    processErrorTrackingConfig$default(postHogRemoteConfig, postHogRemoteConfigResponseRemoteConfig.getErrorTracking(), false, 2, null);
                    processCapturePerformanceConfig$default(postHogRemoteConfig, postHogRemoteConfigResponseRemoteConfig.getCapturePerformance(), false, 2, null);
                    Boolean hasFeatureFlags = postHogRemoteConfigResponseRemoteConfig.getHasFeatureFlags();
                    if (hasFeatureFlags != null ? hasFeatureFlags.booleanValue() : false) {
                        if (postHogRemoteConfig.config.getPreloadFeatureFlags()) {
                            if (!StringsKt.isBlank(str)) {
                                postHogRemoteConfig.executeFeatureFlags(str, str2, map, postHogOnFeatureFlags, postHogOnFeatureFlags2, false);
                            } else {
                                postHogRemoteConfig.config.getLogger().log("Feature flags not loaded, distinctId is invalid: " + str);
                                postHogRemoteConfig.runOnFeatureFlagsCallbacks(postHogOnFeatureFlags, postHogOnFeatureFlags2);
                            }
                        }
                    } else {
                        synchronized (postHogRemoteConfig.featureFlagsLock) {
                            postHogRemoteConfig.isFeatureFlagsLoaded = true;
                            postHogRemoteConfig.clearFlags();
                            Unit unit = Unit.INSTANCE;
                        }
                        postHogRemoteConfig.runOnFeatureFlagsCallbacks(postHogOnFeatureFlags, postHogOnFeatureFlags2);
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
                try {
                    PostHogOnRemoteConfigLoaded postHogOnRemoteConfigLoaded = postHogRemoteConfig.onRemoteConfigLoaded;
                    if (postHogOnRemoteConfigLoaded != null) {
                        postHogOnRemoteConfigLoaded.loaded();
                    }
                } catch (Throwable th) {
                    postHogRemoteConfig.config.getLogger().log("Executing onRemoteConfigLoaded callback failed: " + th);
                }
            } else {
                postHogRemoteConfig.runOnFeatureFlagsCallbacks(postHogOnFeatureFlags, postHogOnFeatureFlags2);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    private final void clearSurveys() {
        this.hasSurveys = false;
        PostHogPreferences cachePreferences = this.config.getCachePreferences();
        if (cachePreferences != null) {
            cachePreferences.remove("surveys");
        }
        this.surveys = null;
    }

    private final void processSurveys(Object surveys) {
        if (!this.config.getSurveys()) {
            clearSurveys();
            return;
        }
        if (surveys instanceof Boolean) {
            clearSurveys();
            return;
        }
        if (surveys instanceof Collection) {
            List list = surveys instanceof List ? (List) surveys : null;
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                clearSurveys();
                return;
            }
            try {
                PostHogSerializer serializer = this.config.getSerializer();
                List<Survey> list3 = (List) serializer.getGson().fromJson(serializer.getGson().toJsonTree(list), new TypeToken<List<? extends Survey>>() { // from class: com.posthog.internal.PostHogRemoteConfig$processSurveys$$inlined$deserializeList$1
                }.getType());
                List<Survey> list4 = list3;
                if (list4 != null && !list4.isEmpty()) {
                    this.surveys = list3;
                    this.hasSurveys = true;
                    PostHogPreferences cachePreferences = this.config.getCachePreferences();
                    if (cachePreferences != null) {
                        cachePreferences.setValue("surveys", list);
                        Unit unit = Unit.INSTANCE;
                        return;
                    }
                    return;
                }
                clearSurveys();
                return;
            } catch (Throwable th) {
                clearSurveys();
                this.config.getLogger().log("Error deserializing surveys: " + th);
                Unit unit2 = Unit.INSTANCE;
                return;
            }
        }
        clearSurveys();
    }

    private final Double parseSampleRate(Object raw) {
        Double dValueOf;
        if (raw instanceof String) {
            dValueOf = StringsKt.toDoubleOrNull((String) raw);
        } else {
            dValueOf = raw instanceof Number ? Double.valueOf(((Number) raw).doubleValue()) : null;
        }
        if (dValueOf == null || RangesKt.rangeTo(0.0d, 1.0d).contains(dValueOf)) {
            return dValueOf;
        }
        this.config.getLogger().log("Sample rate must be between 0.0 and 1.0, got " + dValueOf + ". Ignoring.");
        return null;
    }

    private final Set<String> parseEventTriggers(Object eventTriggers) {
        List list = eventTriggers instanceof List ? (List) eventTriggers : null;
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            list = null;
        }
        if (list != null) {
            return CollectionsKt.toSet(list);
        }
        return null;
    }

    private final Long parseMinimumDurationMs(Object raw) {
        Long longOrNull;
        if (raw instanceof Number) {
            longOrNull = Long.valueOf(((Number) raw).longValue());
        } else {
            longOrNull = raw instanceof String ? StringsKt.toLongOrNull((String) raw) : null;
        }
        if (longOrNull == null || longOrNull.longValue() >= 0) {
            return longOrNull;
        }
        this.config.getLogger().log("Remote config minimumDurationMilliseconds must be non-negative, got " + longOrNull + ". Ignoring.");
        return null;
    }

    private final void reevaluateSessionReplayFromCachedConfig() {
        PostHogPreferences cachePreferences = this.config.getCachePreferences();
        Object value$default = cachePreferences != null ? PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "sessionReplay", null, 2, null) : null;
        if (value$default == null) {
            this.config.getLogger().log("No cached session replay config to re-evaluate; replay stays disabled.");
        } else {
            processSessionRecordingConfig(value$default, false);
        }
    }

    static /* synthetic */ void processSessionRecordingConfig$default(PostHogRemoteConfig postHogRemoteConfig, Object obj, boolean z, int i, Object obj2) {
        if ((i & 2) != 0) {
            z = true;
        }
        postHogRemoteConfig.processSessionRecordingConfig(obj, z);
    }

    private final void processSessionRecordingConfig(Object sessionRecording, boolean persist) {
        PostHogPreferences cachePreferences;
        PostHogPreferences cachePreferences2;
        if (sessionRecording instanceof Boolean) {
            this.sessionReplayFlagActive = false;
            this.consoleLogRecordingEnabled = false;
            if (((Boolean) sessionRecording).booleanValue() || (cachePreferences2 = this.config.getCachePreferences()) == null) {
                return;
            }
            cachePreferences2.remove("sessionReplay");
            return;
        }
        boolean z = sessionRecording instanceof Map;
        if (z) {
            Map<String, ? extends Object> map = z ? (Map) sessionRecording : null;
            if (map != null) {
                PostHogConfig postHogConfig = this.config;
                Object obj = map.get("endpoint");
                String snapshotEndpoint = obj instanceof String ? (String) obj : null;
                if (snapshotEndpoint == null) {
                    snapshotEndpoint = this.config.getSnapshotEndpoint();
                }
                postHogConfig.setSnapshotEndpoint(snapshotEndpoint);
                Map<String, ? extends Object> mapEmptyMap = this.featureFlags;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                this.sessionReplayFlagActive = isRecordingActive(mapEmptyMap, map);
                Object obj2 = map.get("consoleLogRecordingEnabled");
                Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                this.consoleLogRecordingEnabled = bool != null ? bool.booleanValue() : false;
                this.sessionRecordingSampleRate = parseSampleRate(map.get("sampleRate"));
                this.sessionRecordingEventTriggers = parseEventTriggers(map.get("eventTriggers"));
                this.sessionRecordingMinimumDurationMs = parseMinimumDurationMs(map.get("minimumDurationMilliseconds"));
                if (!persist || (cachePreferences = this.config.getCachePreferences()) == null) {
                    return;
                }
                cachePreferences.setValue("sessionReplay", map);
            }
        }
    }

    private final void clearErrorTracking() {
        this.autoCaptureExceptions = false;
        PostHogPreferences cachePreferences = this.config.getCachePreferences();
        if (cachePreferences != null) {
            cachePreferences.remove("errorTracking");
        }
    }

    static /* synthetic */ void processErrorTrackingConfig$default(PostHogRemoteConfig postHogRemoteConfig, Object obj, boolean z, int i, Object obj2) {
        if ((i & 2) != 0) {
            z = true;
        }
        postHogRemoteConfig.processErrorTrackingConfig(obj, z);
    }

    private final void processErrorTrackingConfig(Object errorTracking, boolean persist) {
        PostHogPreferences cachePreferences;
        if (errorTracking instanceof Boolean) {
            clearErrorTracking();
            return;
        }
        boolean z = errorTracking instanceof Map;
        if (z) {
            Map map = z ? (Map) errorTracking : null;
            if (map != null) {
                Object obj = map.get("autocaptureExceptions");
                Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                this.autoCaptureExceptions = bool != null ? bool.booleanValue() : false;
                if (!persist || (cachePreferences = this.config.getCachePreferences()) == null) {
                    return;
                }
                cachePreferences.setValue("errorTracking", map);
            }
        }
    }

    private final void preloadErrorTrackingConfig() {
        synchronized (this.remoteConfigLock) {
            PostHogPreferences cachePreferences = this.config.getCachePreferences();
            if (cachePreferences != null) {
                Object value$default = PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "errorTracking", null, 2, null);
                Map map = value$default instanceof Map ? (Map) value$default : null;
                if (map != null) {
                    Object obj = map.get("autocaptureExceptions");
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    this.autoCaptureExceptions = bool != null ? bool.booleanValue() : false;
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final void reevaluateErrorTrackingFromCachedConfig() {
        PostHogPreferences cachePreferences = this.config.getCachePreferences();
        Object value$default = cachePreferences != null ? PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "errorTracking", null, 2, null) : null;
        if (value$default == null) {
            this.config.getLogger().log("No cached error tracking config to re-evaluate; autocapture stays disabled.");
        } else {
            processErrorTrackingConfig(value$default, false);
        }
    }

    private final void clearCapturePerformance() {
        this.captureNetworkTiming = false;
        PostHogPreferences cachePreferences = this.config.getCachePreferences();
        if (cachePreferences != null) {
            cachePreferences.remove("capturePerformance");
        }
    }

    static /* synthetic */ void processCapturePerformanceConfig$default(PostHogRemoteConfig postHogRemoteConfig, Object obj, boolean z, int i, Object obj2) {
        if ((i & 2) != 0) {
            z = true;
        }
        postHogRemoteConfig.processCapturePerformanceConfig(obj, z);
    }

    private final void processCapturePerformanceConfig(Object capturePerformance, boolean persist) {
        PostHogPreferences cachePreferences;
        if (capturePerformance instanceof Boolean) {
            clearCapturePerformance();
            return;
        }
        boolean z = capturePerformance instanceof Map;
        if (z) {
            Map map = z ? (Map) capturePerformance : null;
            if (map != null) {
                Object obj = map.get("network_timing");
                Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                this.captureNetworkTiming = bool != null ? bool.booleanValue() : false;
                if (!persist || (cachePreferences = this.config.getCachePreferences()) == null) {
                    return;
                }
                cachePreferences.setValue("capturePerformance", map);
            }
        }
    }

    private final void preloadCapturePerformanceConfig() {
        synchronized (this.remoteConfigLock) {
            PostHogPreferences cachePreferences = this.config.getCachePreferences();
            if (cachePreferences != null) {
                Object value$default = PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "capturePerformance", null, 2, null);
                Map map = value$default instanceof Map ? (Map) value$default : null;
                if (map != null) {
                    Object obj = map.get("network_timing");
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    this.captureNetworkTiming = bool != null ? bool.booleanValue() : false;
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final void reevaluateCapturePerformanceFromCachedConfig() {
        PostHogPreferences cachePreferences = this.config.getCachePreferences();
        Object value$default = cachePreferences != null ? PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "capturePerformance", null, 2, null) : null;
        if (value$default == null) {
            this.config.getLogger().log("No cached capture performance config to re-evaluate; network timing stays disabled.");
        } else {
            processCapturePerformanceConfig(value$default, false);
        }
    }

    public final boolean isAutocaptureExceptionsEnabled() {
        return this.autoCaptureExceptions && this.config.getErrorTrackingConfig().getAutoCapture();
    }

    /* JADX INFO: renamed from: isConsoleLogRecordingEnabled, reason: from getter */
    public final boolean getConsoleLogRecordingEnabled() {
        return this.consoleLogRecordingEnabled;
    }

    /* JADX INFO: renamed from: isCaptureNetworkTimingEnabled, reason: from getter */
    public final boolean getCaptureNetworkTiming() {
        return this.captureNetworkTiming;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void executeFeatureFlags$default(PostHogRemoteConfig postHogRemoteConfig, String str, String str2, Map map, PostHogOnFeatureFlags postHogOnFeatureFlags, PostHogOnFeatureFlags postHogOnFeatureFlags2, boolean z, int i, Object obj) {
        if ((i & 32) != 0) {
            z = true;
        }
        postHogRemoteConfig.executeFeatureFlags(str, str2, map, postHogOnFeatureFlags, postHogOnFeatureFlags2, z);
    }

    private final void executeFeatureFlags(String distinctId, String anonymousId, Map<String, String> groups, PostHogOnFeatureFlags internalOnFeatureFlags, PostHogOnFeatureFlags onFeatureFlags, boolean notifyRemoteConfigLoaded) {
        LinkedHashMap linkedHashMapEmptyMap;
        PostHogNetworkStatus networkStatus = this.config.getNetworkStatus();
        if (networkStatus != null && !networkStatus.isConnected()) {
            this.config.getLogger().log("Network isn't connected.");
            runOnFeatureFlagsCallbacks(internalOnFeatureFlags, onFeatureFlags);
            return;
        }
        if (this.isLoadingFeatureFlags.getAndSet(true)) {
            this.config.getLogger().log("Feature flags are being loaded already, queuing reload.");
            synchronized (this.pendingFeatureFlagsLock) {
                this.pendingFeatureFlagsReload.set(true);
                this.pendingFeatureFlagsRequest = new PendingFeatureFlagsRequest(distinctId, anonymousId, groups, internalOnFeatureFlags, onFeatureFlags);
                Unit unit = Unit.INSTANCE;
            }
            return;
        }
        PendingFeatureFlagsRequest pendingFeatureFlagsRequest = null;
        try {
            PostHogPreferences cachePreferences = this.config.getCachePreferences();
            Object value$default = cachePreferences != null ? PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "deviceId", null, 2, null) : null;
            PostHogFlagsResponse postHogFlagsResponseFlags$default = PostHogApi.flags$default(this.api, distinctId, anonymousId, value$default instanceof String ? (String) value$default : null, groups, getPersonPropertiesForFlags(), getGroupPropertiesForFlags(), null, false, 192, null);
            if (postHogFlagsResponseFlags$default != null) {
                synchronized (this.featureFlagsLock) {
                    List<String> quotaLimited = postHogFlagsResponseFlags$default.getQuotaLimited();
                    if (quotaLimited == null || !quotaLimited.contains("feature_flags")) {
                        PostHogFlagsResponse postHogFlagsResponseNormalizeFlagsResponse = normalizeFlagsResponse(postHogFlagsResponseFlags$default);
                        if (postHogFlagsResponseNormalizeFlagsResponse.getErrorsWhileComputingFlags()) {
                            Map<String, FeatureFlag> flags = postHogFlagsResponseNormalizeFlagsResponse.getFlags();
                            if (flags != null) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (Map.Entry<String, FeatureFlag> entry : flags.entrySet()) {
                                    if (!Intrinsics.areEqual((Object) entry.getValue().getFailed(), (Object) true)) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                LinkedHashMap linkedHashMap2 = linkedHashMap;
                                Set setKeySet = linkedHashMap2.keySet();
                                Map<String, ? extends Object> mapEmptyMap = this.flags;
                                if (mapEmptyMap == null) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                }
                                this.flags = MapsKt.plus(mapEmptyMap, linkedHashMap2);
                                Map<String, Object> featureFlags = postHogFlagsResponseNormalizeFlagsResponse.getFeatureFlags();
                                if (featureFlags != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    for (Map.Entry<String, Object> entry2 : featureFlags.entrySet()) {
                                        if (setKeySet.contains(entry2.getKey())) {
                                            linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                                        }
                                    }
                                    linkedHashMapEmptyMap = linkedHashMap3;
                                } else {
                                    linkedHashMapEmptyMap = MapsKt.emptyMap();
                                }
                                Map<String, ? extends Object> mapEmptyMap2 = this.featureFlags;
                                if (mapEmptyMap2 == null) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                }
                                this.featureFlags = MapsKt.plus(mapEmptyMap2, linkedHashMapEmptyMap);
                                Map<String, Object> mapNormalizePayloads = normalizePayloads(postHogFlagsResponseNormalizeFlagsResponse.getFeatureFlagPayloads());
                                Map<String, ? extends Object> mapEmptyMap3 = this.featureFlagPayloads;
                                if (mapEmptyMap3 == null) {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                }
                                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                for (Map.Entry<String, Object> entry3 : mapNormalizePayloads.entrySet()) {
                                    if (setKeySet.contains(entry3.getKey())) {
                                        linkedHashMap4.put(entry3.getKey(), entry3.getValue());
                                    }
                                }
                                this.featureFlagPayloads = MapsKt.plus(mapEmptyMap3, linkedHashMap4);
                            } else {
                                Map<String, ? extends Object> mapEmptyMap4 = this.featureFlags;
                                if (mapEmptyMap4 == null) {
                                    mapEmptyMap4 = MapsKt.emptyMap();
                                }
                                Map<String, Object> featureFlags2 = postHogFlagsResponseNormalizeFlagsResponse.getFeatureFlags();
                                if (featureFlags2 == null) {
                                    featureFlags2 = MapsKt.emptyMap();
                                }
                                this.featureFlags = MapsKt.plus(mapEmptyMap4, featureFlags2);
                                Map<String, Object> mapNormalizePayloads2 = normalizePayloads(postHogFlagsResponseNormalizeFlagsResponse.getFeatureFlagPayloads());
                                Map<String, ? extends Object> mapEmptyMap5 = this.featureFlagPayloads;
                                if (mapEmptyMap5 == null) {
                                    mapEmptyMap5 = MapsKt.emptyMap();
                                }
                                this.featureFlagPayloads = MapsKt.plus(mapEmptyMap5, mapNormalizePayloads2);
                            }
                        } else {
                            this.flags = postHogFlagsResponseNormalizeFlagsResponse.getFlags();
                            this.featureFlags = postHogFlagsResponseNormalizeFlagsResponse.getFeatureFlags();
                            this.featureFlagPayloads = normalizePayloads(postHogFlagsResponseNormalizeFlagsResponse.getFeatureFlagPayloads());
                        }
                        reevaluateSessionReplayFromCachedConfig();
                        reevaluateCapturePerformanceFromCachedConfig();
                        reevaluateErrorTrackingFromCachedConfig();
                        Unit unit2 = Unit.INSTANCE;
                        PostHogPreferences cachePreferences2 = this.config.getCachePreferences();
                        if (cachePreferences2 != null) {
                            Map<String, ? extends Object> mapEmptyMap6 = this.flags;
                            if (mapEmptyMap6 == null) {
                                mapEmptyMap6 = MapsKt.emptyMap();
                            }
                            cachePreferences2.setValue("flags", mapEmptyMap6);
                            Map<String, ? extends Object> mapEmptyMap7 = this.featureFlags;
                            if (mapEmptyMap7 == null) {
                                mapEmptyMap7 = MapsKt.emptyMap();
                            }
                            cachePreferences2.setValue("featureFlags", mapEmptyMap7);
                            Map<String, ? extends Object> mapEmptyMap8 = this.featureFlagPayloads;
                            if (mapEmptyMap8 == null) {
                                mapEmptyMap8 = MapsKt.emptyMap();
                            }
                            cachePreferences2.setValue("featureFlagsPayload", mapEmptyMap8);
                        }
                        this.isFeatureFlagsLoaded = true;
                        if (notifyRemoteConfigLoaded) {
                            try {
                                PostHogOnRemoteConfigLoaded postHogOnRemoteConfigLoaded = this.onRemoteConfigLoaded;
                                if (postHogOnRemoteConfigLoaded != null) {
                                    postHogOnRemoteConfigLoaded.loaded();
                                }
                            } catch (Throwable th) {
                                this.config.getLogger().log("Executing onRemoteConfigLoaded callback failed: " + th);
                            }
                        }
                    } else {
                        this.config.getLogger().log("Feature flags are quota limited, flags could not be updated.\n                                    Learn more about billing limits at https://posthog.com/docs/billing/limits-alerts");
                        reevaluateSessionReplayFromCachedConfig();
                        reevaluateCapturePerformanceFromCachedConfig();
                        reevaluateErrorTrackingFromCachedConfig();
                    }
                }
            } else {
                PostHogRemoteConfig postHogRemoteConfig = this;
                this.isFeatureFlagsLoaded = false;
            }
            runOnFeatureFlagsCallbacks(internalOnFeatureFlags, onFeatureFlags);
            synchronized (this.pendingFeatureFlagsLock) {
                if (this.pendingFeatureFlagsReload.getAndSet(false)) {
                    PendingFeatureFlagsRequest pendingFeatureFlagsRequest2 = this.pendingFeatureFlagsRequest;
                    this.pendingFeatureFlagsRequest = null;
                    pendingFeatureFlagsRequest = pendingFeatureFlagsRequest2;
                }
                Unit unit3 = Unit.INSTANCE;
            }
            this.isLoadingFeatureFlags.set(false);
            if (pendingFeatureFlagsRequest == null) {
                return;
            }
        } catch (Throwable th2) {
            try {
                this.config.getLogger().log("Loading feature flags failed: " + th2);
                runOnFeatureFlagsCallbacks(internalOnFeatureFlags, onFeatureFlags);
                synchronized (this.pendingFeatureFlagsLock) {
                    if (this.pendingFeatureFlagsReload.getAndSet(false)) {
                        PendingFeatureFlagsRequest pendingFeatureFlagsRequest3 = this.pendingFeatureFlagsRequest;
                        this.pendingFeatureFlagsRequest = null;
                        pendingFeatureFlagsRequest = pendingFeatureFlagsRequest3;
                    }
                    Unit unit4 = Unit.INSTANCE;
                    this.isLoadingFeatureFlags.set(false);
                    if (pendingFeatureFlagsRequest == null) {
                        return;
                    }
                }
            } catch (Throwable th3) {
                runOnFeatureFlagsCallbacks(internalOnFeatureFlags, onFeatureFlags);
                synchronized (this.pendingFeatureFlagsLock) {
                    if (this.pendingFeatureFlagsReload.getAndSet(false)) {
                        PendingFeatureFlagsRequest pendingFeatureFlagsRequest4 = this.pendingFeatureFlagsRequest;
                        this.pendingFeatureFlagsRequest = null;
                        pendingFeatureFlagsRequest = pendingFeatureFlagsRequest4;
                    }
                    Unit unit5 = Unit.INSTANCE;
                    this.isLoadingFeatureFlags.set(false);
                    if (pendingFeatureFlagsRequest != null) {
                        this.config.getLogger().log("Executing pending feature flags reload.");
                        PendingFeatureFlagsRequest pendingFeatureFlagsRequest5 = pendingFeatureFlagsRequest;
                        executeFeatureFlags$default(this, pendingFeatureFlagsRequest.getDistinctId(), pendingFeatureFlagsRequest.getAnonymousId(), pendingFeatureFlagsRequest5.getGroups(), pendingFeatureFlagsRequest5.getInternalOnFeatureFlags(), pendingFeatureFlagsRequest5.getOnFeatureFlags(), false, 32, null);
                    }
                    throw th3;
                }
            }
        }
        this.config.getLogger().log("Executing pending feature flags reload.");
        PendingFeatureFlagsRequest pendingFeatureFlagsRequest6 = pendingFeatureFlagsRequest;
        executeFeatureFlags$default(this, pendingFeatureFlagsRequest.getDistinctId(), pendingFeatureFlagsRequest.getAnonymousId(), pendingFeatureFlagsRequest6.getGroups(), pendingFeatureFlagsRequest6.getInternalOnFeatureFlags(), pendingFeatureFlagsRequest6.getOnFeatureFlags(), false, 32, null);
    }

    public static /* synthetic */ void loadFeatureFlags$default(PostHogRemoteConfig postHogRemoteConfig, String str, String str2, Map map, PostHogOnFeatureFlags postHogOnFeatureFlags, PostHogOnFeatureFlags postHogOnFeatureFlags2, int i, Object obj) {
        if ((i & 8) != 0) {
            postHogOnFeatureFlags = null;
        }
        if ((i & 16) != 0) {
            postHogOnFeatureFlags2 = null;
        }
        postHogRemoteConfig.loadFeatureFlags(str, str2, map, postHogOnFeatureFlags, postHogOnFeatureFlags2);
    }

    public final void loadFeatureFlags(final String distinctId, final String anonymousId, final Map<String, String> groups, final PostHogOnFeatureFlags internalOnFeatureFlags, final PostHogOnFeatureFlags onFeatureFlags) {
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        PostHogUtilsKt.executeSafely(this.executor, new Runnable() { // from class: com.posthog.internal.PostHogRemoteConfig$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                PostHogRemoteConfig.executeFeatureFlags$default(this.f$0, distinctId, anonymousId, groups, internalOnFeatureFlags, onFeatureFlags, false, 32, null);
            }
        });
    }

    private final void preloadSurveys() {
        List list;
        List list2;
        synchronized (this.remoteConfigLock) {
            if (!this.config.getSurveys()) {
                clearSurveys();
                return;
            }
            try {
                PostHogPreferences cachePreferences = this.config.getCachePreferences();
                Object value$default = cachePreferences != null ? PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "surveys", null, 2, null) : null;
                list = value$default instanceof List ? (List) value$default : null;
                list2 = list;
            } catch (Throwable th) {
                this.config.getLogger().log("Error deserializing surveys: " + th);
                clearSurveys();
            }
            if (list2 != null && !list2.isEmpty()) {
                PostHogSerializer serializer = this.config.getSerializer();
                List<Survey> list3 = (List) serializer.getGson().fromJson(serializer.getGson().toJsonTree(list), new TypeToken<List<? extends Survey>>() { // from class: com.posthog.internal.PostHogRemoteConfig$preloadSurveys$lambda$26$$inlined$deserializeList$1
                }.getType());
                List<Survey> list4 = list3;
                if (list4 != null && !list4.isEmpty()) {
                    this.surveys = list3;
                    this.hasSurveys = true;
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                clearSurveys();
                return;
            }
            clearSurveys();
        }
    }

    private final void preloadSessionRecordingConfig() {
        synchronized (this.featureFlagsLock) {
            PostHogPreferences cachePreferences = this.config.getCachePreferences();
            if (cachePreferences != null) {
                Object value$default = PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "sessionReplay", null, 2, null);
                Map<String, ? extends Object> map = value$default instanceof Map ? (Map) value$default : null;
                Object value$default2 = PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "featureFlags", null, 2, null);
                Map<String, ? extends Object> mapEmptyMap = value$default2 instanceof Map ? (Map) value$default2 : null;
                if (map != null) {
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    this.sessionReplayFlagActive = isRecordingActive(mapEmptyMap, map);
                    PostHogConfig postHogConfig = this.config;
                    Object obj = map.get("endpoint");
                    String snapshotEndpoint = obj instanceof String ? (String) obj : null;
                    if (snapshotEndpoint == null) {
                        snapshotEndpoint = this.config.getSnapshotEndpoint();
                    }
                    postHogConfig.setSnapshotEndpoint(snapshotEndpoint);
                    Object obj2 = map.get("consoleLogRecordingEnabled");
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    this.consoleLogRecordingEnabled = bool != null ? bool.booleanValue() : false;
                    this.sessionRecordingSampleRate = parseSampleRate(map.get("sampleRate"));
                    this.sessionRecordingEventTriggers = parseEventTriggers(map.get("eventTriggers"));
                    this.sessionRecordingMinimumDurationMs = parseMinimumDurationMs(map.get("minimumDurationMilliseconds"));
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final void loadFeatureFlagsFromCache() {
        PostHogPreferences cachePreferences = this.config.getCachePreferences();
        if (cachePreferences != null) {
            Object value = cachePreferences.getValue("flags", MapsKt.emptyMap());
            Map<String, ? extends Object> mapEmptyMap = value instanceof Map ? (Map) value : null;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Object value2 = cachePreferences.getValue("featureFlags", MapsKt.emptyMap());
            Map<String, ? extends Object> mapEmptyMap2 = value2 instanceof Map ? (Map) value2 : null;
            if (mapEmptyMap2 == null) {
                mapEmptyMap2 = MapsKt.emptyMap();
            }
            Object value3 = cachePreferences.getValue("featureFlagsPayload", MapsKt.emptyMap());
            Map<String, ? extends Object> mapEmptyMap3 = value3 instanceof Map ? (Map) value3 : null;
            if (mapEmptyMap3 == null) {
                mapEmptyMap3 = MapsKt.emptyMap();
            }
            Object value$default = PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "feature_flag_request_id", null, 2, null);
            String str = value$default instanceof String ? (String) value$default : null;
            Object value$default2 = PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "feature_flag_evaluated_at", null, 2, null);
            Long l = value$default2 instanceof Long ? (Long) value$default2 : null;
            synchronized (this.featureFlagsLock) {
                this.flags = mapEmptyMap;
                this.featureFlags = mapEmptyMap2;
                this.featureFlagPayloads = mapEmptyMap3;
                this.requestId = str;
                this.evaluatedAt = l;
                this.isFeatureFlagsLoaded = true;
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final Map<String, Object> normalizePayloads(Map<String, ? extends Object> featureFlagPayloads) {
        Object objDeserializeString;
        if (featureFlagPayloads == null) {
            featureFlagPayloads = MapsKt.emptyMap();
        }
        Map<String, Object> mutableMap = MapsKt.toMutableMap(featureFlagPayloads);
        for (Map.Entry<String, Object> entry : mutableMap.entrySet()) {
            Object value = entry.getValue();
            try {
                if ((value instanceof String) && (objDeserializeString = this.config.getSerializer().deserializeString((String) value)) != null) {
                    mutableMap.put(entry.getKey(), objDeserializeString);
                }
            } catch (Throwable unused) {
            }
        }
        return mutableMap;
    }

    private final PostHogFlagsResponse normalizeFlagsResponse(PostHogFlagsResponse flagsResponse) {
        PostHogPreferences cachePreferences;
        Map<String, FeatureFlag> flags = flagsResponse.getFlags();
        if (flags == null) {
            return flagsResponse;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(flags.size()));
        Iterator<T> it = flags.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            FeatureFlag featureFlag = (FeatureFlag) entry.getValue();
            Object variant = featureFlag.getVariant();
            if (variant == null) {
                variant = Boolean.valueOf(featureFlag.getEnabled());
            }
            linkedHashMap.put(key, variant);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(flags.size()));
        Iterator<T> it2 = flags.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            linkedHashMap2.put(entry2.getKey(), ((FeatureFlag) entry2.getValue()).getMetadata().getPayload());
        }
        PostHogFlagsResponse postHogFlagsResponseCopy$default = PostHogFlagsResponse.copy$default(flagsResponse, false, linkedHashMap, linkedHashMap2, null, null, null, null, 121, null);
        synchronized (this.featureFlagsLock) {
            String requestId = postHogFlagsResponseCopy$default.getRequestId();
            this.requestId = requestId;
            if (requestId != null && (cachePreferences = this.config.getCachePreferences()) != null) {
                Intrinsics.checkNotNull(requestId, "null cannot be cast to non-null type kotlin.Any");
                cachePreferences.setValue("feature_flag_request_id", requestId);
            }
            Long evaluatedAt = postHogFlagsResponseCopy$default.getEvaluatedAt();
            this.evaluatedAt = evaluatedAt;
            if (evaluatedAt != null) {
                long jLongValue = evaluatedAt.longValue();
                PostHogPreferences cachePreferences2 = this.config.getCachePreferences();
                if (cachePreferences2 != null) {
                    Intrinsics.checkNotNull(Long.valueOf(jLongValue), "null cannot be cast to non-null type kotlin.Any");
                    cachePreferences2.setValue("feature_flag_evaluated_at", Long.valueOf(jLongValue));
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        return postHogFlagsResponseCopy$default;
    }

    private final void loadFeatureFlagsFromCacheIfNeeded() {
        if (this.isFeatureFlagsLoaded) {
            return;
        }
        loadFeatureFlagsFromCache();
    }

    @Override // com.posthog.internal.PostHogFeatureFlagsInterface
    public FeatureFlagResult getFeatureFlagResult(String key, String distinctId, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties) {
        Object obj;
        Pair pair;
        Intrinsics.checkNotNullParameter(key, "key");
        loadFeatureFlagsFromCacheIfNeeded();
        synchronized (this.featureFlagsLock) {
            Map<String, ? extends Object> map = this.featureFlags;
            if (map != null && (obj = map.get(key)) != null) {
                Map<String, ? extends Object> map2 = this.featureFlagPayloads;
                Object obj2 = map2 != null ? map2.get(key) : null;
                if (obj instanceof Boolean) {
                    pair = TuplesKt.to(obj, null);
                } else {
                    if (!(obj instanceof String)) {
                        return null;
                    }
                    pair = TuplesKt.to(true, obj);
                }
                return new FeatureFlagResult(key, ((Boolean) pair.component1()).booleanValue(), (String) pair.component2(), obj2);
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getFeatureFlag$default(PostHogRemoteConfig postHogRemoteConfig, String str, Object obj, String str2, Map map, Map map2, Map map3, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            map2 = null;
        }
        if ((i & 32) != 0) {
            map3 = null;
        }
        return postHogRemoteConfig.getFeatureFlag(str, obj, str2, map, map2, map3);
    }

    public final Object getFeatureFlag(String key, Object defaultValue, String distinctId, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties) {
        Object value;
        Intrinsics.checkNotNullParameter(key, "key");
        FeatureFlagResult featureFlagResult = getFeatureFlagResult(key, distinctId, groups, personProperties, groupProperties);
        return (featureFlagResult == null || (value = featureFlagResult.getValue()) == null) ? defaultValue : value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getFeatureFlagPayload$default(PostHogRemoteConfig postHogRemoteConfig, String str, Object obj, String str2, Map map, Map map2, Map map3, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            map2 = null;
        }
        if ((i & 32) != 0) {
            map3 = null;
        }
        return postHogRemoteConfig.getFeatureFlagPayload(str, obj, str2, map, map2, map3);
    }

    public final Object getFeatureFlagPayload(String key, Object defaultValue, String distinctId, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties) {
        Object payload;
        Intrinsics.checkNotNullParameter(key, "key");
        FeatureFlagResult featureFlagResult = getFeatureFlagResult(key, distinctId, groups, personProperties, groupProperties);
        return (featureFlagResult == null || (payload = featureFlagResult.getPayload()) == null) ? defaultValue : payload;
    }

    @Override // com.posthog.internal.PostHogFeatureFlagsInterface
    public Map<String, Object> getFeatureFlags(String distinctId, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties) {
        Map<String, Object> map;
        synchronized (this.featureFlagsLock) {
            Map<String, ? extends Object> map2 = this.featureFlags;
            map = map2 != null ? MapsKt.toMap(map2) : null;
            Unit unit = Unit.INSTANCE;
        }
        return map;
    }

    public final List<String> getActiveFeatureFlagKeys() {
        synchronized (this.featureFlagsLock) {
            Map<String, ? extends Object> map = this.featureFlags;
            if (map == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                Boolean bool = value instanceof Boolean ? (Boolean) value : null;
                if (bool != null ? bool.booleanValue() : true) {
                    arrayList.add(key);
                }
            }
            ArrayList arrayList2 = arrayList;
            CollectionsKt.sort(arrayList2);
            return arrayList2;
        }
    }

    /* JADX INFO: renamed from: isSessionReplayFlagActive, reason: from getter */
    public final boolean getSessionReplayFlagActive() {
        return this.sessionReplayFlagActive;
    }

    public final boolean makeSamplingDecision(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Function0<Double> sampleRateProvider = this.config.getSampleRateProvider();
        Double sampleRate = parseSampleRate(sampleRateProvider != null ? sampleRateProvider.invoke() : null);
        if (sampleRate == null && (sampleRate = this.sessionRecordingSampleRate) == null) {
            return true;
        }
        double dDoubleValue = sampleRate.doubleValue();
        boolean zSampleOnProperty = PostHogSamplingKt.sampleOnProperty(sessionId, dDoubleValue);
        if (!zSampleOnProperty) {
            this.config.getLogger().log("Sample rate (" + dDoubleValue + ") has determined that this sessionId (" + sessionId + ") will not be sent to the server.");
        }
        return zSampleOnProperty;
    }

    public final Double getSessionRecordingSampleRate() {
        return this.sessionRecordingSampleRate;
    }

    public final Set<String> getEventTriggers() {
        if (PostHogSessionManager.INSTANCE.isReactNative()) {
            return null;
        }
        return this.sessionRecordingEventTriggers;
    }

    /* JADX INFO: renamed from: getRecordingMinimumDurationMs, reason: from getter */
    public final Long getSessionRecordingMinimumDurationMs() {
        return this.sessionRecordingMinimumDurationMs;
    }

    @Override // com.posthog.internal.PostHogFeatureFlagsInterface
    public String getRequestId(String distinctId, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties) {
        String str;
        loadFeatureFlagsFromCacheIfNeeded();
        synchronized (this.featureFlagsLock) {
            str = this.requestId;
        }
        return str;
    }

    @Override // com.posthog.internal.PostHogFeatureFlagsInterface
    public Long getEvaluatedAt(String distinctId, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties) {
        Long l;
        loadFeatureFlagsFromCacheIfNeeded();
        synchronized (this.featureFlagsLock) {
            l = this.evaluatedAt;
        }
        return l;
    }

    public final FeatureFlag getFlagDetails(String key) {
        FeatureFlag featureFlag;
        Intrinsics.checkNotNullParameter(key, "key");
        loadFeatureFlagsFromCacheIfNeeded();
        synchronized (this.featureFlagsLock) {
            Map<String, ? extends Object> map = this.flags;
            Object obj = map != null ? map.get(key) : null;
            featureFlag = obj instanceof FeatureFlag ? (FeatureFlag) obj : null;
        }
        return featureFlag;
    }

    public final List<Survey> getSurveys() {
        List<Survey> list;
        synchronized (this.remoteConfigLock) {
            list = this.surveys;
        }
        return list;
    }

    private final void clearFlags() {
        this.featureFlags = null;
        this.featureFlagPayloads = null;
        this.flags = null;
        this.requestId = null;
        this.evaluatedAt = null;
        PostHogPreferences cachePreferences = this.config.getCachePreferences();
        if (cachePreferences != null) {
            cachePreferences.remove("flags");
            cachePreferences.remove("featureFlags");
            cachePreferences.remove("featureFlagsPayload");
            cachePreferences.remove("feature_flag_request_id");
            cachePreferences.remove("feature_flag_evaluated_at");
        }
    }

    public final void setPersonPropertiesForFlags(Map<String, ? extends Object> userProperties) {
        Intrinsics.checkNotNullParameter(userProperties, "userProperties");
        synchronized (this.personPropertiesForFlagsLock) {
            this.personPropertiesForFlags.putAll(userProperties);
            PostHogPreferences cachePreferences = this.config.getCachePreferences();
            if (cachePreferences != null) {
                cachePreferences.setValue("personPropertiesForFlags", this.personPropertiesForFlags);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void resetPersonPropertiesForFlags() {
        synchronized (this.personPropertiesForFlagsLock) {
            this.personPropertiesForFlags.clear();
            PostHogPreferences cachePreferences = this.config.getCachePreferences();
            if (cachePreferences != null) {
                cachePreferences.remove("personPropertiesForFlags");
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void setGroupPropertiesForFlags(String type, Map<String, ? extends Object> groupProperties) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(groupProperties, "groupProperties");
        synchronized (this.groupPropertiesForFlagsLock) {
            Map<String, Map<String, Object>> map = this.groupPropertiesForFlags;
            LinkedHashMap linkedHashMap = map.get(type);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                map.put(type, linkedHashMap);
            }
            linkedHashMap.putAll(groupProperties);
            PostHogPreferences cachePreferences = this.config.getCachePreferences();
            if (cachePreferences != null) {
                cachePreferences.setValue("groupPropertiesForFlags", this.groupPropertiesForFlags);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static /* synthetic */ void resetGroupPropertiesForFlags$default(PostHogRemoteConfig postHogRemoteConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        postHogRemoteConfig.resetGroupPropertiesForFlags(str);
    }

    public final void resetGroupPropertiesForFlags(String type) {
        synchronized (this.groupPropertiesForFlagsLock) {
            if (type != null) {
                this.groupPropertiesForFlags.remove(type);
                PostHogPreferences cachePreferences = this.config.getCachePreferences();
                if (cachePreferences != null) {
                    cachePreferences.setValue("groupPropertiesForFlags", this.groupPropertiesForFlags);
                    Unit unit = Unit.INSTANCE;
                }
            } else {
                this.groupPropertiesForFlags.clear();
                PostHogPreferences cachePreferences2 = this.config.getCachePreferences();
                if (cachePreferences2 != null) {
                    cachePreferences2.remove("groupPropertiesForFlags");
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
    }

    public final Map<String, Object> getPersonPropertiesForFlags() {
        LinkedHashMap linkedHashMap;
        synchronized (this.personPropertiesForFlagsLock) {
            linkedHashMap = new LinkedHashMap();
            if (this.config.getSetDefaultPersonProperties()) {
                linkedHashMap.putAll(this.defaultPersonPropertiesProvider.getDefaultPersonProperties());
            }
            linkedHashMap.putAll(this.personPropertiesForFlags);
        }
        return linkedHashMap;
    }

    private final Map<String, Map<String, Object>> getGroupPropertiesForFlags() {
        Map<String, Map<String, Object>> map;
        synchronized (this.groupPropertiesForFlagsLock) {
            map = MapsKt.toMap(this.groupPropertiesForFlags);
        }
        return map;
    }

    private final void loadCachedPropertiesForFlags() {
        synchronized (this.personPropertiesForFlagsLock) {
            PostHogPreferences cachePreferences = this.config.getCachePreferences();
            Object value$default = cachePreferences != null ? PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "personPropertiesForFlags", null, 2, null) : null;
            Map<? extends String, ? extends Object> map = value$default instanceof Map ? (Map) value$default : null;
            if (map != null) {
                this.personPropertiesForFlags.putAll(map);
                Unit unit = Unit.INSTANCE;
            }
        }
        synchronized (this.groupPropertiesForFlagsLock) {
            PostHogPreferences cachePreferences2 = this.config.getCachePreferences();
            Object value$default2 = cachePreferences2 != null ? PostHogPreferences.DefaultImpls.getValue$default(cachePreferences2, "groupPropertiesForFlags", null, 2, null) : null;
            Map map2 = value$default2 instanceof Map ? (Map) value$default2 : null;
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    this.groupPropertiesForFlags.put((String) entry.getKey(), MapsKt.toMutableMap((Map) entry.getValue()));
                }
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    @Override // com.posthog.internal.PostHogFeatureFlagsInterface
    public void clear() {
        synchronized (this.featureFlagsLock) {
            this.sessionReplayFlagActive = false;
            this.consoleLogRecordingEnabled = false;
            this.isFeatureFlagsLoaded = false;
            clearFlags();
            Unit unit = Unit.INSTANCE;
        }
        synchronized (this.remoteConfigLock) {
            this.autoCaptureExceptions = false;
            this.captureNetworkTiming = false;
            Unit unit2 = Unit.INSTANCE;
        }
        resetPersonPropertiesForFlags();
        resetGroupPropertiesForFlags$default(this, null, 1, null);
    }
}

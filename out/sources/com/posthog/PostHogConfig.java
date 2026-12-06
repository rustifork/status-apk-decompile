package com.posthog;

import com.amazon.a.a.o.b;
import com.posthog.errortracking.PostHogErrorTrackingConfig;
import com.posthog.internal.EndpointSpec;
import com.posthog.internal.PostHogApi;
import com.posthog.internal.PostHogApiEndpoint;
import com.posthog.internal.PostHogContext;
import com.posthog.internal.PostHogDateProvider;
import com.posthog.internal.PostHogDefaultPersonPropertiesProvider;
import com.posthog.internal.PostHogDeviceDateProvider;
import com.posthog.internal.PostHogFeatureFlagCalledProvider;
import com.posthog.internal.PostHogFeatureFlagsInterface;
import com.posthog.internal.PostHogLogger;
import com.posthog.internal.PostHogNetworkStatus;
import com.posthog.internal.PostHogNoOpLogger;
import com.posthog.internal.PostHogOnRemoteConfigLoaded;
import com.posthog.internal.PostHogPreferences;
import com.posthog.internal.PostHogQueue;
import com.posthog.internal.PostHogQueueInterface;
import com.posthog.internal.PostHogRemoteConfig;
import com.posthog.internal.PostHogSerializer;
import com.posthog.logs.PostHogLogsConfig;
import com.posthog.surveys.PostHogSurveysConfig;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: PostHogConfig.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b]\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\b\u0016\u0018\u0000 \u0089\u00022\u00020\u0001:\u0002\u0089\u0002B«\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\n\u0012\b\b\u0002\u0010\u0012\u001a\u00020\n\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n\u0012\b\b\u0002\u0010\u0014\u001a\u00020\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0006\u0012\b\b\u0002\u0010 \u001a\u00020!\u0012\b\b\u0002\u0010\"\u001a\u00020\u0006\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010%\u001a\u00020&\u0012\b\b\u0002\u0010'\u001a\u00020(\u00128\b\u0002\u0010)\u001a2\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0006\u0012\u0004\u0018\u00010.\u0012\u0006\u0012\u0004\u0018\u00010/\u0012\u0004\u0012\u0002000*\u00124\b\u0002\u00101\u001a.\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u000203\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020,\u0012\n\u0012\b\u0012\u0004\u0012\u0002050402\u0012\b\b\u0002\u00106\u001a\u000207\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010ý\u0001\u001a\u00030þ\u00012\b\u0010ø\u0001\u001a\u00030ù\u0001J\u0012\u0010ÿ\u0001\u001a\u00030þ\u00012\b\u0010ø\u0001\u001a\u00030ù\u0001J\u0012\u0010\u0082\u0002\u001a\u00030þ\u00012\b\u0010\u0083\u0002\u001a\u00030ö\u0001J\u0012\u0010\u0084\u0002\u001a\u00030þ\u00012\b\u0010\u0083\u0002\u001a\u00030ö\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010<\"\u0004\b@\u0010>R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010<\"\u0004\bB\u0010>R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010<\"\u0004\bH\u0010>R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010<\"\u0004\bN\u0010>R$\u0010\u000f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bO\u0010P\u001a\u0004\bQ\u0010<\"\u0004\bR\u0010>R\u001a\u0010\u0010\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010D\"\u0004\bT\u0010FR\u001a\u0010\u0011\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010D\"\u0004\bV\u0010FR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010D\"\u0004\bX\u0010FR\u001a\u0010\u0013\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010D\"\u0004\bZ\u0010FR\u001a\u0010\u0014\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010D\"\u0004\b\\\u0010FR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u001a\u0010\u0019\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010<\"\u0004\bf\u0010>R&\u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bg\u0010P\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR&\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001a\u0010\u001f\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010<\"\u0004\bq\u0010>R\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001a\u0010\"\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010<\"\u0004\bw\u0010>R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\u001e\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001RC\u0010)\u001a2\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0006\u0012\u0004\u0018\u00010.\u0012\u0006\u0012\u0004\u0018\u00010/\u0012\u0004\u0012\u0002000*¢\u0006\n\n\u0000\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001RK\u00101\u001a.\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u000203\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020,\u0012\n\u0012\b\u0012\u0004\u0012\u00020504028\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0005\b\u0086\u0001\u0010P\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0013\u00106\u001a\u000207¢\u0006\n\n\u0000\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R \u00108\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0017\u0010\u008f\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R8\u0010\u0091\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u000f\u0010\u0090\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0092\u0001\u0010J\"\u0005\b\u0093\u0001\u0010LR-\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\b\u0096\u0001\u0010P\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0000\u001a\u0006\b\u009b\u0001\u0010\u008c\u0001R\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0000\u001a\u0006\b\u009c\u0001\u0010\u008c\u0001R+\u0010\u009d\u0001\u001a\u00030\u009e\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\b\u009f\u0001\u0010P\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R(\u0010¤\u0001\u001a\u00030¥\u00018FX\u0087\u0084\u0002¢\u0006\u0017\n\u0006\b©\u0001\u0010ª\u0001\u0012\u0005\b¦\u0001\u0010P\u001a\u0006\b§\u0001\u0010¨\u0001R-\u0010«\u0001\u001a\u0005\u0018\u00010¬\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\b\u00ad\u0001\u0010P\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R*\u0010²\u0001\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\b³\u0001\u0010P\u001a\u0006\b´\u0001\u0010\u008c\u0001\"\u0006\bµ\u0001\u0010\u008e\u0001R*\u0010¶\u0001\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\b·\u0001\u0010P\u001a\u0006\b¸\u0001\u0010\u008c\u0001\"\u0006\b¹\u0001\u0010\u008e\u0001R\u0017\u0010º\u0001\u001a\u00020\u00038@X\u0080\u0004¢\u0006\b\u001a\u0006\b»\u0001\u0010\u008c\u0001R,\u0010¼\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\b½\u0001\u0010P\u001a\u0006\b¾\u0001\u0010\u008c\u0001\"\u0006\b¿\u0001\u0010\u008e\u0001R,\u0010À\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\bÁ\u0001\u0010P\u001a\u0006\bÂ\u0001\u0010\u008c\u0001\"\u0006\bÃ\u0001\u0010\u008e\u0001R,\u0010Ä\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\bÅ\u0001\u0010P\u001a\u0006\bÆ\u0001\u0010\u008c\u0001\"\u0006\bÇ\u0001\u0010\u008e\u0001R,\u0010È\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\bÉ\u0001\u0010P\u001a\u0006\bÊ\u0001\u0010\u008c\u0001\"\u0006\bË\u0001\u0010\u008e\u0001R-\u0010Ì\u0001\u001a\u0005\u0018\u00010Í\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\bÎ\u0001\u0010P\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R-\u0010Ó\u0001\u001a\u0005\u0018\u00010Ô\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\bÕ\u0001\u0010P\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R*\u0010Ú\u0001\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\bÛ\u0001\u0010P\u001a\u0006\bÜ\u0001\u0010\u008c\u0001\"\u0006\bÝ\u0001\u0010\u008e\u0001R6\u0010Þ\u0001\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010à\u0001\u0018\u00010ß\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\bá\u0001\u0010P\u001a\u0006\bâ\u0001\u0010ã\u0001\"\u0006\bä\u0001\u0010å\u0001R-\u0010æ\u0001\u001a\u0005\u0018\u00010ç\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\bè\u0001\u0010P\u001a\u0006\bé\u0001\u0010ê\u0001\"\u0006\bë\u0001\u0010ì\u0001R+\u0010í\u0001\u001a\u00030î\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\bï\u0001\u0010P\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R\u0017\u0010ô\u0001\u001a\n\u0012\u0005\u0012\u00030ö\u00010õ\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010÷\u0001\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010ø\u0001\u001a\n\u0012\u0005\u0012\u00030ù\u00010õ\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010ú\u0001\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010û\u0001\u001a\t\u0012\u0005\u0012\u00030ù\u00010\r8F¢\u0006\u0007\u001a\u0005\bü\u0001\u0010JR\u001a\u0010\u0080\u0002\u001a\t\u0012\u0005\u0012\u00030ö\u00010\r8F¢\u0006\u0007\u001a\u0005\b\u0081\u0002\u0010JR?\u0010\u0085\u0002\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u000f\u0010\u0090\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r8F@FX\u0087\u000e¢\u0006\u0015\u0012\u0005\b\u0086\u0002\u0010P\u001a\u0005\b\u0087\u0002\u0010J\"\u0005\b\u0088\u0002\u0010L¨\u0006\u008a\u0002"}, d2 = {"Lcom/posthog/PostHogConfig;", "", "apiKey", "", DiagnosticsTracker.HOST_KEY, "debug", "", "optOut", "sendFeatureFlagEvent", "featureFlagCalledCacheSize", "", "preloadFeatureFlags", "evaluationContexts", "", "setDefaultPersonProperties", "remoteConfig", "flushAt", "maxQueueSize", "maxBatchSize", "maxRetries", "flushIntervalSeconds", "encryption", "Lcom/posthog/PostHogEncryption;", "onFeatureFlags", "Lcom/posthog/PostHogOnFeatureFlags;", "sessionReplay", "propertiesSanitizer", "Lcom/posthog/PostHogPropertiesSanitizer;", "getAnonymousId", "Lkotlin/Function1;", "Ljava/util/UUID;", "reuseAnonymousId", "personProfiles", "Lcom/posthog/PersonProfiles;", "surveys", "proxy", "Ljava/net/Proxy;", "surveysConfig", "Lcom/posthog/surveys/PostHogSurveysConfig;", "logs", "Lcom/posthog/logs/PostHogLogsConfig;", "remoteConfigProvider", "Lkotlin/Function6;", "Lcom/posthog/internal/PostHogApi;", "Ljava/util/concurrent/ExecutorService;", "Lcom/posthog/internal/PostHogDefaultPersonPropertiesProvider;", "Lcom/posthog/internal/PostHogOnRemoteConfigLoaded;", "Lcom/posthog/internal/PostHogFeatureFlagCalledProvider;", "Lcom/posthog/internal/PostHogFeatureFlagsInterface;", "queueProvider", "Lkotlin/Function5;", "Lcom/posthog/internal/PostHogApiEndpoint;", "Lcom/posthog/internal/PostHogQueueInterface;", "Lcom/posthog/PostHogEvent;", "errorTrackingConfig", "Lcom/posthog/errortracking/PostHogErrorTrackingConfig;", "releaseIdentifier", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZIZLjava/util/List;ZZIIIIILcom/posthog/PostHogEncryption;Lcom/posthog/PostHogOnFeatureFlags;ZLcom/posthog/PostHogPropertiesSanitizer;Lkotlin/jvm/functions/Function1;ZLcom/posthog/PersonProfiles;ZLjava/net/Proxy;Lcom/posthog/surveys/PostHogSurveysConfig;Lcom/posthog/logs/PostHogLogsConfig;Lkotlin/jvm/functions/Function6;Lkotlin/jvm/functions/Function5;Lcom/posthog/errortracking/PostHogErrorTrackingConfig;Ljava/lang/String;)V", "getDebug", "()Z", "setDebug", "(Z)V", "getOptOut", "setOptOut", "getSendFeatureFlagEvent", "setSendFeatureFlagEvent", "getFeatureFlagCalledCacheSize", "()I", "setFeatureFlagCalledCacheSize", "(I)V", "getPreloadFeatureFlags", "setPreloadFeatureFlags", "getEvaluationContexts", "()Ljava/util/List;", "setEvaluationContexts", "(Ljava/util/List;)V", "getSetDefaultPersonProperties", "setSetDefaultPersonProperties", "getRemoteConfig$annotations", "()V", "getRemoteConfig", "setRemoteConfig", "getFlushAt", "setFlushAt", "getMaxQueueSize", "setMaxQueueSize", "getMaxBatchSize", "setMaxBatchSize", "getMaxRetries", "setMaxRetries", "getFlushIntervalSeconds", "setFlushIntervalSeconds", "getEncryption", "()Lcom/posthog/PostHogEncryption;", "setEncryption", "(Lcom/posthog/PostHogEncryption;)V", "getOnFeatureFlags", "()Lcom/posthog/PostHogOnFeatureFlags;", "setOnFeatureFlags", "(Lcom/posthog/PostHogOnFeatureFlags;)V", "getSessionReplay", "setSessionReplay", "getPropertiesSanitizer$annotations", "getPropertiesSanitizer", "()Lcom/posthog/PostHogPropertiesSanitizer;", "setPropertiesSanitizer", "(Lcom/posthog/PostHogPropertiesSanitizer;)V", "getGetAnonymousId", "()Lkotlin/jvm/functions/Function1;", "setGetAnonymousId", "(Lkotlin/jvm/functions/Function1;)V", "getReuseAnonymousId", "setReuseAnonymousId", "getPersonProfiles", "()Lcom/posthog/PersonProfiles;", "setPersonProfiles", "(Lcom/posthog/PersonProfiles;)V", "getSurveys", "setSurveys", "getProxy", "()Ljava/net/Proxy;", "setProxy", "(Ljava/net/Proxy;)V", "getSurveysConfig", "()Lcom/posthog/surveys/PostHogSurveysConfig;", "setSurveysConfig", "(Lcom/posthog/surveys/PostHogSurveysConfig;)V", "getLogs", "()Lcom/posthog/logs/PostHogLogsConfig;", "setLogs", "(Lcom/posthog/logs/PostHogLogsConfig;)V", "getRemoteConfigProvider", "()Lkotlin/jvm/functions/Function6;", "getQueueProvider$annotations", "getQueueProvider", "()Lkotlin/jvm/functions/Function5;", "getErrorTrackingConfig", "()Lcom/posthog/errortracking/PostHogErrorTrackingConfig;", "getReleaseIdentifier", "()Ljava/lang/String;", "setReleaseIdentifier", "(Ljava/lang/String;)V", "tracingHeadersList", "value", "tracingHeaders", "getTracingHeaders", "setTracingHeaders", "httpClient", "Lokhttp3/OkHttpClient;", "getHttpClient$annotations", "getHttpClient", "()Lokhttp3/OkHttpClient;", "setHttpClient", "(Lokhttp3/OkHttpClient;)V", "getApiKey", "getHost", "logger", "Lcom/posthog/internal/PostHogLogger;", "getLogger$annotations", "getLogger", "()Lcom/posthog/internal/PostHogLogger;", "setLogger", "(Lcom/posthog/internal/PostHogLogger;)V", "serializer", "Lcom/posthog/internal/PostHogSerializer;", "getSerializer$annotations", "getSerializer", "()Lcom/posthog/internal/PostHogSerializer;", "serializer$delegate", "Lkotlin/Lazy;", "context", "Lcom/posthog/internal/PostHogContext;", "getContext$annotations", "getContext", "()Lcom/posthog/internal/PostHogContext;", "setContext", "(Lcom/posthog/internal/PostHogContext;)V", "sdkName", "getSdkName$annotations", "getSdkName", "setSdkName", b.I, "getSdkVersion$annotations", "getSdkVersion", "setSdkVersion", "userAgent", "getUserAgent$posthog", "legacyStoragePrefix", "getLegacyStoragePrefix$annotations", "getLegacyStoragePrefix", "setLegacyStoragePrefix", "storagePrefix", "getStoragePrefix$annotations", "getStoragePrefix", "setStoragePrefix", "replayStoragePrefix", "getReplayStoragePrefix$annotations", "getReplayStoragePrefix", "setReplayStoragePrefix", "logsStoragePrefix", "getLogsStoragePrefix$annotations", "getLogsStoragePrefix", "setLogsStoragePrefix", "cachePreferences", "Lcom/posthog/internal/PostHogPreferences;", "getCachePreferences$annotations", "getCachePreferences", "()Lcom/posthog/internal/PostHogPreferences;", "setCachePreferences", "(Lcom/posthog/internal/PostHogPreferences;)V", "networkStatus", "Lcom/posthog/internal/PostHogNetworkStatus;", "getNetworkStatus$annotations", "getNetworkStatus", "()Lcom/posthog/internal/PostHogNetworkStatus;", "setNetworkStatus", "(Lcom/posthog/internal/PostHogNetworkStatus;)V", "snapshotEndpoint", "getSnapshotEndpoint$annotations", "getSnapshotEndpoint", "setSnapshotEndpoint", "sampleRateProvider", "Lkotlin/Function0;", "", "getSampleRateProvider$annotations", "getSampleRateProvider", "()Lkotlin/jvm/functions/Function0;", "setSampleRateProvider", "(Lkotlin/jvm/functions/Function0;)V", "remoteConfigHolder", "Lcom/posthog/internal/PostHogRemoteConfig;", "getRemoteConfigHolder$annotations", "getRemoteConfigHolder", "()Lcom/posthog/internal/PostHogRemoteConfig;", "setRemoteConfigHolder", "(Lcom/posthog/internal/PostHogRemoteConfig;)V", "dateProvider", "Lcom/posthog/internal/PostHogDateProvider;", "getDateProvider$annotations", "getDateProvider", "()Lcom/posthog/internal/PostHogDateProvider;", "setDateProvider", "(Lcom/posthog/internal/PostHogDateProvider;)V", "integrationsList", "", "Lcom/posthog/PostHogIntegration;", "integrationLock", "beforeSend", "Lcom/posthog/PostHogBeforeSend;", "beforeSendLock", "beforeSendList", "getBeforeSendList", "addBeforeSend", "", "removeBeforeSend", "integrations", "getIntegrations", "addIntegration", "integration", "removeIntegration", "evaluationEnvironments", "getEvaluationEnvironments$annotations", "getEvaluationEnvironments", "setEvaluationEnvironments", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class PostHogConfig {
    public static final String DEFAULT_EU_ASSETS_HOST = "https://eu-assets.i.posthog.com";
    public static final String DEFAULT_EU_HOST = "https://eu.i.posthog.com";
    public static final int DEFAULT_FEATURE_FLAG_CALLED_CACHE_SIZE = 1000;
    public static final int DEFAULT_FLUSH_AT = 20;
    public static final int DEFAULT_FLUSH_INTERVAL_SECONDS = 30;
    public static final String DEFAULT_HOST = "https://us.i.posthog.com";
    public static final int DEFAULT_MAX_BATCH_SIZE = 50;
    public static final int DEFAULT_MAX_QUEUE_SIZE = 1000;
    public static final String DEFAULT_US_ASSETS_HOST = "https://us-assets.i.posthog.com";
    public static final String DEFAULT_US_HOST = "https://us.i.posthog.com";
    private final String apiKey;
    private final List<PostHogBeforeSend> beforeSend;
    private final Object beforeSendLock;
    private PostHogPreferences cachePreferences;
    private PostHogContext context;
    private PostHogDateProvider dateProvider;
    private boolean debug;
    private PostHogEncryption encryption;
    private final PostHogErrorTrackingConfig errorTrackingConfig;
    private List<String> evaluationContexts;
    private int featureFlagCalledCacheSize;
    private int flushAt;
    private int flushIntervalSeconds;
    private Function1<? super UUID, UUID> getAnonymousId;
    private final String host;
    private OkHttpClient httpClient;
    private final Object integrationLock;
    private final List<PostHogIntegration> integrationsList;
    private String legacyStoragePrefix;
    private PostHogLogger logger;
    private PostHogLogsConfig logs;
    private String logsStoragePrefix;
    private int maxBatchSize;
    private int maxQueueSize;
    private int maxRetries;
    private PostHogNetworkStatus networkStatus;
    private PostHogOnFeatureFlags onFeatureFlags;
    private volatile boolean optOut;
    private PersonProfiles personProfiles;
    private boolean preloadFeatureFlags;
    private PostHogPropertiesSanitizer propertiesSanitizer;
    private Proxy proxy;
    private final Function5<PostHogConfig, PostHogApi, PostHogApiEndpoint, String, ExecutorService, PostHogQueueInterface<PostHogEvent>> queueProvider;
    private String releaseIdentifier;
    private boolean remoteConfig;
    private PostHogRemoteConfig remoteConfigHolder;
    private final Function6<PostHogConfig, PostHogApi, ExecutorService, PostHogDefaultPersonPropertiesProvider, PostHogOnRemoteConfigLoaded, PostHogFeatureFlagCalledProvider, PostHogFeatureFlagsInterface> remoteConfigProvider;
    private String replayStoragePrefix;
    private boolean reuseAnonymousId;
    private Function0<Double> sampleRateProvider;
    private String sdkName;
    private String sdkVersion;
    private boolean sendFeatureFlagEvent;

    /* JADX INFO: renamed from: serializer$delegate, reason: from kotlin metadata */
    private final Lazy serializer;
    private boolean sessionReplay;
    private boolean setDefaultPersonProperties;
    private String snapshotEndpoint;
    private String storagePrefix;
    private boolean surveys;
    private PostHogSurveysConfig surveysConfig;
    private volatile List<String> tracingHeadersList;

    /* JADX INFO: compiled from: PostHogConfig.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PostHogApiEndpoint.values().length];
            try {
                iArr[PostHogApiEndpoint.BATCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PostHogApiEndpoint.SNAPSHOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UUID _init_$lambda$0(UUID it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* synthetic */ void getCachePreferences$annotations() {
    }

    public static /* synthetic */ void getContext$annotations() {
    }

    public static /* synthetic */ void getDateProvider$annotations() {
    }

    @Deprecated(message = "Use evaluationContexts instead. This property will be removed in a future version.", replaceWith = @ReplaceWith(expression = "evaluationContexts", imports = {}))
    public static /* synthetic */ void getEvaluationEnvironments$annotations() {
    }

    public static /* synthetic */ void getHttpClient$annotations() {
    }

    public static /* synthetic */ void getLegacyStoragePrefix$annotations() {
    }

    public static /* synthetic */ void getLogger$annotations() {
    }

    public static /* synthetic */ void getLogsStoragePrefix$annotations() {
    }

    public static /* synthetic */ void getNetworkStatus$annotations() {
    }

    @Deprecated(message = "Use beforeSendList instead")
    public static /* synthetic */ void getPropertiesSanitizer$annotations() {
    }

    public static /* synthetic */ void getQueueProvider$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Remote config is now always enabled. This option is a no-op and will be removed in a future version.")
    public static /* synthetic */ void getRemoteConfig$annotations() {
    }

    public static /* synthetic */ void getRemoteConfigHolder$annotations() {
    }

    public static /* synthetic */ void getReplayStoragePrefix$annotations() {
    }

    public static /* synthetic */ void getSampleRateProvider$annotations() {
    }

    public static /* synthetic */ void getSdkName$annotations() {
    }

    public static /* synthetic */ void getSdkVersion$annotations() {
    }

    public static /* synthetic */ void getSerializer$annotations() {
    }

    public static /* synthetic */ void getSnapshotEndpoint$annotations() {
    }

    public static /* synthetic */ void getStoragePrefix$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PostHogConfig(String apiKey, String host, boolean z, boolean z2, boolean z3, int i, boolean z4, List<String> list, boolean z5, boolean z6, int i2, int i3, int i4, int i5, int i6, PostHogEncryption postHogEncryption, PostHogOnFeatureFlags postHogOnFeatureFlags, boolean z7, PostHogPropertiesSanitizer postHogPropertiesSanitizer, Function1<? super UUID, UUID> getAnonymousId, boolean z8, PersonProfiles personProfiles, boolean z9, Proxy proxy, PostHogSurveysConfig surveysConfig, PostHogLogsConfig logs, Function6<? super PostHogConfig, ? super PostHogApi, ? super ExecutorService, ? super PostHogDefaultPersonPropertiesProvider, ? super PostHogOnRemoteConfigLoaded, ? super PostHogFeatureFlagCalledProvider, ? extends PostHogFeatureFlagsInterface> remoteConfigProvider, Function5<? super PostHogConfig, ? super PostHogApi, ? super PostHogApiEndpoint, ? super String, ? super ExecutorService, ? extends PostHogQueueInterface<PostHogEvent>> queueProvider, PostHogErrorTrackingConfig errorTrackingConfig, String str) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(getAnonymousId, "getAnonymousId");
        Intrinsics.checkNotNullParameter(personProfiles, "personProfiles");
        Intrinsics.checkNotNullParameter(surveysConfig, "surveysConfig");
        Intrinsics.checkNotNullParameter(logs, "logs");
        Intrinsics.checkNotNullParameter(remoteConfigProvider, "remoteConfigProvider");
        Intrinsics.checkNotNullParameter(queueProvider, "queueProvider");
        Intrinsics.checkNotNullParameter(errorTrackingConfig, "errorTrackingConfig");
        this.debug = z;
        this.optOut = z2;
        this.sendFeatureFlagEvent = z3;
        this.featureFlagCalledCacheSize = i;
        this.preloadFeatureFlags = z4;
        this.evaluationContexts = list;
        this.setDefaultPersonProperties = z5;
        this.remoteConfig = z6;
        this.flushAt = i2;
        this.maxQueueSize = i3;
        this.maxBatchSize = i4;
        this.maxRetries = i5;
        this.flushIntervalSeconds = i6;
        this.encryption = postHogEncryption;
        this.onFeatureFlags = postHogOnFeatureFlags;
        this.sessionReplay = z7;
        this.propertiesSanitizer = postHogPropertiesSanitizer;
        this.getAnonymousId = getAnonymousId;
        this.reuseAnonymousId = z8;
        this.personProfiles = personProfiles;
        this.surveys = z9;
        this.proxy = proxy;
        this.surveysConfig = surveysConfig;
        this.logs = logs;
        this.remoteConfigProvider = remoteConfigProvider;
        this.queueProvider = queueProvider;
        this.errorTrackingConfig = errorTrackingConfig;
        this.releaseIdentifier = str;
        this.apiKey = StringsKt.trim((CharSequence) apiKey).toString();
        String string = StringsKt.trim((CharSequence) host).toString();
        this.host = StringsKt.isBlank(string) ? "https://us.i.posthog.com" : string;
        this.logger = new PostHogNoOpLogger();
        this.serializer = LazyKt.lazy(new Function0() { // from class: com.posthog.PostHogConfig$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PostHogConfig.serializer_delegate$lambda$8(this.f$0);
            }
        });
        this.sdkName = "posthog-java";
        this.sdkVersion = BuildConfig.VERSION_NAME;
        this.snapshotEndpoint = "/s/";
        this.dateProvider = new PostHogDeviceDateProvider();
        this.integrationsList = new ArrayList();
        this.integrationLock = new Object();
        this.beforeSend = new ArrayList();
        this.beforeSendLock = new Object();
    }

    public /* synthetic */ PostHogConfig(String str, String str2, boolean z, boolean z2, boolean z3, int i, boolean z4, List list, boolean z5, boolean z6, int i2, int i3, int i4, int i5, int i6, PostHogEncryption postHogEncryption, PostHogOnFeatureFlags postHogOnFeatureFlags, boolean z7, PostHogPropertiesSanitizer postHogPropertiesSanitizer, Function1 function1, boolean z8, PersonProfiles personProfiles, boolean z9, Proxy proxy, PostHogSurveysConfig postHogSurveysConfig, PostHogLogsConfig postHogLogsConfig, Function6 function6, Function5 function5, PostHogErrorTrackingConfig postHogErrorTrackingConfig, String str3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? "https://us.i.posthog.com" : str2, (i7 & 4) != 0 ? false : z, (i7 & 8) != 0 ? false : z2, (i7 & 16) != 0 ? true : z3, (i7 & 32) != 0 ? 1000 : i, (i7 & 64) != 0 ? true : z4, (i7 & 128) != 0 ? null : list, (i7 & 256) != 0 ? true : z5, (i7 & 512) == 0 ? z6 : true, (i7 & 1024) != 0 ? 20 : i2, (i7 & 2048) == 0 ? i3 : 1000, (i7 & 4096) != 0 ? 50 : i4, (i7 & 8192) != 0 ? 3 : i5, (i7 & 16384) != 0 ? 30 : i6, (i7 & 32768) != 0 ? null : postHogEncryption, (i7 & 65536) != 0 ? null : postHogOnFeatureFlags, (i7 & 131072) != 0 ? false : z7, (i7 & 262144) != 0 ? null : postHogPropertiesSanitizer, (i7 & 524288) != 0 ? new Function1() { // from class: com.posthog.PostHogConfig$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostHogConfig._init_$lambda$0((UUID) obj);
            }
        } : function1, (i7 & 1048576) != 0 ? false : z8, (i7 & 2097152) != 0 ? PersonProfiles.IDENTIFIED_ONLY : personProfiles, (i7 & 4194304) != 0 ? false : z9, (i7 & 8388608) != 0 ? null : proxy, (i7 & 16777216) != 0 ? new PostHogSurveysConfig() : postHogSurveysConfig, (i7 & 33554432) != 0 ? new PostHogLogsConfig() : postHogLogsConfig, (i7 & 67108864) != 0 ? new Function6() { // from class: com.posthog.PostHogConfig$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function6
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return PostHogConfig._init_$lambda$3((PostHogConfig) obj, (PostHogApi) obj2, (ExecutorService) obj3, (PostHogDefaultPersonPropertiesProvider) obj4, (PostHogOnRemoteConfigLoaded) obj5, (PostHogFeatureFlagCalledProvider) obj6);
            }
        } : function6, (i7 & 134217728) != 0 ? new Function5() { // from class: com.posthog.PostHogConfig$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return PostHogConfig._init_$lambda$4((PostHogConfig) obj, (PostHogApi) obj2, (PostHogApiEndpoint) obj3, (String) obj4, (ExecutorService) obj5);
            }
        } : function5, (i7 & 268435456) != 0 ? new PostHogErrorTrackingConfig(false, null, null, 7, null) : postHogErrorTrackingConfig, (i7 & 536870912) != 0 ? null : str3);
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final void setDebug(boolean z) {
        this.debug = z;
    }

    public final boolean getOptOut() {
        return this.optOut;
    }

    public final void setOptOut(boolean z) {
        this.optOut = z;
    }

    public final boolean getSendFeatureFlagEvent() {
        return this.sendFeatureFlagEvent;
    }

    public final void setSendFeatureFlagEvent(boolean z) {
        this.sendFeatureFlagEvent = z;
    }

    public final int getFeatureFlagCalledCacheSize() {
        return this.featureFlagCalledCacheSize;
    }

    public final void setFeatureFlagCalledCacheSize(int i) {
        this.featureFlagCalledCacheSize = i;
    }

    public final boolean getPreloadFeatureFlags() {
        return this.preloadFeatureFlags;
    }

    public final void setPreloadFeatureFlags(boolean z) {
        this.preloadFeatureFlags = z;
    }

    public final List<String> getEvaluationContexts() {
        return this.evaluationContexts;
    }

    public final void setEvaluationContexts(List<String> list) {
        this.evaluationContexts = list;
    }

    public final boolean getSetDefaultPersonProperties() {
        return this.setDefaultPersonProperties;
    }

    public final void setSetDefaultPersonProperties(boolean z) {
        this.setDefaultPersonProperties = z;
    }

    public final boolean getRemoteConfig() {
        return this.remoteConfig;
    }

    public final void setRemoteConfig(boolean z) {
        this.remoteConfig = z;
    }

    public final int getFlushAt() {
        return this.flushAt;
    }

    public final void setFlushAt(int i) {
        this.flushAt = i;
    }

    public final int getMaxQueueSize() {
        return this.maxQueueSize;
    }

    public final void setMaxQueueSize(int i) {
        this.maxQueueSize = i;
    }

    public final int getMaxBatchSize() {
        return this.maxBatchSize;
    }

    public final void setMaxBatchSize(int i) {
        this.maxBatchSize = i;
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public final void setMaxRetries(int i) {
        this.maxRetries = i;
    }

    public final int getFlushIntervalSeconds() {
        return this.flushIntervalSeconds;
    }

    public final void setFlushIntervalSeconds(int i) {
        this.flushIntervalSeconds = i;
    }

    public final PostHogEncryption getEncryption() {
        return this.encryption;
    }

    public final void setEncryption(PostHogEncryption postHogEncryption) {
        this.encryption = postHogEncryption;
    }

    public final PostHogOnFeatureFlags getOnFeatureFlags() {
        return this.onFeatureFlags;
    }

    public final void setOnFeatureFlags(PostHogOnFeatureFlags postHogOnFeatureFlags) {
        this.onFeatureFlags = postHogOnFeatureFlags;
    }

    public final boolean getSessionReplay() {
        return this.sessionReplay;
    }

    public final void setSessionReplay(boolean z) {
        this.sessionReplay = z;
    }

    public final PostHogPropertiesSanitizer getPropertiesSanitizer() {
        return this.propertiesSanitizer;
    }

    public final void setPropertiesSanitizer(PostHogPropertiesSanitizer postHogPropertiesSanitizer) {
        this.propertiesSanitizer = postHogPropertiesSanitizer;
    }

    public final Function1<UUID, UUID> getGetAnonymousId() {
        return this.getAnonymousId;
    }

    public final void setGetAnonymousId(Function1<? super UUID, UUID> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.getAnonymousId = function1;
    }

    public final boolean getReuseAnonymousId() {
        return this.reuseAnonymousId;
    }

    public final void setReuseAnonymousId(boolean z) {
        this.reuseAnonymousId = z;
    }

    public final PersonProfiles getPersonProfiles() {
        return this.personProfiles;
    }

    public final void setPersonProfiles(PersonProfiles personProfiles) {
        Intrinsics.checkNotNullParameter(personProfiles, "<set-?>");
        this.personProfiles = personProfiles;
    }

    public final boolean getSurveys() {
        return this.surveys;
    }

    public final void setSurveys(boolean z) {
        this.surveys = z;
    }

    public final Proxy getProxy() {
        return this.proxy;
    }

    public final void setProxy(Proxy proxy) {
        this.proxy = proxy;
    }

    public final PostHogSurveysConfig getSurveysConfig() {
        return this.surveysConfig;
    }

    public final void setSurveysConfig(PostHogSurveysConfig postHogSurveysConfig) {
        Intrinsics.checkNotNullParameter(postHogSurveysConfig, "<set-?>");
        this.surveysConfig = postHogSurveysConfig;
    }

    public final PostHogLogsConfig getLogs() {
        return this.logs;
    }

    public final void setLogs(PostHogLogsConfig postHogLogsConfig) {
        Intrinsics.checkNotNullParameter(postHogLogsConfig, "<set-?>");
        this.logs = postHogLogsConfig;
    }

    public final Function6<PostHogConfig, PostHogApi, ExecutorService, PostHogDefaultPersonPropertiesProvider, PostHogOnRemoteConfigLoaded, PostHogFeatureFlagCalledProvider, PostHogFeatureFlagsInterface> getRemoteConfigProvider() {
        return this.remoteConfigProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostHogRemoteConfig _init_$lambda$3(PostHogConfig config, PostHogApi api, ExecutorService executor, PostHogDefaultPersonPropertiesProvider postHogDefaultPersonPropertiesProvider, PostHogOnRemoteConfigLoaded postHogOnRemoteConfigLoaded, PostHogFeatureFlagCalledProvider postHogFeatureFlagCalledProvider) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(executor, "executor");
        if (postHogDefaultPersonPropertiesProvider == null) {
            postHogDefaultPersonPropertiesProvider = new PostHogDefaultPersonPropertiesProvider() { // from class: com.posthog.PostHogConfig$$ExternalSyntheticLambda3
                @Override // com.posthog.internal.PostHogDefaultPersonPropertiesProvider
                public final Map getDefaultPersonProperties() {
                    return MapsKt.emptyMap();
                }
            };
        }
        PostHogDefaultPersonPropertiesProvider postHogDefaultPersonPropertiesProvider2 = postHogDefaultPersonPropertiesProvider;
        if (postHogFeatureFlagCalledProvider == null) {
            postHogFeatureFlagCalledProvider = new PostHogFeatureFlagCalledProvider() { // from class: com.posthog.PostHogConfig$$ExternalSyntheticLambda4
                @Override // com.posthog.internal.PostHogFeatureFlagCalledProvider
                public final void onFeatureFlagCalled(String str, Object obj) {
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                }
            };
        }
        return new PostHogRemoteConfig(config, api, executor, postHogDefaultPersonPropertiesProvider2, postHogFeatureFlagCalledProvider, postHogOnRemoteConfigLoaded);
    }

    public final Function5<PostHogConfig, PostHogApi, PostHogApiEndpoint, String, ExecutorService, PostHogQueueInterface<PostHogEvent>> getQueueProvider() {
        return this.queueProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostHogQueue _init_$lambda$4(PostHogConfig config, PostHogApi api, PostHogApiEndpoint endpoint, String str, ExecutorService executor) {
        EndpointSpec<PostHogEvent> endpointSpecBatch;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(executor, "executor");
        int i = WhenMappings.$EnumSwitchMapping$0[endpoint.ordinal()];
        if (i == 1) {
            endpointSpecBatch = EndpointSpec.INSTANCE.batch(config, api, str);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            endpointSpecBatch = EndpointSpec.INSTANCE.snapshot(config, api, str);
        }
        return new PostHogQueue(config, endpointSpecBatch, executor);
    }

    public final PostHogErrorTrackingConfig getErrorTrackingConfig() {
        return this.errorTrackingConfig;
    }

    public final String getReleaseIdentifier() {
        return this.releaseIdentifier;
    }

    public final void setReleaseIdentifier(String str) {
        this.releaseIdentifier = str;
    }

    public final /* synthetic */ List getTracingHeaders() {
        List<String> list = this.tracingHeadersList;
        return list != null ? new ArrayList(list) : null;
    }

    public final void setTracingHeaders(List<String> list) {
        this.tracingHeadersList = list != null ? new ArrayList(list) : null;
    }

    public final OkHttpClient getHttpClient() {
        return this.httpClient;
    }

    public final void setHttpClient(OkHttpClient okHttpClient) {
        this.httpClient = okHttpClient;
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final String getHost() {
        return this.host;
    }

    public final PostHogLogger getLogger() {
        return this.logger;
    }

    public final void setLogger(PostHogLogger postHogLogger) {
        Intrinsics.checkNotNullParameter(postHogLogger, "<set-?>");
        this.logger = postHogLogger;
    }

    public final PostHogSerializer getSerializer() {
        return (PostHogSerializer) this.serializer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostHogSerializer serializer_delegate$lambda$8(PostHogConfig postHogConfig) {
        return new PostHogSerializer(postHogConfig);
    }

    public final PostHogContext getContext() {
        return this.context;
    }

    public final void setContext(PostHogContext postHogContext) {
        this.context = postHogContext;
    }

    public final String getSdkName() {
        return this.sdkName;
    }

    public final void setSdkName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sdkName = str;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final void setSdkVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sdkVersion = str;
    }

    public final String getUserAgent$posthog() {
        return this.sdkName + '/' + this.sdkVersion;
    }

    public final String getLegacyStoragePrefix() {
        return this.legacyStoragePrefix;
    }

    public final void setLegacyStoragePrefix(String str) {
        this.legacyStoragePrefix = str;
    }

    public final String getStoragePrefix() {
        return this.storagePrefix;
    }

    public final void setStoragePrefix(String str) {
        this.storagePrefix = str;
    }

    public final String getReplayStoragePrefix() {
        return this.replayStoragePrefix;
    }

    public final void setReplayStoragePrefix(String str) {
        this.replayStoragePrefix = str;
    }

    public final String getLogsStoragePrefix() {
        return this.logsStoragePrefix;
    }

    public final void setLogsStoragePrefix(String str) {
        this.logsStoragePrefix = str;
    }

    public final PostHogPreferences getCachePreferences() {
        return this.cachePreferences;
    }

    public final void setCachePreferences(PostHogPreferences postHogPreferences) {
        this.cachePreferences = postHogPreferences;
    }

    public final PostHogNetworkStatus getNetworkStatus() {
        return this.networkStatus;
    }

    public final void setNetworkStatus(PostHogNetworkStatus postHogNetworkStatus) {
        this.networkStatus = postHogNetworkStatus;
    }

    public final String getSnapshotEndpoint() {
        return this.snapshotEndpoint;
    }

    public final void setSnapshotEndpoint(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.snapshotEndpoint = str;
    }

    public final Function0<Double> getSampleRateProvider() {
        return this.sampleRateProvider;
    }

    public final void setSampleRateProvider(Function0<Double> function0) {
        this.sampleRateProvider = function0;
    }

    public final PostHogRemoteConfig getRemoteConfigHolder() {
        return this.remoteConfigHolder;
    }

    public final void setRemoteConfigHolder(PostHogRemoteConfig postHogRemoteConfig) {
        this.remoteConfigHolder = postHogRemoteConfig;
    }

    public final PostHogDateProvider getDateProvider() {
        return this.dateProvider;
    }

    public final void setDateProvider(PostHogDateProvider postHogDateProvider) {
        Intrinsics.checkNotNullParameter(postHogDateProvider, "<set-?>");
        this.dateProvider = postHogDateProvider;
    }

    public final List<PostHogBeforeSend> getBeforeSendList() {
        List<PostHogBeforeSend> list;
        synchronized (this.beforeSendLock) {
            list = CollectionsKt.toList(this.beforeSend);
            Unit unit = Unit.INSTANCE;
        }
        return list;
    }

    public final void addBeforeSend(PostHogBeforeSend beforeSend) {
        Intrinsics.checkNotNullParameter(beforeSend, "beforeSend");
        synchronized (this.beforeSendLock) {
            this.beforeSend.add(beforeSend);
        }
    }

    public final void removeBeforeSend(PostHogBeforeSend beforeSend) {
        Intrinsics.checkNotNullParameter(beforeSend, "beforeSend");
        synchronized (this.beforeSendLock) {
            this.beforeSend.remove(beforeSend);
        }
    }

    public final List<PostHogIntegration> getIntegrations() {
        List<PostHogIntegration> list;
        synchronized (this.integrationLock) {
            list = CollectionsKt.toList(this.integrationsList);
            Unit unit = Unit.INSTANCE;
        }
        return list;
    }

    public final void addIntegration(PostHogIntegration integration) {
        Intrinsics.checkNotNullParameter(integration, "integration");
        synchronized (this.integrationLock) {
            this.integrationsList.add(integration);
        }
    }

    public final void removeIntegration(PostHogIntegration integration) {
        Intrinsics.checkNotNullParameter(integration, "integration");
        synchronized (this.integrationLock) {
            this.integrationsList.remove(integration);
        }
    }

    public final List<String> getEvaluationEnvironments() {
        return this.evaluationContexts;
    }

    public final void setEvaluationEnvironments(List<String> list) {
        this.evaluationContexts = list;
    }
}

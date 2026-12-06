package com.posthog;

import com.amazon.device.iap.internal.c.b;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.gson.reflect.TypeToken;
import com.posthog.PostHogInterface;
import com.posthog.errortracking.PostHogErrorTrackingAutoCaptureIntegration;
import com.posthog.errortracking.PostHogErrorTrackingConfig;
import com.posthog.internal.EndpointSpec;
import com.posthog.internal.EvaluationReason;
import com.posthog.internal.FeatureFlag;
import com.posthog.internal.PostHogApi;
import com.posthog.internal.PostHogApiEndpoint;
import com.posthog.internal.PostHogContext;
import com.posthog.internal.PostHogContextKt;
import com.posthog.internal.PostHogDefaultPersonPropertiesProvider;
import com.posthog.internal.PostHogFeatureFlagCalledProvider;
import com.posthog.internal.PostHogFeatureFlagsInterface;
import com.posthog.internal.PostHogNoOpLogger;
import com.posthog.internal.PostHogOnRemoteConfigLoaded;
import com.posthog.internal.PostHogPreferences;
import com.posthog.internal.PostHogPrintLogger;
import com.posthog.internal.PostHogQueue;
import com.posthog.internal.PostHogQueueInterface;
import com.posthog.internal.PostHogRemoteConfig;
import com.posthog.internal.PostHogSendCachedEventsIntegration;
import com.posthog.internal.PostHogSerializer;
import com.posthog.internal.PostHogSessionManager;
import com.posthog.internal.PostHogThreadFactory;
import com.posthog.internal.PostHogUtilsKt;
import com.posthog.internal.errortracking.PostHogExceptionStepsBuffer;
import com.posthog.internal.errortracking.ThrowableCoercer;
import com.posthog.internal.replay.PostHogSessionReplayHandler;
import com.posthog.internal.surveys.PostHogSurveysHandler;
import com.posthog.logs.PostHogLogRecord;
import com.posthog.logs.PostHogLogSeverity;
import com.posthog.logs.PostHogLogger;
import com.posthog.surveys.Survey;
import com.posthog.vendor.uuid.TimeBasedEpochGenerator;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PostHog.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 º\u00012\u00020\u00012\u00020\u0002:\u0002º\u0001BE\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u00107\u001a\u000208\"\b\b\u0000\u00109*\u00020:2\u0006\u0010;\u001a\u0002H9H\u0016¢\u0006\u0002\u0010<J\u0010\u0010=\u001a\u0002082\u0006\u0010;\u001a\u00020:H\u0002J\u0018\u0010>\u001a\u0002082\u0006\u0010;\u001a\u00020:2\u0006\u0010?\u001a\u00020@H\u0002J\b\u0010A\u001a\u000208H\u0016J\u0088\u0001\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e0*2\u0006\u0010H\u001a\u00020\u001f2\u0014\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010Q2\u0014\u0010R\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010Q2\u0014\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010Q2\u0014\u0010T\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010Q2\b\b\u0002\u0010U\u001a\u00020\n2\b\b\u0002\u0010V\u001a\u00020\nH\u0002J\u001c\u0010W\u001a\u0002082\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e0*H\u0002J|\u0010Y\u001a\u0002082\u0006\u0010Z\u001a\u00020\u001f2\b\u0010H\u001a\u0004\u0018\u00010\u001f2\u0014\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010Q2\u0014\u0010R\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010Q2\u0014\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010Q2\u0014\u0010T\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010Q2\b\u0010[\u001a\u0004\u0018\u00010\\H\u0016J&\u0010]\u001a\u0002082\u0006\u0010^\u001a\u00020_2\u0014\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010QH\u0016J&\u0010`\u001a\u0002082\u0006\u0010a\u001a\u00020\u001f2\u0014\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010QH\u0016JQ\u0010b\u001a\u0002082\u0006\u0010a\u001a\u00020\u001f2\u0006\u0010c\u001a\u00020d2\u0014\u0010e\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010Q2\b\u0010f\u001a\u0004\u0018\u00010\u001f2\b\u0010g\u001a\u0004\u0018\u00010\u001f2\b\u0010h\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0002\u0010iJQ\u0010j\u001a\u0002082\u0006\u0010a\u001a\u00020\u001f2\u0006\u0010c\u001a\u00020d2\u0014\u0010e\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010Q2\b\u0010f\u001a\u0004\u0018\u00010\u001f2\b\u0010g\u001a\u0004\u0018\u00010\u001f2\b\u0010h\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0002\u0010iJ(\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e0Q2\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e0QH\u0002J\u0010\u0010m\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020\u000eH\u0002J\u0010\u0010n\u001a\u0002082\u0006\u0010a\u001a\u00020\u001fH\u0002J\u0010\u0010o\u001a\u00020\n2\u0006\u0010p\u001a\u00020:H\u0002J\b\u0010q\u001a\u000208H\u0016J\b\u0010r\u001a\u000208H\u0016J\b\u0010s\u001a\u00020\nH\u0016J&\u0010t\u001a\u0002082\u0006\u0010u\u001a\u00020\u001f2\u0014\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010QH\u0016J\u0010\u0010v\u001a\u0002082\u0006\u0010v\u001a\u00020\u001fH\u0016J\u001a\u0010w\u001a\u0002082\u0006\u0010x\u001a\u00020\u001f2\b\u0010y\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010z\u001a\u0002082\u0006\u0010x\u001a\u00020\u001f2\b\u0010y\u001a\u0004\u0018\u00010\u001fH\u0016J\u0014\u0010{\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e0QH\u0002J6\u0010|\u001a\u0002082\u0014\u0010R\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010Q2\u0016\b\u0002\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010QH\u0002J&\u0010}\u001a\u0002082\u0006\u0010~\u001a\u00020\u001f2\u0014\u0010\u007f\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010QH\u0002J=\u0010\u0080\u0001\u001a\u0002082\u0006\u0010H\u001a\u00020\u001f2\u0014\u0010R\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010Q2\u0014\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010QH\u0016J7\u0010\u0081\u0001\u001a\u0002082\u0015\u0010\u0082\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010Q2\u0015\u0010\u0083\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010QH\u0016J?\u0010\u0084\u0001\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020\u001f2\u0015\u0010\u0082\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010Q2\u0015\u0010\u0083\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010QH\u0002JH\u0010\u0085\u0001\u001a\u00020\n2\u0006\u0010H\u001a\u00020\u001f2\u0015\u0010\u0082\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010Q2\u0015\u0010\u0083\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010Q2\u0007\u0010\u0086\u0001\u001a\u00020\u001fH\u0002J\t\u0010\u0087\u0001\u001a\u00020\nH\u0002J\u001d\u0010\u0088\u0001\u001a\u00020\n2\u0007\u0010\u0089\u0001\u001a\u00020\u001f2\t\b\u0002\u0010\u008a\u0001\u001a\u00020\nH\u0002J0\u0010\u008d\u0001\u001a\u0002082\u0006\u0010~\u001a\u00020\u001f2\u0007\u0010\u008e\u0001\u001a\u00020\u001f2\u0014\u0010\u007f\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0018\u00010QH\u0016J\u0014\u0010\u008f\u0001\u001a\u0002082\t\u0010\u0090\u0001\u001a\u0004\u0018\u000106H\u0002J\u0013\u0010\t\u001a\u0002082\t\u0010\u0090\u0001\u001a\u0004\u0018\u000106H\u0016J\u001f\u0010\u0091\u0001\u001a\u0002082\u0007\u0010\u0092\u0001\u001a\u0002062\u000b\b\u0002\u0010\u0090\u0001\u001a\u0004\u0018\u000106H\u0002J\u001f\u0010\u0093\u0001\u001a\u0002082\t\u0010\u0092\u0001\u001a\u0004\u0018\u0001062\t\u0010\u0090\u0001\u001a\u0004\u0018\u000106H\u0002J,\u0010\u0094\u0001\u001a\u00020\n2\u0007\u0010\u008e\u0001\u001a\u00020\u001f2\u0007\u0010\u0095\u0001\u001a\u00020\n2\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0003\u0010\u0097\u0001J/\u0010\u0098\u0001\u001a\u0002082\u0007\u0010\u008e\u0001\u001a\u00020\u001f2\b\u0010B\u001a\u0004\u0018\u00010\u000e2\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0003\u0010\u0099\u0001J0\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u000e2\u0007\u0010\u008e\u0001\u001a\u00020\u001f2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0003\u0010\u009b\u0001J\u0013\u0010\u009c\u0001\u001a\f\u0012\u0005\u0012\u00030\u009e\u0001\u0018\u00010\u009d\u0001H\u0016J\u001f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u000e2\u0007\u0010\u008e\u0001\u001a\u00020\u001f2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u000eH\u0017J&\u0010 \u0001\u001a\u0005\u0018\u00010\u009e\u00012\u0007\u0010\u008e\u0001\u001a\u00020\u001f2\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0003\u0010¡\u0001J\t\u0010¢\u0001\u001a\u000208H\u0016J%\u0010£\u0001\u001a\u0002082\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e0Q2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0011\u0010¤\u0001\u001a\u0002082\u0006\u0010\t\u001a\u00020\nH\u0016J-\u0010¥\u0001\u001a\u0002082\u0006\u0010~\u001a\u00020\u001f2\u0012\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e0Q2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001b\u0010¦\u0001\u001a\u0002082\b\u0010~\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\t\u001a\u00020\nH\u0016J\t\u0010§\u0001\u001a\u000208H\u0016J\u001a\u0010¨\u0001\u001a\u0002082\u0007\u0010\u008e\u0001\u001a\u00020\u001f2\u0006\u0010B\u001a\u00020\u000eH\u0016J\u0012\u0010©\u0001\u001a\u0002082\u0007\u0010\u008e\u0001\u001a\u00020\u001fH\u0016J\b\u0010H\u001a\u00020\u001fH\u0016J\t\u0010ª\u0001\u001a\u00020\u001fH\u0016J\t\u0010«\u0001\u001a\u00020\u001fH\u0016J\t\u0010¬\u0001\u001a\u000208H\u0016J\t\u0010\u00ad\u0001\u001a\u000208H\u0016J\t\u0010®\u0001\u001a\u00020\nH\u0016J\u001b\u0010¯\u0001\u001a\u0004\u0018\u0001H9\"\b\b\u0000\u00109*\u00020:H\u0016¢\u0006\u0003\u0010°\u0001J\t\u0010±\u0001\u001a\u00020\nH\u0002J\t\u0010²\u0001\u001a\u00020\nH\u0002J\t\u0010³\u0001\u001a\u00020\nH\u0016J\t\u0010´\u0001\u001a\u00020\nH\u0002J\u0012\u0010µ\u0001\u001a\u0002082\u0007\u0010¶\u0001\u001a\u00020\nH\u0016J\t\u0010·\u0001\u001a\u000208H\u0016J\f\u0010¸\u0001\u001a\u0005\u0018\u00010¹\u0001H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010%\u001a\u0004\u0018\u00010&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\"\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u001f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0+0*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010C\u001a\u00020\u001f2\u0006\u0010B\u001a\u00020\u001f8C@BX\u0082\u000e¢\u0006\f\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010H\u001a\u00020\u001f2\u0006\u0010B\u001a\u00020\u001f8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR&\u0010K\u001a\u00020\n2\u0006\u0010B\u001a\u00020\n8B@BX\u0082\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR)\u0010\u008b\u0001\u001a\u00020\n2\u0006\u0010B\u001a\u00020\n8B@BX\u0082\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0001\u0010L\"\u0005\b\u008c\u0001\u0010N¨\u0006»\u0001"}, d2 = {"Lcom/posthog/PostHog;", "Lcom/posthog/PostHogInterface;", "Lcom/posthog/PostHogStateless;", "queueExecutor", "Ljava/util/concurrent/ExecutorService;", "replayExecutor", "logsExecutor", "remoteConfigExecutor", "cachedEventsExecutor", "reloadFeatureFlags", "", "<init>", "(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;Z)V", "anonymousLock", "", "deviceIdLock", "identifiedLock", "groupsLock", "personProcessingLock", "featureFlagsCalledLock", "cachedPersonPropertiesLock", "replayQueue", "Lcom/posthog/internal/PostHogQueueInterface;", "Lcom/posthog/PostHogEvent;", "logsQueue", "Lcom/posthog/logs/PostHogLogRecord;", "logger", "Lcom/posthog/logs/PostHogLogger;", "getLogger", "()Lcom/posthog/logs/PostHogLogger;", "lastScreenName", "", "logsRateCapLock", "logsRateCapWindowStartMillis", "", "logsRateCapWindowCount", "", "remoteConfig", "Lcom/posthog/internal/PostHogRemoteConfig;", "getRemoteConfig", "()Lcom/posthog/internal/PostHogRemoteConfig;", "featureFlagsCalled", "", "", "cachedPersonPropertiesHash", "sessionReplayHandler", "Lcom/posthog/internal/replay/PostHogSessionReplayHandler;", "surveysHandler", "Lcom/posthog/internal/surveys/PostHogSurveysHandler;", "exceptionStepsBuffer", "Lcom/posthog/internal/errortracking/PostHogExceptionStepsBuffer;", "isIdentifiedLoaded", "isPersonProcessingLoaded", "internalOnFeatureFlagsLoaded", "Lcom/posthog/PostHogOnFeatureFlags;", "setup", "", "T", "Lcom/posthog/PostHogConfig;", "config", "(Lcom/posthog/PostHogConfig;)V", "notifyIntegrationsRemoteConfig", "legacyPreferences", "serializer", "Lcom/posthog/internal/PostHogSerializer;", "close", "value", "anonymousId", "getAnonymousIdInternal", "()Ljava/lang/String;", "setAnonymousId", "(Ljava/lang/String;)V", "distinctId", "getDistinctId", "setDistinctId", "isIdentified", "()Z", "setIdentified", "(Z)V", "buildProperties", DiagnosticsEntry.PROPERTIES_KEY, "", "userProperties", "userPropertiesSetOnce", "groups", "appendSharedProps", "appendGroups", "stampCachedScreenName", "props", "capture", "event", "timestamp", "Ljava/util/Date;", "captureException", "throwable", "", "addExceptionStep", "message", "captureLog", SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY, "Lcom/posthog/logs/PostHogLogSeverity;", "attributes", "traceId", "spanId", "traceFlags", "(Ljava/lang/String;Lcom/posthog/logs/PostHogLogSeverity;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "captureLogInternal", "deepCopyAttributes", "map", "deepCopyValue", "safeLog", "acquireLogsRateCap", "cfg", "optIn", "optOut", "isOptOut", "screen", "screenTitle", "alias", "captureFeatureView", "flag", "flagVariant", "captureFeatureInteraction", "getDefaultPersonProperties", "setPersonPropertiesForFlagsIfNeeded", "setGroupPropertiesForFlagsIfNeeded", "type", "groupProperties", "identify", "setPersonProperties", "userPropertiesToSet", "userPropertiesToSetOnce", "getPersonPropertiesHash", "shouldCapturePersonPropertiesEvent", "duplicateLogMessage", "hasPersonProcessing", "requirePersonProcessing", "functionName", "ignoreMessage", "isPersonProcessingEnabled", "setPersonProcessingEnabled", "group", "key", "notifyFeatureFlagsCallback", "onFeatureFlags", "loadFeatureFlagsRequest", "internalOnFeatureFlags", "loadRemoteConfigRequest", "isFeatureEnabled", "defaultValue", "sendFeatureFlagEvent", "(Ljava/lang/String;ZLjava/lang/Boolean;)Z", "sendFeatureFlagCalled", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Boolean;)V", "getFeatureFlag", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Boolean;)Ljava/lang/Object;", "getAllFeatureFlags", "", "Lcom/posthog/FeatureFlagResult;", "getFeatureFlagPayload", "getFeatureFlagResult", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/posthog/FeatureFlagResult;", "flush", "setPersonPropertiesForFlags", "resetPersonPropertiesForFlags", "setGroupPropertiesForFlags", "resetGroupPropertiesForFlags", b.au, "register", "unregister", "getAnonymousId", "getDeviceId", "startSession", "endSession", "isSessionActive", "getConfig", "()Lcom/posthog/PostHogConfig;", "isSessionReplayConfigEnabled", "isSessionReplayFlagEnabled", "isSessionReplayActive", "shouldRecordSession", "startSessionReplay", "resumeCurrent", "stopSessionReplay", "getSessionId", "Ljava/util/UUID;", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHog extends PostHogStateless implements PostHogInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> apiKeys;
    private static PostHogInterface defaultSharedInstance;
    private static PostHogInterface shared;
    private final Object anonymousLock;
    private final ExecutorService cachedEventsExecutor;
    private String cachedPersonPropertiesHash;
    private final Object cachedPersonPropertiesLock;
    private final Object deviceIdLock;
    private volatile PostHogExceptionStepsBuffer exceptionStepsBuffer;
    private final Map<String, List<Object>> featureFlagsCalled;
    private final Object featureFlagsCalledLock;
    private final Object groupsLock;
    private final Object identifiedLock;
    private final PostHogOnFeatureFlags internalOnFeatureFlagsLoaded;
    private boolean isIdentified;
    private boolean isIdentifiedLoaded;
    private boolean isPersonProcessingEnabled;
    private boolean isPersonProcessingLoaded;
    private volatile String lastScreenName;
    private final PostHogLogger logger;
    private final ExecutorService logsExecutor;
    private PostHogQueueInterface<PostHogLogRecord> logsQueue;
    private final Object logsRateCapLock;
    private int logsRateCapWindowCount;
    private long logsRateCapWindowStartMillis;
    private final Object personProcessingLock;
    private final ExecutorService queueExecutor;
    private final boolean reloadFeatureFlags;
    private final ExecutorService remoteConfigExecutor;
    private final ExecutorService replayExecutor;
    private PostHogQueueInterface<PostHogEvent> replayQueue;
    private PostHogSessionReplayHandler sessionReplayHandler;
    private PostHogSurveysHandler surveysHandler;

    public /* synthetic */ PostHog(ExecutorService executorService, ExecutorService executorService2, ExecutorService executorService3, ExecutorService executorService4, ExecutorService executorService5, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(executorService, executorService2, executorService3, executorService4, executorService5, z);
    }

    /* synthetic */ PostHog(ScheduledExecutorService scheduledExecutorService, ScheduledExecutorService scheduledExecutorService2, ScheduledExecutorService scheduledExecutorService3, ScheduledExecutorService scheduledExecutorService4, ScheduledExecutorService scheduledExecutorService5, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Executors.newSingleThreadScheduledExecutor(new PostHogThreadFactory("PostHogQueueThread")) : scheduledExecutorService, (i & 2) != 0 ? Executors.newSingleThreadScheduledExecutor(new PostHogThreadFactory("PostHogReplayQueueThread")) : scheduledExecutorService2, (i & 4) != 0 ? Executors.newSingleThreadScheduledExecutor(new PostHogThreadFactory("PostHogLogsQueueThread")) : scheduledExecutorService3, (i & 8) != 0 ? Executors.newSingleThreadScheduledExecutor(new PostHogThreadFactory("PostHogRemoteConfigThread")) : scheduledExecutorService4, (i & 16) != 0 ? Executors.newSingleThreadScheduledExecutor(new PostHogThreadFactory("PostHogSendCachedEventsThread")) : scheduledExecutorService5, (i & 32) != 0 ? true : z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private PostHog(ExecutorService executorService, ExecutorService executorService2, ExecutorService executorService3, ExecutorService executorService4, ExecutorService executorService5, boolean z) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        this.queueExecutor = executorService;
        this.replayExecutor = executorService2;
        this.logsExecutor = executorService3;
        this.remoteConfigExecutor = executorService4;
        this.cachedEventsExecutor = executorService5;
        this.reloadFeatureFlags = z;
        this.anonymousLock = new Object();
        this.deviceIdLock = new Object();
        this.identifiedLock = new Object();
        this.groupsLock = new Object();
        this.personProcessingLock = new Object();
        this.featureFlagsCalledLock = new Object();
        this.cachedPersonPropertiesLock = new Object();
        this.logger = new PostHogLogger(new Function3() { // from class: com.posthog.PostHog$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PostHog.logger$lambda$0(this.f$0, (String) obj, (PostHogLogSeverity) obj2, (Map) obj3);
            }
        });
        this.logsRateCapLock = new Object();
        this.featureFlagsCalled = new LinkedHashMap();
        this.internalOnFeatureFlagsLoaded = new PostHogOnFeatureFlags() { // from class: com.posthog.PostHog$$ExternalSyntheticLambda6
            @Override // com.posthog.PostHogOnFeatureFlags
            public final void loaded() {
                PostHog.internalOnFeatureFlagsLoaded$lambda$2(this.f$0);
            }
        };
    }

    @Override // com.posthog.PostHogInterface
    public PostHogLogger getLogger() {
        return this.logger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit logger$lambda$0(PostHog postHog, String message, PostHogLogSeverity severity, Map map) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(severity, "severity");
        postHog.captureLogInternal(message, severity, map, null, null, null);
        return Unit.INSTANCE;
    }

    private final PostHogRemoteConfig getRemoteConfig() {
        PostHogConfig postHogConfig = this.config;
        if (postHogConfig != null) {
            return postHogConfig.getRemoteConfigHolder();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void internalOnFeatureFlagsLoaded$lambda$2(PostHog postHog) {
        if (postHog.sessionReplayHandler == null || !postHog.isSessionReplayConfigEnabled()) {
            return;
        }
        postHog.startSessionReplay(true);
    }

    @Override // com.posthog.PostHogStateless, com.posthog.PostHogCoreInterface
    public <T extends PostHogConfig> void setup(T config) {
        final T t;
        List<Survey> listEmptyList;
        Intrinsics.checkNotNullParameter(config, "config");
        synchronized (getSetupLock()) {
            try {
            } catch (Throwable th) {
                th = th;
                t = config;
            }
            if (getEnabled()) {
                config.getLogger().log("Setup called despite already being setup!");
                return;
            }
            config.setLogger(config.getLogger() instanceof PostHogNoOpLogger ? new PostHogPrintLogger(config) : config.getLogger());
            if (config.getApiKey().length() == 0) {
                config.getLogger().log("PostHog SDK is disabled because the API key is required and was empty after trimming whitespace.");
                return;
            }
            if (!apiKeys.add(config.getApiKey())) {
                config.getLogger().log("API Key: " + config.getApiKey() + " already has a PostHog instance.");
            }
            PostHogPreferences cachePreferences = config.getCachePreferences();
            if (cachePreferences == null) {
                cachePreferences = getMemoryPreferences();
            }
            config.setCachePreferences(cachePreferences);
            PostHogApi postHogApi = new PostHogApi(config);
            t = config;
            try {
                PostHogQueueInterface<PostHogEvent> postHogQueueInterfaceInvoke = config.getQueueProvider().invoke(t, postHogApi, PostHogApiEndpoint.BATCH, config.getStoragePrefix(), this.queueExecutor);
                PostHogQueueInterface<PostHogEvent> postHogQueueInterfaceInvoke2 = t.getQueueProvider().invoke(t, postHogApi, PostHogApiEndpoint.SNAPSHOT, t.getReplayStoragePrefix(), this.replayExecutor);
                PostHogQueue postHogQueue = new PostHogQueue(t, EndpointSpec.INSTANCE.logs(t, postHogApi, t.getLogsStoragePrefix()), this.logsExecutor);
                PostHogFeatureFlagsInterface postHogFeatureFlagsInterfaceInvoke = t.getRemoteConfigProvider().invoke(t, postHogApi, this.remoteConfigExecutor, new PostHogDefaultPersonPropertiesProvider() { // from class: com.posthog.PostHog$$ExternalSyntheticLambda2
                    @Override // com.posthog.internal.PostHogDefaultPersonPropertiesProvider
                    public final Map getDefaultPersonProperties() {
                        return this.f$0.getDefaultPersonProperties();
                    }
                }, new PostHogOnRemoteConfigLoaded() { // from class: com.posthog.PostHog$$ExternalSyntheticLambda1
                    @Override // com.posthog.internal.PostHogOnRemoteConfigLoaded
                    public final void loaded() {
                        PostHog.setup$lambda$9$lambda$3(this.f$0, t);
                    }
                }, new PostHogFeatureFlagCalledProvider() { // from class: com.posthog.PostHog$$ExternalSyntheticLambda3
                    @Override // com.posthog.internal.PostHogFeatureFlagCalledProvider
                    public final void onFeatureFlagCalled(String str, Object obj) {
                        PostHog.setup$lambda$9$lambda$5(this.f$0, str, obj);
                    }
                });
                Object value = getPreferences().getValue("opt-out", Boolean.valueOf(t.getOptOut()));
                Boolean bool = value instanceof Boolean ? (Boolean) value : null;
                if (bool != null) {
                    bool.booleanValue();
                    t.setOptOut(bool.booleanValue());
                }
                PostHogSendCachedEventsIntegration postHogSendCachedEventsIntegration = new PostHogSendCachedEventsIntegration(t, postHogApi, this.cachedEventsExecutor);
                this.config = t;
                setQueue(postHogQueueInterfaceInvoke);
                this.replayQueue = postHogQueueInterfaceInvoke2;
                this.logsQueue = postHogQueue;
                if (t.getErrorTrackingConfig().getExceptionSteps().getEnabled()) {
                    int maxBytes = t.getErrorTrackingConfig().getExceptionSteps().getMaxBytes();
                    if (maxBytes > 0) {
                        this.exceptionStepsBuffer = new PostHogExceptionStepsBuffer(maxBytes, t.getSerializer(), t.getLogger());
                    } else {
                        t.getLogger().log("Exception steps disabled: maxBytes (" + maxBytes + ") must be greater than 0.");
                    }
                }
                if (postHogFeatureFlagsInterfaceInvoke instanceof PostHogRemoteConfig) {
                    t.setRemoteConfigHolder((PostHogRemoteConfig) postHogFeatureFlagsInterfaceInvoke);
                }
                t.addIntegration(postHogSendCachedEventsIntegration);
                t.addIntegration(new PostHogErrorTrackingAutoCaptureIntegration(t));
                legacyPreferences(t, t.getSerializer());
                super.setEnabled(true);
                getDeviceId();
                postHogQueueInterfaceInvoke.start();
                postHogQueue.start();
                PostHogSessionManager.INSTANCE.setOnSessionIdChangedListener$posthog(new Function0() { // from class: com.posthog.PostHog$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PostHog.setup$lambda$9$lambda$7(this.f$0, t);
                    }
                });
                startSession();
                for (PostHogIntegration postHogIntegration : t.getIntegrations()) {
                    try {
                        postHogIntegration.install(this);
                        if (postHogIntegration instanceof PostHogSessionReplayHandler) {
                            this.sessionReplayHandler = (PostHogSessionReplayHandler) postHogIntegration;
                            if (isSessionReplayConfigEnabled()) {
                                startSessionReplay(true);
                            }
                        } else if (postHogIntegration instanceof PostHogSurveysHandler) {
                            this.surveysHandler = (PostHogSurveysHandler) postHogIntegration;
                            try {
                                PostHogRemoteConfig remoteConfig = getRemoteConfig();
                                if (remoteConfig == null || (listEmptyList = remoteConfig.getSurveys()) == null) {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                ((PostHogSurveysHandler) postHogIntegration).onSurveysLoaded(listEmptyList);
                            } catch (Throwable th2) {
                                t.getLogger().log("Pushing cached surveys to integration failed: " + th2 + '.');
                            }
                        }
                    } catch (Throwable th3) {
                        t.getLogger().log("Integration " + postHogIntegration.getClass().getName() + " failed to install: " + th3 + '.');
                    }
                }
                if (this.reloadFeatureFlags) {
                    if (t.getRemoteConfig()) {
                        loadRemoteConfigRequest(this.internalOnFeatureFlagsLoaded, t.getOnFeatureFlags());
                    } else if (t.getPreloadFeatureFlags()) {
                        reloadFeatureFlags(t.getOnFeatureFlags());
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                t.getLogger().log("Setup failed: " + th + '.');
                Unit unit = Unit.INSTANCE;
            }
            Unit unit2 = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$9$lambda$3(PostHog postHog, PostHogConfig postHogConfig) {
        List<Survey> listEmptyList;
        try {
            PostHogRemoteConfig remoteConfig = postHog.getRemoteConfig();
            if (remoteConfig == null || (listEmptyList = remoteConfig.getSurveys()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            PostHogSurveysHandler postHogSurveysHandler = postHog.surveysHandler;
            if (postHogSurveysHandler != null) {
                postHogSurveysHandler.onSurveysLoaded(listEmptyList);
            }
        } catch (Throwable th) {
            postHogConfig.getLogger().log("Failed to notify surveys loaded: " + th + '.');
        }
        postHog.notifyIntegrationsRemoteConfig(postHogConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$9$lambda$5(PostHog postHog, String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        sendFeatureFlagCalled$default(postHog, key, obj, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$9$lambda$7(PostHog postHog, PostHogConfig postHogConfig) {
        try {
            PostHogSessionReplayHandler postHogSessionReplayHandler = postHog.sessionReplayHandler;
            if (postHogSessionReplayHandler != null) {
                postHogSessionReplayHandler.onSessionIdChanged();
            }
        } catch (Throwable th) {
            postHogConfig.getLogger().log("onSessionIdChanged listener failed: " + th + '.');
        }
        return Unit.INSTANCE;
    }

    private final void notifyIntegrationsRemoteConfig(PostHogConfig config) {
        for (PostHogIntegration postHogIntegration : config.getIntegrations()) {
            try {
                postHogIntegration.onRemoteConfig();
            } catch (Throwable th) {
                config.getLogger().log("Integration " + postHogIntegration.getClass().getName() + " onRemoteConfig failed: " + th + '.');
            }
        }
    }

    private final void legacyPreferences(PostHogConfig config, PostHogSerializer serializer) {
        Object value$default = PostHogPreferences.DefaultImpls.getValue$default(getPreferences(), config.getApiKey(), null, 2, null);
        String str = value$default instanceof String ? (String) value$default : null;
        if (str != null) {
            try {
                Map map = (Map) serializer.getGson().fromJson(new StringReader(str), new TypeToken<Map<String, ? extends Object>>() { // from class: com.posthog.PostHog$legacyPreferences$lambda$12$$inlined$deserialize$1
                }.getType());
                if (map != null) {
                    Object obj = map.get("anonymousId");
                    String str2 = obj instanceof String ? (String) obj : null;
                    Object obj2 = map.get("distinctId");
                    String str3 = obj2 instanceof String ? (String) obj2 : null;
                    String str4 = str2;
                    if (str4 != null && !StringsKt.isBlank(str4)) {
                        setAnonymousId(str2);
                    }
                    String str5 = str3;
                    if (str5 != null && !StringsKt.isBlank(str5)) {
                        setDistinctId(str3);
                    }
                    getPreferences().remove(config.getApiKey());
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                config.getLogger().log("Legacy cached prefs: " + str + " failed to parse: " + th + '.');
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    @Override // com.posthog.PostHogStateless, com.posthog.PostHogCoreInterface
    public void close() {
        com.posthog.internal.PostHogLogger logger;
        synchronized (getSetupLock()) {
            try {
            } catch (Throwable th) {
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig != null && (logger = postHogConfig.getLogger()) != null) {
                    logger.log("Close failed: " + th + '.');
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (isEnabled()) {
                setEnabled(false);
                PostHogConfig postHogConfig2 = this.config;
                if (postHogConfig2 != null) {
                    apiKeys.remove(postHogConfig2.getApiKey());
                    for (PostHogIntegration postHogIntegration : postHogConfig2.getIntegrations()) {
                        try {
                            postHogIntegration.uninstall();
                            if (postHogIntegration instanceof PostHogSessionReplayHandler) {
                                this.sessionReplayHandler = null;
                            } else if (postHogIntegration instanceof PostHogSurveysHandler) {
                                this.surveysHandler = null;
                            }
                        } catch (Throwable th2) {
                            postHogConfig2.getLogger().log("Integration " + postHogIntegration.getClass().getName() + " failed to uninstall: " + th2 + '.');
                        }
                    }
                }
                PostHogQueueInterface<PostHogEvent> queue = getQueue();
                if (queue != null) {
                    queue.stop();
                }
                PostHogQueueInterface<PostHogEvent> postHogQueueInterface = this.replayQueue;
                if (postHogQueueInterface != null) {
                    postHogQueueInterface.stop();
                }
                PostHogQueueInterface<PostHogLogRecord> postHogQueueInterface2 = this.logsQueue;
                if (postHogQueueInterface2 != null) {
                    postHogQueueInterface2.stop();
                }
                this.featureFlagsCalled.clear();
                this.lastScreenName = null;
                PostHogSessionManager.INSTANCE.setOnSessionIdChangedListener$posthog(null);
                PostHogExceptionStepsBuffer postHogExceptionStepsBuffer = this.exceptionStepsBuffer;
                if (postHogExceptionStepsBuffer != null) {
                    postHogExceptionStepsBuffer.clear();
                }
                this.exceptionStepsBuffer = null;
                endSession();
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    private final String getAnonymousIdInternal() {
        String string;
        Function1<UUID, UUID> getAnonymousId;
        synchronized (this.anonymousLock) {
            Object value$default = PostHogPreferences.DefaultImpls.getValue$default(getPreferences(), "anonymousId", null, 2, null);
            string = value$default instanceof String ? (String) value$default : null;
            String str = string;
            if (str == null || StringsKt.isBlank(str)) {
                UUID uuidGenerate = TimeBasedEpochGenerator.INSTANCE.generate();
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig != null && (getAnonymousId = postHogConfig.getGetAnonymousId()) != null) {
                    uuidGenerate = getAnonymousId.invoke(uuidGenerate);
                }
                string = uuidGenerate.toString();
                setAnonymousId(string == null ? "" : string);
            }
            Unit unit = Unit.INSTANCE;
        }
        return string == null ? "" : string;
    }

    private final void setAnonymousId(String str) {
        getPreferences().setValue("anonymousId", str);
    }

    private final String getDistinctId() {
        Object value = getPreferences().getValue("distinctId", getAnonymousIdInternal());
        String str = value instanceof String ? (String) value : null;
        return str == null ? "" : str;
    }

    private final void setDistinctId(String str) {
        getPreferences().setValue("distinctId", str);
    }

    private final boolean isIdentified() {
        boolean zBooleanValue;
        synchronized (this.identifiedLock) {
            if (!this.isIdentifiedLoaded) {
                Object value$default = PostHogPreferences.DefaultImpls.getValue$default(getPreferences(), "isIdentified", null, 2, null);
                Boolean bool = value$default instanceof Boolean ? (Boolean) value$default : null;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = !Intrinsics.areEqual(getDistinctId(), getAnonymousIdInternal());
                }
                setIdentified(zBooleanValue);
                this.isIdentifiedLoaded = true;
            }
            Unit unit = Unit.INSTANCE;
        }
        return this.isIdentified;
    }

    private final void setIdentified(boolean z) {
        synchronized (this.identifiedLock) {
            this.isIdentified = z;
            getPreferences().setValue("isIdentified", Boolean.valueOf(z));
            Unit unit = Unit.INSTANCE;
        }
    }

    static /* synthetic */ Map buildProperties$default(PostHog postHog, String str, Map map, Map map2, Map map3, Map map4, boolean z, boolean z2, int i, Object obj) {
        if ((i & 32) != 0) {
            z = true;
        }
        if ((i & 64) != 0) {
            z2 = true;
        }
        return postHog.buildProperties(str, map, map2, map3, map4, z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Map<String, Object> buildProperties(String distinctId, Map<String, ? extends Object> properties, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce, Map<String, String> groups, boolean appendSharedProps, boolean appendGroups) {
        String str;
        PostHogContext context;
        Map<? extends String, ? extends Object> sdkInfo;
        Object objMergeGroups;
        PostHogRemoteConfig remoteConfig;
        Map featureFlags$default;
        PostHogContext context2;
        Map<? extends String, ? extends Object> dynamicContext;
        PostHogContext context3;
        Map<? extends String, ? extends Object> staticContext;
        Map<String, Object> linkedHashMap = new LinkedHashMap<>();
        if (appendSharedProps) {
            Map<String, Object> all = getPreferences().getAll();
            if (!all.isEmpty()) {
                linkedHashMap.putAll(all);
            }
            PostHogConfig postHogConfig = this.config;
            if (postHogConfig != null && (context3 = postHogConfig.getContext()) != null && (staticContext = context3.getStaticContext()) != null) {
                linkedHashMap.putAll(staticContext);
            }
            PostHogConfig postHogConfig2 = this.config;
            if (postHogConfig2 != null && (context2 = postHogConfig2.getContext()) != null && (dynamicContext = context2.getDynamicContext()) != null) {
                linkedHashMap.putAll(dynamicContext);
            }
            PostHogConfig postHogConfig3 = this.config;
            if (postHogConfig3 != null && postHogConfig3.getSendFeatureFlagEvent() && (remoteConfig = getRemoteConfig()) != null && (featureFlags$default = PostHogFeatureFlagsInterface.DefaultImpls.getFeatureFlags$default(remoteConfig, null, null, null, null, 15, null)) != null && !featureFlags$default.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : featureFlags$default.entrySet()) {
                    linkedHashMap.put("$feature/" + ((String) entry.getKey()), entry.getValue());
                    Object value = entry.getValue();
                    Boolean bool = value instanceof Boolean ? (Boolean) value : null;
                    if (bool != null ? bool.booleanValue() : true) {
                        arrayList.add(entry.getKey());
                    }
                }
                linkedHashMap.put("$active_feature_flags", arrayList);
            }
            if (userProperties != null) {
                linkedHashMap.put("$set", userProperties);
            }
            if (userPropertiesSetOnce != null) {
                linkedHashMap.put("$set_once", userPropertiesSetOnce);
            }
            if (appendGroups && (objMergeGroups = mergeGroups(groups)) != null) {
                linkedHashMap.put("$groups", objMergeGroups);
            }
            linkedHashMap.put("$is_identified", Boolean.valueOf(isIdentified()));
            linkedHashMap.put("$process_person_profile", Boolean.valueOf(hasPersonProcessing()));
            stampCachedScreenName(linkedHashMap);
        }
        PostHogConfig postHogConfig4 = this.config;
        if (postHogConfig4 != null && (context = postHogConfig4.getContext()) != null && (sdkInfo = context.getSdkInfo()) != null) {
            linkedHashMap.putAll(sdkInfo);
        }
        boolean zIsSessionReplayActive = isSessionReplayActive();
        Object obj = properties != null ? properties.get("$session_id") : null;
        Object string = obj instanceof String ? (String) obj : null;
        if (string != null) {
            if (StringsKt.isBlank((CharSequence) string)) {
                string = null;
            }
            if (string == null) {
            }
        } else {
            UUID activeSessionId = PostHogSessionManager.INSTANCE.getActiveSessionId();
            string = activeSessionId != null ? activeSessionId.toString() : null;
        }
        if (string != null) {
            linkedHashMap.put("$session_id", string);
            if (!appendSharedProps && zIsSessionReplayActive) {
                linkedHashMap.put("$window_id", string);
            }
        }
        if (properties != null) {
            linkedHashMap.putAll(properties);
        }
        Object obj2 = linkedHashMap.get("distinct_id");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (appendSharedProps || !zIsSessionReplayActive || ((str = str2) != null && !StringsKt.isBlank(str))) {
            return linkedHashMap;
        }
        linkedHashMap.put("distinct_id", distinctId);
        return linkedHashMap;
    }

    private final void stampCachedScreenName(Map<String, Object> props) {
        String str = this.lastScreenName;
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        props.put("$screen_name", str);
    }

    @Override // com.posthog.PostHogInterface
    public void capture(String event, String distinctId, Map<String, ? extends Object> properties, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce, Map<String, String> groups, Date timestamp) {
        com.posthog.internal.PostHogLogger logger;
        com.posthog.internal.PostHogLogger logger2;
        com.posthog.internal.PostHogLogger logger3;
        com.posthog.internal.PostHogLogger logger4;
        com.posthog.internal.PostHogLogger logger5;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            if (isEnabled()) {
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig != null && postHogConfig.getOptOut()) {
                    PostHogConfig postHogConfig2 = this.config;
                    if (postHogConfig2 == null || (logger5 = postHogConfig2.getLogger()) == null) {
                        return;
                    }
                    logger5.log("PostHog is in OptOut state.");
                    return;
                }
                if (distinctId == null) {
                    distinctId = getDistinctId();
                }
                String str = distinctId;
                if ((userProperties != null && !userProperties.isEmpty()) || ((userPropertiesSetOnce != null && !userPropertiesSetOnce.isEmpty()) || (groups != null && !groups.isEmpty()))) {
                    requirePersonProcessing("capture", true);
                }
                setPersonPropertiesForFlagsIfNeeded(userProperties, userPropertiesSetOnce);
                if (StringsKt.isBlank(str)) {
                    PostHogConfig postHogConfig3 = this.config;
                    if (postHogConfig3 == null || (logger4 = postHogConfig3.getLogger()) == null) {
                        return;
                    }
                    logger4.log("capture call not allowed, distinctId is invalid: " + str + '.');
                    return;
                }
                boolean zAreEqual = Intrinsics.areEqual(event, PostHogEventName.SNAPSHOT.getEvent());
                boolean zAreEqual2 = Intrinsics.areEqual(event, PostHogEventName.GROUP_IDENTIFY.getEvent());
                PostHogExceptionStepsBuffer postHogExceptionStepsBuffer = this.exceptionStepsBuffer;
                if (Intrinsics.areEqual(event, PostHogEventName.EXCEPTION.getEvent()) && postHogExceptionStepsBuffer != null) {
                    if (properties == null || (properties = MapsKt.toMutableMap(properties)) == null) {
                        properties = new LinkedHashMap();
                    }
                    postHogExceptionStepsBuffer.attachTo(properties);
                }
                Map<String, ? extends Object> mapBuildProperties = buildProperties(str, properties, userProperties, userPropertiesSetOnce, groups, !zAreEqual, !zAreEqual2);
                PostHogEvent postHogEventBuildEvent = buildEvent(event, str, mapBuildProperties, timestamp);
                if (postHogEventBuildEvent == null) {
                    String str2 = "PostHog event " + event + " was dropped";
                    if (PostHogEventName.INSTANCE.isUnsafeEditable(event)) {
                        str2 = str2 + ". This can cause unexpected behavior.";
                    }
                    PostHogConfig postHogConfig4 = this.config;
                    if (postHogConfig4 == null || (logger3 = postHogConfig4.getLogger()) == null) {
                        return;
                    }
                    logger3.log(str2);
                    return;
                }
                boolean zAreEqual3 = Intrinsics.areEqual(postHogEventBuildEvent.getEvent(), PostHogEventName.SNAPSHOT.getEvent());
                if (zAreEqual3) {
                    Map<String, Object> properties2 = postHogEventBuildEvent.getProperties();
                    if ((properties2 != null ? properties2.get("$session_id") : null) == null) {
                        PostHogConfig postHogConfig5 = this.config;
                        if (postHogConfig5 == null || (logger2 = postHogConfig5.getLogger()) == null) {
                            return;
                        }
                        logger2.log(postHogEventBuildEvent.getEvent() + " event dropped, because the $session_id property is missing");
                        return;
                    }
                }
                if (zAreEqual3) {
                    PostHogQueueInterface<PostHogEvent> postHogQueueInterface = this.replayQueue;
                    if (postHogQueueInterface != null) {
                        postHogQueueInterface.add(postHogEventBuildEvent);
                        return;
                    }
                    return;
                }
                String event2 = postHogEventBuildEvent.getEvent();
                Map<String, Object> properties3 = postHogEventBuildEvent.getProperties();
                if (properties3 == null) {
                    properties3 = MapsKt.emptyMap();
                }
                super.captureStateless(event2, str, properties3, userProperties, userPropertiesSetOnce, groups, timestamp);
                PostHogSurveysHandler postHogSurveysHandler = this.surveysHandler;
                if (postHogSurveysHandler != null) {
                    postHogSurveysHandler.onEvent(event, mapBuildProperties);
                }
                PostHogSessionReplayHandler postHogSessionReplayHandler = this.sessionReplayHandler;
                if (postHogSessionReplayHandler != null) {
                    postHogSessionReplayHandler.onEvent(event, mapBuildProperties);
                }
            }
        } catch (Throwable th) {
            PostHogConfig postHogConfig6 = this.config;
            if (postHogConfig6 == null || (logger = postHogConfig6.getLogger()) == null) {
                return;
            }
            logger.log("Capture failed: " + th + '.');
        }
    }

    @Override // com.posthog.PostHogInterface
    public void captureException(Throwable throwable, Map<String, ? extends Object> properties) {
        com.posthog.internal.PostHogLogger logger;
        List<String> listEmptyList;
        PostHogErrorTrackingConfig errorTrackingConfig;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (isEnabled()) {
            try {
                ThrowableCoercer throwableCoercer = getThrowableCoercer();
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig == null || (errorTrackingConfig = postHogConfig.getErrorTrackingConfig()) == null || (listEmptyList = errorTrackingConfig.getInAppIncludes()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                PostHogConfig postHogConfig2 = this.config;
                Map<String, Object> mapFromThrowableToPostHogProperties = throwableCoercer.fromThrowableToPostHogProperties(throwable, listEmptyList, postHogConfig2 != null ? postHogConfig2.getReleaseIdentifier() : null);
                if (properties != null) {
                    mapFromThrowableToPostHogProperties.putAll(properties);
                }
                PostHogInterface.DefaultImpls.capture$default(this, PostHogEventName.EXCEPTION.getEvent(), null, mapFromThrowableToPostHogProperties, null, null, null, null, 122, null);
            } catch (Throwable th) {
                PostHogConfig postHogConfig3 = this.config;
                if (postHogConfig3 == null || (logger = postHogConfig3.getLogger()) == null) {
                    return;
                }
                logger.log("captureException has thrown an exception: " + th + '.');
            }
        }
    }

    @Override // com.posthog.PostHogInterface
    public void addExceptionStep(String message, Map<String, ? extends Object> properties) {
        PostHogExceptionStepsBuffer postHogExceptionStepsBuffer;
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            if (isEnabled()) {
                PostHogConfig postHogConfig = this.config;
                if ((postHogConfig == null || !postHogConfig.getOptOut()) && (postHogExceptionStepsBuffer = this.exceptionStepsBuffer) != null) {
                    postHogExceptionStepsBuffer.add(message, new Date(), properties);
                }
            }
        } catch (Throwable th) {
            safeLog("addExceptionStep has thrown an exception: " + th + '.');
        }
    }

    @Override // com.posthog.PostHogInterface
    public void captureLog(String message, PostHogLogSeverity severity, Map<String, ? extends Object> attributes, String traceId, String spanId, Integer traceFlags) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(severity, "severity");
        captureLogInternal(message, severity, attributes, traceId, spanId, traceFlags);
    }

    private final void captureLogInternal(String message, PostHogLogSeverity severity, Map<String, ? extends Object> attributes, String traceId, String spanId, Integer traceFlags) {
        PostHogConfig postHogConfig;
        List<String> listEmptyList;
        Map<String, Object> mapEmptyMap;
        PostHogQueueInterface<PostHogLogRecord> postHogQueueInterface;
        try {
            if (isEnabled() && (postHogConfig = this.config) != null && !postHogConfig.getOptOut() && !StringsKt.isBlank(message)) {
                PostHogRemoteConfig remoteConfig = getRemoteConfig();
                if (remoteConfig == null || (listEmptyList = remoteConfig.getActiveFeatureFlagKeys()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List<String> list = listEmptyList;
                if (attributes == null || (mapEmptyMap = deepCopyAttributes(attributes)) == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                Map<String, Object> map = mapEmptyMap;
                String distinctId = getDistinctId();
                String str = !StringsKt.isBlank(distinctId) ? distinctId : null;
                UUID activeSessionId = PostHogSessionManager.INSTANCE.getActiveSessionId();
                PostHogLogRecord postHogLogRecordRunBeforeSend$posthog = postHogConfig.getLogs().runBeforeSend$posthog(new PostHogLogRecord(message, severity, map, traceId, spanId, traceFlags, str, activeSessionId != null ? activeSessionId.toString() : null, this.lastScreenName, list, PostHogSessionManager.INSTANCE.isAppInBackgroundSnapshot$posthog() ? AppStateModule.APP_STATE_BACKGROUND : "foreground", PostHogLogRecord.INSTANCE.nanosNow$posthog(postHogConfig.getDateProvider()), null, 4096, null), new Function1() { // from class: com.posthog.PostHog$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PostHog.captureLogInternal$lambda$33(this.f$0, (Throwable) obj);
                    }
                });
                if (postHogLogRecordRunBeforeSend$posthog == null || !acquireLogsRateCap(postHogConfig) || (postHogQueueInterface = this.logsQueue) == null) {
                    return;
                }
                postHogQueueInterface.add(postHogLogRecordRunBeforeSend$posthog);
            }
        } catch (Throwable th) {
            safeLog("captureLog failed: " + th.getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit captureLogInternal$lambda$33(PostHog postHog, Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        postHog.safeLog("Error in beforeSend function: " + e.getClass().getSimpleName());
        return Unit.INSTANCE;
    }

    private final Map<String, Object> deepCopyAttributes(Map<String, ? extends Object> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), deepCopyValue(entry.getValue()));
        }
        return linkedHashMap;
    }

    private final Object deepCopyValue(Object value) {
        if (value instanceof Map) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
            return deepCopyAttributes((Map) value);
        }
        if (!(value instanceof List)) {
            if (!(value instanceof Set)) {
                if (!(value instanceof Object[])) {
                    return value;
                }
                Object[] objArr = (Object[]) value;
                ArrayList arrayList = new ArrayList(objArr.length);
                int length = objArr.length;
                for (int i = 0; i < length; i++) {
                    Object obj = objArr[i];
                    arrayList.add(obj != null ? deepCopyValue(obj) : null);
                }
                return arrayList.toArray(new Object[0]);
            }
            Iterable iterable = (Iterable) value;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                arrayList2.add(next != null ? deepCopyValue(next) : null);
            }
            return CollectionsKt.toSet(arrayList2);
        }
        Iterable iterable2 = (Iterable) value;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            arrayList3.add(next2 != null ? deepCopyValue(next2) : null);
        }
        return arrayList3;
    }

    private final void safeLog(String message) {
        com.posthog.internal.PostHogLogger logger;
        try {
            PostHogConfig postHogConfig = this.config;
            if (postHogConfig == null || (logger = postHogConfig.getLogger()) == null) {
                return;
            }
            logger.log(message);
        } catch (Throwable th) {
            try {
                th.printStackTrace();
            } catch (Throwable unused) {
            }
        }
    }

    private final boolean acquireLogsRateCap(PostHogConfig cfg) {
        synchronized (this.logsRateCapLock) {
            int rateCapMaxLogs = cfg.getLogs().getRateCapMaxLogs();
            int rateCapWindowSeconds = cfg.getLogs().getRateCapWindowSeconds();
            if (rateCapMaxLogs > 0 && rateCapWindowSeconds > 0) {
                long jCurrentTimeMillis = cfg.getDateProvider().currentTimeMillis();
                if (jCurrentTimeMillis - this.logsRateCapWindowStartMillis >= ((long) rateCapWindowSeconds) * 1000) {
                    this.logsRateCapWindowStartMillis = jCurrentTimeMillis;
                    this.logsRateCapWindowCount = 1;
                    return true;
                }
                int i = this.logsRateCapWindowCount;
                if (i >= rateCapMaxLogs) {
                    return false;
                }
                this.logsRateCapWindowCount = i + 1;
                return true;
            }
            return true;
        }
    }

    @Override // com.posthog.PostHogStateless, com.posthog.PostHogCoreInterface
    public void optIn() {
        if (isEnabled()) {
            synchronized (getOptOutLock()) {
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig != null) {
                    postHogConfig.setOptOut(false);
                }
                getPreferences().setValue("opt-out", false);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.posthog.PostHogStateless, com.posthog.PostHogCoreInterface
    public void optOut() {
        if (isEnabled()) {
            synchronized (getOptOutLock()) {
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig != null) {
                    postHogConfig.setOptOut(true);
                }
                getPreferences().setValue("opt-out", true);
                PostHogExceptionStepsBuffer postHogExceptionStepsBuffer = this.exceptionStepsBuffer;
                if (postHogExceptionStepsBuffer != null) {
                    postHogExceptionStepsBuffer.clear();
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    @Override // com.posthog.PostHogStateless, com.posthog.PostHogCoreInterface
    public boolean isOptOut() {
        PostHogConfig postHogConfig;
        if (isEnabled() && (postHogConfig = this.config) != null) {
            return postHogConfig.getOptOut();
        }
        return true;
    }

    @Override // com.posthog.PostHogInterface
    public void screen(String screenTitle, Map<String, ? extends Object> properties) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        if (isEnabled()) {
            String string = StringsKt.trim((CharSequence) screenTitle).toString();
            if (string.length() == 0) {
                return;
            }
            this.lastScreenName = string;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("$screen_name", string);
            if (properties != null) {
                linkedHashMap.putAll(properties);
            }
            PostHogInterface.DefaultImpls.capture$default(this, PostHogEventName.SCREEN.getEvent(), null, linkedHashMap, null, null, null, null, 122, null);
        }
    }

    @Override // com.posthog.PostHogInterface
    public void alias(String alias) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        if (isEnabled() && requirePersonProcessing$default(this, "alias", false, 2, null)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("alias", alias);
            PostHogInterface.DefaultImpls.capture$default(this, PostHogEventName.CREATE_ALIAS.getEvent(), null, linkedHashMap, null, null, null, null, 122, null);
        }
    }

    @Override // com.posthog.PostHogInterface
    public void captureFeatureView(String flag, String flagVariant) {
        String str;
        Object obj;
        Intrinsics.checkNotNullParameter(flag, "flag");
        if (isEnabled()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("feature_flag", flag);
            if (flagVariant == null) {
                str = flag;
                Object featureFlag$default = PostHogInterface.DefaultImpls.getFeatureFlag$default(this, str, null, false, 2, null);
                obj = featureFlag$default;
                if (featureFlag$default == null) {
                    obj = true;
                }
            } else {
                str = flag;
                obj = flagVariant;
            }
            if (obj instanceof String) {
                linkedHashMap.put("feature_flag_variant", obj);
            }
            PostHogInterface.DefaultImpls.capture$default(this, PostHogEventName.FEATURE_VIEW.getEvent(), null, linkedHashMap, MapsKt.mapOf(TuplesKt.to("$feature_view/" + str, obj)), null, null, null, 114, null);
        }
    }

    @Override // com.posthog.PostHogInterface
    public void captureFeatureInteraction(String flag, String flagVariant) {
        String str;
        Object obj;
        Intrinsics.checkNotNullParameter(flag, "flag");
        if (isEnabled()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("feature_flag", flag);
            if (flagVariant == null) {
                str = flag;
                Object featureFlag$default = PostHogInterface.DefaultImpls.getFeatureFlag$default(this, str, null, false, 2, null);
                obj = featureFlag$default;
                if (featureFlag$default == null) {
                    obj = true;
                }
            } else {
                str = flag;
                obj = flagVariant;
            }
            if (obj instanceof String) {
                linkedHashMap.put("feature_flag_variant", obj);
            }
            PostHogInterface.DefaultImpls.capture$default(this, PostHogEventName.FEATURE_INTERACTION.getEvent(), null, linkedHashMap, MapsKt.mapOf(TuplesKt.to("$feature_interaction/" + str, obj)), null, null, null, 114, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> getDefaultPersonProperties() {
        PostHogContext context;
        Map<String, Object> mapPersonPropertiesContext;
        if (!isEnabled()) {
            return MapsKt.emptyMap();
        }
        PostHogConfig postHogConfig = this.config;
        if (postHogConfig == null || !postHogConfig.getSetDefaultPersonProperties()) {
            return MapsKt.emptyMap();
        }
        PostHogConfig postHogConfig2 = this.config;
        return (postHogConfig2 == null || (context = postHogConfig2.getContext()) == null || (mapPersonPropertiesContext = PostHogContextKt.personPropertiesContext(context)) == null) ? MapsKt.emptyMap() : mapPersonPropertiesContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void setPersonPropertiesForFlagsIfNeeded$default(PostHog postHog, Map map, Map map2, int i, Object obj) {
        if ((i & 2) != 0) {
            map2 = null;
        }
        postHog.setPersonPropertiesForFlagsIfNeeded(map, map2);
    }

    private final void setPersonPropertiesForFlagsIfNeeded(Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce) {
        if ((userProperties == null || userProperties.isEmpty()) && (userPropertiesSetOnce == null || userPropertiesSetOnce.isEmpty())) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (userPropertiesSetOnce != null) {
            linkedHashMap.putAll(userPropertiesSetOnce);
        }
        if (userProperties != null) {
            linkedHashMap.putAll(userProperties);
        }
        PostHogRemoteConfig remoteConfig = getRemoteConfig();
        if (remoteConfig != null) {
            remoteConfig.setPersonPropertiesForFlags(linkedHashMap);
        }
    }

    private final void setGroupPropertiesForFlagsIfNeeded(String type, Map<String, ? extends Object> groupProperties) {
        PostHogRemoteConfig remoteConfig;
        if (groupProperties == null || groupProperties.isEmpty() || (remoteConfig = getRemoteConfig()) == null) {
            return;
        }
        remoteConfig.setGroupPropertiesForFlags(type, groupProperties);
    }

    @Override // com.posthog.PostHogStateless, com.posthog.PostHogCoreInterface
    public void identify(String distinctId, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce) {
        com.posthog.internal.PostHogLogger logger;
        com.posthog.internal.PostHogLogger logger2;
        com.posthog.internal.PostHogLogger logger3;
        com.posthog.internal.PostHogLogger logger4;
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        if (isEnabled()) {
            if (requirePersonProcessing$default(this, "identify", false, 2, null)) {
                if (StringsKt.isBlank(distinctId)) {
                    PostHogConfig postHogConfig = this.config;
                    if (postHogConfig == null || (logger4 = postHogConfig.getLogger()) == null) {
                        return;
                    }
                    logger4.log("identify call not allowed, distinctId is invalid: " + distinctId + '.');
                    return;
                }
                String distinctId2 = getDistinctId();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                PostHogConfig postHogConfig2 = this.config;
                if (postHogConfig2 == null || !postHogConfig2.getReuseAnonymousId()) {
                    String anonymousIdInternal = getAnonymousIdInternal();
                    if (!StringsKt.isBlank(anonymousIdInternal)) {
                        linkedHashMap.put("$anon_distinct_id", anonymousIdInternal);
                    } else {
                        PostHogConfig postHogConfig3 = this.config;
                        if (postHogConfig3 != null && (logger = postHogConfig3.getLogger()) != null) {
                            logger.log("identify called with invalid anonymousId: " + anonymousIdInternal + '.');
                        }
                    }
                }
                boolean zAreEqual = Intrinsics.areEqual(distinctId2, distinctId);
                if (!zAreEqual && !isIdentified()) {
                    synchronized (this.identifiedLock) {
                        setIdentified(true);
                        Unit unit = Unit.INSTANCE;
                    }
                    PostHogInterface.DefaultImpls.capture$default(this, PostHogEventName.IDENTIFY.getEvent(), distinctId, linkedHashMap, userProperties, userPropertiesSetOnce, null, null, 96, null);
                    PostHogConfig postHogConfig4 = this.config;
                    if (postHogConfig4 == null || !postHogConfig4.getReuseAnonymousId()) {
                        if (!StringsKt.isBlank(distinctId2)) {
                            setAnonymousId(distinctId2);
                        } else {
                            PostHogConfig postHogConfig5 = this.config;
                            if (postHogConfig5 != null && (logger3 = postHogConfig5.getLogger()) != null) {
                                logger3.log("identify called with invalid former distinctId: " + distinctId2 + '.');
                            }
                        }
                    }
                    setDistinctId(distinctId);
                    setPersonPropertiesForFlagsIfNeeded(userProperties, userPropertiesSetOnce);
                    if (this.reloadFeatureFlags) {
                        PostHogConfig postHogConfig6 = this.config;
                        reloadFeatureFlags(postHogConfig6 != null ? postHogConfig6.getOnFeatureFlags() : null);
                        return;
                    }
                    return;
                }
                if (zAreEqual && ((userProperties != null && (!userProperties.isEmpty())) || (userPropertiesSetOnce != null && (!userPropertiesSetOnce.isEmpty())))) {
                    if (shouldCapturePersonPropertiesEvent(distinctId, userProperties, userPropertiesSetOnce, "A duplicate identify call was made with the same properties. The $set event has been ignored.")) {
                        PostHogInterface.DefaultImpls.capture$default(this, PostHogEventName.SET.getEvent(), distinctId, null, userProperties, userPropertiesSetOnce, null, null, 100, null);
                    }
                } else {
                    PostHogConfig postHogConfig7 = this.config;
                    if (postHogConfig7 == null || (logger2 = postHogConfig7.getLogger()) == null) {
                        return;
                    }
                    logger2.log("already identified with id: " + distinctId + '.');
                }
            }
        }
    }

    @Override // com.posthog.PostHogInterface
    public void setPersonProperties(Map<String, ? extends Object> userPropertiesToSet, Map<String, ? extends Object> userPropertiesToSetOnce) {
        if (isEnabled()) {
            if (((userPropertiesToSet == null || userPropertiesToSet.isEmpty()) && (userPropertiesToSetOnce == null || userPropertiesToSetOnce.isEmpty())) || !requirePersonProcessing$default(this, "setPersonProperties", false, 2, null)) {
                return;
            }
            String distinctId = getDistinctId();
            if (shouldCapturePersonPropertiesEvent(distinctId, userPropertiesToSet, userPropertiesToSetOnce, "A duplicate setPersonProperties call was made with the same properties. It has been ignored.")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (userPropertiesToSetOnce != null) {
                    linkedHashMap.putAll(userPropertiesToSetOnce);
                }
                if (userPropertiesToSet != null) {
                    linkedHashMap.putAll(userPropertiesToSet);
                }
                if (!linkedHashMap.isEmpty()) {
                    setPersonPropertiesForFlags(linkedHashMap, false);
                }
                PostHogInterface.DefaultImpls.capture$default(this, PostHogEventName.SET.getEvent(), distinctId, null, userPropertiesToSet, userPropertiesToSetOnce, null, null, 100, null);
            }
        }
    }

    private final String getPersonPropertiesHash(String distinctId, Map<String, ? extends Object> userPropertiesToSet, Map<String, ? extends Object> userPropertiesToSetOnce) {
        PostHogSerializer serializer;
        String strSerializeObject;
        SortedMap sortedMapSortedMapOf = MapsKt.sortedMapOf(TuplesKt.to("distinct_id", distinctId), TuplesKt.to("userPropertiesToSet", userPropertiesToSet != null ? PostHogUtilsKt.sortMapRecursively(userPropertiesToSet) : null), TuplesKt.to("userPropertiesToSetOnce", userPropertiesToSetOnce != null ? PostHogUtilsKt.sortMapRecursively(userPropertiesToSetOnce) : null));
        PostHogConfig postHogConfig = this.config;
        return (postHogConfig == null || (serializer = postHogConfig.getSerializer()) == null || (strSerializeObject = serializer.serializeObject(sortedMapSortedMapOf)) == null) ? sortedMapSortedMapOf.toString() : strSerializeObject;
    }

    private final boolean shouldCapturePersonPropertiesEvent(String distinctId, Map<String, ? extends Object> userPropertiesToSet, Map<String, ? extends Object> userPropertiesToSetOnce, String duplicateLogMessage) {
        com.posthog.internal.PostHogLogger logger;
        String personPropertiesHash = getPersonPropertiesHash(distinctId, userPropertiesToSet, userPropertiesToSetOnce);
        synchronized (this.cachedPersonPropertiesLock) {
            if (Intrinsics.areEqual(this.cachedPersonPropertiesHash, personPropertiesHash)) {
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig != null && (logger = postHogConfig.getLogger()) != null) {
                    logger.log(duplicateLogMessage);
                }
                return false;
            }
            this.cachedPersonPropertiesHash = personPropertiesHash;
            Unit unit = Unit.INSTANCE;
            return true;
        }
    }

    private final boolean hasPersonProcessing() {
        PostHogConfig postHogConfig = this.config;
        if ((postHogConfig != null ? postHogConfig.getPersonProfiles() : null) == PersonProfiles.NEVER) {
            return false;
        }
        PostHogConfig postHogConfig2 = this.config;
        return (postHogConfig2 != null ? postHogConfig2.getPersonProfiles() : null) != PersonProfiles.IDENTIFIED_ONLY || isIdentified() || isPersonProcessingEnabled();
    }

    static /* synthetic */ boolean requirePersonProcessing$default(PostHog postHog, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return postHog.requirePersonProcessing(str, z);
    }

    private final boolean requirePersonProcessing(String functionName, boolean ignoreMessage) {
        PostHogConfig postHogConfig;
        com.posthog.internal.PostHogLogger logger;
        PostHogConfig postHogConfig2 = this.config;
        if ((postHogConfig2 != null ? postHogConfig2.getPersonProfiles() : null) != PersonProfiles.NEVER) {
            setPersonProcessingEnabled(true);
            return true;
        }
        if (ignoreMessage || (postHogConfig = this.config) == null || (logger = postHogConfig.getLogger()) == null) {
            return false;
        }
        logger.log(functionName + " was called, but `personProfiles` is set to `never`. This call will be ignored.");
        return false;
    }

    private final boolean isPersonProcessingEnabled() {
        synchronized (this.personProcessingLock) {
            if (!this.isPersonProcessingLoaded) {
                Object value$default = PostHogPreferences.DefaultImpls.getValue$default(getPreferences(), "personProcessingEnabled", null, 2, null);
                Boolean bool = value$default instanceof Boolean ? (Boolean) value$default : null;
                setPersonProcessingEnabled(bool != null ? bool.booleanValue() : false);
                this.isPersonProcessingLoaded = true;
            }
            Unit unit = Unit.INSTANCE;
        }
        return this.isPersonProcessingEnabled;
    }

    private final void setPersonProcessingEnabled(boolean z) {
        synchronized (this.personProcessingLock) {
            if (this.isPersonProcessingEnabled != z) {
                this.isPersonProcessingEnabled = z;
                getPreferences().setValue("personProcessingEnabled", Boolean.valueOf(z));
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.posthog.PostHogInterface
    public void group(String type, String key, Map<String, ? extends Object> groupProperties) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(key, "key");
        if (isEnabled()) {
            boolean z = false;
            if (requirePersonProcessing$default(this, "group", false, 2, null)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("$group_type", type);
                linkedHashMap.put("$group_key", key);
                if (groupProperties != null) {
                    linkedHashMap.put("$group_set", groupProperties);
                }
                PostHogPreferences preferences = getPreferences();
                synchronized (this.groupsLock) {
                    Object value$default = PostHogPreferences.DefaultImpls.getValue$default(preferences, "groups", null, 2, null);
                    Map map = value$default instanceof Map ? (Map) value$default : null;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (map != null) {
                        z = !Intrinsics.areEqual(key, (String) map.get(type));
                        linkedHashMap2.putAll(map);
                    }
                    linkedHashMap2.put(type, key);
                    preferences.setValue("groups", linkedHashMap2);
                    Unit unit = Unit.INSTANCE;
                }
                super.groupStateless(getDistinctId(), type, key, groupProperties);
                setGroupPropertiesForFlagsIfNeeded(type, groupProperties);
                if (this.reloadFeatureFlags && z) {
                    PostHogConfig postHogConfig = this.config;
                    reloadFeatureFlags(postHogConfig != null ? postHogConfig.getOnFeatureFlags() : null);
                }
            }
        }
    }

    private final void notifyFeatureFlagsCallback(PostHogOnFeatureFlags onFeatureFlags) {
        com.posthog.internal.PostHogLogger logger;
        if (onFeatureFlags != null) {
            try {
                onFeatureFlags.loaded();
            } catch (Throwable th) {
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig == null || (logger = postHogConfig.getLogger()) == null) {
                    return;
                }
                logger.log("Executing the feature flags callback failed: " + th);
            }
        }
    }

    @Override // com.posthog.PostHogInterface
    public void reloadFeatureFlags(PostHogOnFeatureFlags onFeatureFlags) {
        if (!isEnabled()) {
            notifyFeatureFlagsCallback(onFeatureFlags);
        } else {
            loadFeatureFlagsRequest(this.internalOnFeatureFlagsLoaded, onFeatureFlags);
        }
    }

    static /* synthetic */ void loadFeatureFlagsRequest$default(PostHog postHog, PostHogOnFeatureFlags postHogOnFeatureFlags, PostHogOnFeatureFlags postHogOnFeatureFlags2, int i, Object obj) {
        if ((i & 2) != 0) {
            postHogOnFeatureFlags2 = null;
        }
        postHog.loadFeatureFlagsRequest(postHogOnFeatureFlags, postHogOnFeatureFlags2);
    }

    private final void loadFeatureFlagsRequest(PostHogOnFeatureFlags internalOnFeatureFlags, PostHogOnFeatureFlags onFeatureFlags) {
        com.posthog.internal.PostHogLogger logger;
        Object value$default = PostHogPreferences.DefaultImpls.getValue$default(getPreferences(), "groups", null, 2, null);
        Map<String, String> map = value$default instanceof Map ? (Map) value$default : null;
        String distinctId = getDistinctId();
        PostHogConfig postHogConfig = this.config;
        String anonymousIdInternal = (postHogConfig == null || !postHogConfig.getReuseAnonymousId()) ? getAnonymousIdInternal() : null;
        if (StringsKt.isBlank(distinctId)) {
            PostHogConfig postHogConfig2 = this.config;
            if (postHogConfig2 != null && (logger = postHogConfig2.getLogger()) != null) {
                logger.log("Feature flags not loaded, distinctId is invalid: " + distinctId);
            }
            notifyFeatureFlagsCallback(onFeatureFlags);
            return;
        }
        PostHogRemoteConfig remoteConfig = getRemoteConfig();
        if (remoteConfig != null) {
            remoteConfig.loadFeatureFlags(distinctId, anonymousIdInternal, map, internalOnFeatureFlags, onFeatureFlags);
        }
    }

    private final void loadRemoteConfigRequest(PostHogOnFeatureFlags internalOnFeatureFlags, PostHogOnFeatureFlags onFeatureFlags) {
        Object value$default = PostHogPreferences.DefaultImpls.getValue$default(getPreferences(), "groups", null, 2, null);
        Map<String, String> map = value$default instanceof Map ? (Map) value$default : null;
        String distinctId = getDistinctId();
        PostHogConfig postHogConfig = this.config;
        String anonymousIdInternal = (postHogConfig == null || !postHogConfig.getReuseAnonymousId()) ? getAnonymousIdInternal() : null;
        PostHogRemoteConfig remoteConfig = getRemoteConfig();
        if (remoteConfig != null) {
            remoteConfig.loadRemoteConfig(distinctId, anonymousIdInternal, map, internalOnFeatureFlags, onFeatureFlags);
        }
    }

    @Override // com.posthog.PostHogInterface
    public boolean isFeatureEnabled(String key, boolean defaultValue, Boolean sendFeatureFlagEvent) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object featureFlag = getFeatureFlag(key, Boolean.valueOf(defaultValue), sendFeatureFlagEvent);
        if (featureFlag instanceof Boolean) {
            return ((Boolean) featureFlag).booleanValue();
        }
        return (featureFlag instanceof String) && ((CharSequence) featureFlag).length() > 0;
    }

    static /* synthetic */ void sendFeatureFlagCalled$default(PostHog postHog, String str, Object obj, Boolean bool, int i, Object obj2) {
        if ((i & 4) != 0) {
            bool = null;
        }
        postHog.sendFeatureFlagCalled(str, obj, bool);
    }

    private final void sendFeatureFlagCalled(String key, Object value, Boolean sendFeatureFlagEvent) {
        boolean zBooleanValue;
        PostHogRemoteConfig remoteConfig;
        String description;
        Object obj = value;
        if (getRemoteConfig() == null) {
            return;
        }
        boolean z = false;
        if (sendFeatureFlagEvent != null) {
            zBooleanValue = sendFeatureFlagEvent.booleanValue();
        } else {
            PostHogConfig postHogConfig = this.config;
            Boolean boolValueOf = postHogConfig != null ? Boolean.valueOf(postHogConfig.getSendFeatureFlagEvent()) : null;
            zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : false;
        }
        if (zBooleanValue) {
            synchronized (this.featureFlagsCalledLock) {
                ArrayList arrayList = this.featureFlagsCalled.get(key);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                if (!arrayList.contains(obj)) {
                    arrayList.add(obj);
                    this.featureFlagsCalled.put(key, arrayList);
                    z = true;
                }
                Unit unit = Unit.INSTANCE;
            }
            if (!z || (remoteConfig = getRemoteConfig()) == null) {
                return;
            }
            FeatureFlag flagDetails = remoteConfig.getFlagDetails(key);
            PostHogRemoteConfig postHogRemoteConfig = remoteConfig;
            String requestId$default = PostHogFeatureFlagsInterface.DefaultImpls.getRequestId$default(postHogRemoteConfig, null, null, null, null, 15, null);
            Long evaluatedAt$default = PostHogFeatureFlagsInterface.DefaultImpls.getEvaluatedAt$default(postHogRemoteConfig, null, null, null, null, 15, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("$feature_flag", key);
            if (obj == null) {
                obj = "";
            }
            linkedHashMap.put("$feature_flag_response", obj);
            if (requestId$default != null) {
                linkedHashMap.put("$feature_flag_request_id", requestId$default);
            }
            if (evaluatedAt$default != null) {
                linkedHashMap.put("$feature_flag_evaluated_at", Long.valueOf(evaluatedAt$default.longValue()));
            }
            if (flagDetails != null) {
                linkedHashMap.put("$feature_flag_id", Integer.valueOf(flagDetails.getMetadata().getId()));
                linkedHashMap.put("$feature_flag_version", Integer.valueOf(flagDetails.getMetadata().getVersion()));
                EvaluationReason reason = flagDetails.getReason();
                if (reason == null || (description = reason.getDescription()) == null) {
                    description = "";
                }
                linkedHashMap.put("$feature_flag_reason", description);
            }
            PostHogInterface.DefaultImpls.capture$default(this, PostHogEventName.FEATURE_FLAG_CALLED.getEvent(), null, linkedHashMap, null, null, null, null, 122, null);
        }
    }

    @Override // com.posthog.PostHogInterface
    public Object getFeatureFlag(String key, Object defaultValue, Boolean sendFeatureFlagEvent) {
        String str;
        Object value;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!isEnabled()) {
            return defaultValue;
        }
        PostHogRemoteConfig remoteConfig = getRemoteConfig();
        if (remoteConfig != null) {
            str = key;
            FeatureFlagResult featureFlagResult$default = PostHogFeatureFlagsInterface.DefaultImpls.getFeatureFlagResult$default(remoteConfig, str, null, null, null, null, 30, null);
            if (featureFlagResult$default != null && (value = featureFlagResult$default.getValue()) != null) {
                defaultValue = value;
            }
        } else {
            str = key;
        }
        sendFeatureFlagCalled(str, defaultValue, sendFeatureFlagEvent);
        return defaultValue;
    }

    @Override // com.posthog.PostHogInterface
    public List<FeatureFlagResult> getAllFeatureFlags() {
        if (!isEnabled()) {
            return null;
        }
        PostHogRemoteConfig remoteConfig = getRemoteConfig();
        Map featureFlags$default = remoteConfig != null ? PostHogFeatureFlagsInterface.DefaultImpls.getFeatureFlags$default(remoteConfig, null, null, null, null, 15, null) : null;
        if (featureFlags$default == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : featureFlags$default.entrySet()) {
            PostHogRemoteConfig remoteConfig2 = getRemoteConfig();
            FeatureFlagResult featureFlagResult$default = remoteConfig2 != null ? PostHogFeatureFlagsInterface.DefaultImpls.getFeatureFlagResult$default(remoteConfig2, (String) entry.getKey(), null, null, null, null, 30, null) : null;
            if (featureFlagResult$default != null) {
                arrayList.add(featureFlagResult$default);
            }
        }
        return arrayList;
    }

    @Override // com.posthog.PostHogInterface
    @Deprecated(message = "Use getFeatureFlagResult() instead; note it sends the $feature_flag_called event by default.", replaceWith = @ReplaceWith(expression = "getFeatureFlagResult(key)?.payload", imports = {}))
    public Object getFeatureFlagPayload(String key, Object defaultValue) {
        FeatureFlagResult featureFlagResult;
        Object payload;
        Intrinsics.checkNotNullParameter(key, "key");
        return (!isEnabled() || (featureFlagResult = getFeatureFlagResult(key, false)) == null || (payload = featureFlagResult.getPayload()) == null) ? defaultValue : payload;
    }

    @Override // com.posthog.PostHogInterface
    public FeatureFlagResult getFeatureFlagResult(String key, Boolean sendFeatureFlagEvent) {
        String str;
        FeatureFlagResult featureFlagResult$default;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!isEnabled()) {
            return null;
        }
        PostHogRemoteConfig remoteConfig = getRemoteConfig();
        if (remoteConfig != null) {
            str = key;
            featureFlagResult$default = PostHogFeatureFlagsInterface.DefaultImpls.getFeatureFlagResult$default(remoteConfig, str, null, null, null, null, 30, null);
        } else {
            str = key;
            featureFlagResult$default = null;
        }
        sendFeatureFlagCalled(str, featureFlagResult$default != null ? featureFlagResult$default.getValue() : null, sendFeatureFlagEvent);
        return featureFlagResult$default;
    }

    @Override // com.posthog.PostHogStateless, com.posthog.PostHogCoreInterface
    public void flush() {
        if (isEnabled()) {
            super.flush();
            PostHogQueueInterface<PostHogEvent> postHogQueueInterface = this.replayQueue;
            if (postHogQueueInterface != null) {
                postHogQueueInterface.flush();
            }
            PostHogQueueInterface<PostHogLogRecord> postHogQueueInterface2 = this.logsQueue;
            if (postHogQueueInterface2 != null) {
                postHogQueueInterface2.flush();
            }
        }
    }

    @Override // com.posthog.PostHogInterface
    public void setPersonPropertiesForFlags(Map<String, ? extends Object> userProperties, boolean reloadFeatureFlags) {
        Intrinsics.checkNotNullParameter(userProperties, "userProperties");
        if (isEnabled() && !userProperties.isEmpty()) {
            PostHogRemoteConfig remoteConfig = getRemoteConfig();
            if (remoteConfig != null) {
                remoteConfig.setPersonPropertiesForFlags(userProperties);
            }
            if (reloadFeatureFlags && this.reloadFeatureFlags) {
                PostHogInterface.DefaultImpls.reloadFeatureFlags$default(this, null, 1, null);
            }
        }
    }

    @Override // com.posthog.PostHogInterface
    public void resetPersonPropertiesForFlags(boolean reloadFeatureFlags) {
        if (isEnabled()) {
            PostHogRemoteConfig remoteConfig = getRemoteConfig();
            if (remoteConfig != null) {
                remoteConfig.resetPersonPropertiesForFlags();
            }
            if (reloadFeatureFlags && this.reloadFeatureFlags) {
                PostHogInterface.DefaultImpls.reloadFeatureFlags$default(this, null, 1, null);
            }
        }
    }

    @Override // com.posthog.PostHogInterface
    public void setGroupPropertiesForFlags(String type, Map<String, ? extends Object> groupProperties, boolean reloadFeatureFlags) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(groupProperties, "groupProperties");
        if (isEnabled() && !groupProperties.isEmpty()) {
            PostHogRemoteConfig remoteConfig = getRemoteConfig();
            if (remoteConfig != null) {
                remoteConfig.setGroupPropertiesForFlags(type, groupProperties);
            }
            if (reloadFeatureFlags && this.reloadFeatureFlags) {
                PostHogInterface.DefaultImpls.reloadFeatureFlags$default(this, null, 1, null);
            }
        }
    }

    @Override // com.posthog.PostHogInterface
    public void resetGroupPropertiesForFlags(String type, boolean reloadFeatureFlags) {
        if (isEnabled()) {
            PostHogRemoteConfig remoteConfig = getRemoteConfig();
            if (remoteConfig != null) {
                remoteConfig.resetGroupPropertiesForFlags(type);
            }
            if (reloadFeatureFlags && this.reloadFeatureFlags) {
                PostHogInterface.DefaultImpls.reloadFeatureFlags$default(this, null, 1, null);
            }
        }
    }

    @Override // com.posthog.PostHogInterface
    public void reset() {
        if (isEnabled()) {
            List listMutableListOf = CollectionsKt.mutableListOf("version", "build", "deviceId", "sessionReplay", "errorTracking", "capturePerformance", "surveys");
            PostHogConfig postHogConfig = this.config;
            if (postHogConfig != null && postHogConfig.getReuseAnonymousId()) {
                listMutableListOf.add("anonymousId");
            }
            getPreferences().clear(CollectionsKt.toList(listMutableListOf));
            PostHogRemoteConfig remoteConfig = getRemoteConfig();
            if (remoteConfig != null) {
                remoteConfig.clear();
            }
            this.featureFlagsCalled.clear();
            this.lastScreenName = null;
            synchronized (this.cachedPersonPropertiesLock) {
                this.cachedPersonPropertiesHash = null;
                Unit unit = Unit.INSTANCE;
            }
            synchronized (this.identifiedLock) {
                this.isIdentifiedLoaded = false;
                Unit unit2 = Unit.INSTANCE;
            }
            synchronized (this.personProcessingLock) {
                this.isPersonProcessingLoaded = false;
                Unit unit3 = Unit.INSTANCE;
            }
            endSession();
            startSession();
            if (this.reloadFeatureFlags) {
                PostHogConfig postHogConfig2 = this.config;
                reloadFeatureFlags(postHogConfig2 != null ? postHogConfig2.getOnFeatureFlags() : null);
            }
        }
    }

    @Override // com.posthog.PostHogInterface
    public void register(String key, Object value) {
        com.posthog.internal.PostHogLogger logger;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (isEnabled()) {
            if (PostHogPreferences.INSTANCE.getALL_INTERNAL_KEYS().contains(key)) {
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig == null || (logger = postHogConfig.getLogger()) == null) {
                    return;
                }
                logger.log("Key: " + key + " is reserved for internal use.");
                return;
            }
            getPreferences().setValue(key, value);
        }
    }

    @Override // com.posthog.PostHogInterface
    public void unregister(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (isEnabled()) {
            getPreferences().remove(key);
        }
    }

    @Override // com.posthog.PostHogInterface
    public String distinctId() {
        if (!isEnabled()) {
            return "";
        }
        return getDistinctId();
    }

    @Override // com.posthog.PostHogInterface
    public String getAnonymousId() {
        if (!isEnabled()) {
            return "";
        }
        return getAnonymousIdInternal();
    }

    @Override // com.posthog.PostHogInterface
    public String getDeviceId() {
        if (!isEnabled()) {
            return "";
        }
        synchronized (this.deviceIdLock) {
            Object value$default = PostHogPreferences.DefaultImpls.getValue$default(getPreferences(), "deviceId", null, 2, null);
            String str = value$default instanceof String ? (String) value$default : null;
            String str2 = str;
            if (str2 != null && !StringsKt.isBlank(str2)) {
                return str;
            }
            String anonymousIdInternal = getAnonymousIdInternal();
            if (!StringsKt.isBlank(anonymousIdInternal)) {
                getPreferences().setValue("deviceId", anonymousIdInternal);
                return anonymousIdInternal;
            }
            return "";
        }
    }

    @Override // com.posthog.PostHogInterface
    public void startSession() {
        if (isEnabled()) {
            PostHogSessionManager.INSTANCE.startSession();
        }
    }

    @Override // com.posthog.PostHogInterface
    public void endSession() {
        if (isEnabled()) {
            PostHogSessionManager.INSTANCE.endSession();
        }
    }

    @Override // com.posthog.PostHogInterface
    public boolean isSessionActive() {
        if (isEnabled()) {
            return PostHogSessionManager.INSTANCE.isSessionActive();
        }
        return false;
    }

    @Override // com.posthog.PostHogStateless, com.posthog.PostHogInterface
    public <T extends PostHogConfig> T getConfig() {
        T t = (T) this.config;
        if (t instanceof PostHogConfig) {
            return t;
        }
        return null;
    }

    private final boolean isSessionReplayConfigEnabled() {
        PostHogConfig postHogConfig = this.config;
        return postHogConfig != null && postHogConfig.getSessionReplay();
    }

    private final boolean isSessionReplayFlagEnabled() {
        PostHogRemoteConfig remoteConfig = getRemoteConfig();
        return remoteConfig != null && remoteConfig.getSessionReplayFlagActive();
    }

    @Override // com.posthog.PostHogInterface
    public boolean isSessionReplayActive() {
        PostHogSessionReplayHandler postHogSessionReplayHandler;
        return isEnabled() && (postHogSessionReplayHandler = this.sessionReplayHandler) != null && postHogSessionReplayHandler.isActive() && isSessionActive();
    }

    private final boolean shouldRecordSession() {
        UUID activeSessionId = PostHogSessionManager.INSTANCE.getActiveSessionId();
        String string = activeSessionId != null ? activeSessionId.toString() : null;
        if (string == null) {
            return false;
        }
        PostHogRemoteConfig remoteConfig = getRemoteConfig();
        if (remoteConfig != null) {
            return remoteConfig.makeSamplingDecision(string);
        }
        return true;
    }

    @Override // com.posthog.PostHogInterface
    public void startSessionReplay(boolean resumeCurrent) {
        com.posthog.internal.PostHogLogger logger;
        com.posthog.internal.PostHogLogger logger2;
        if (isEnabled()) {
            if (!isSessionReplayFlagEnabled()) {
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig == null || (logger2 = postHogConfig.getLogger()) == null) {
                    return;
                }
                logger2.log("Could not start recording. Session replay is disabled, or remote config and feature flags are still being executed.");
                return;
            }
            PostHogSessionReplayHandler postHogSessionReplayHandler = this.sessionReplayHandler;
            if (postHogSessionReplayHandler != null) {
                if (postHogSessionReplayHandler.isActive()) {
                    return;
                }
                if (resumeCurrent) {
                    if (shouldRecordSession()) {
                        postHogSessionReplayHandler.start(true);
                        return;
                    }
                    return;
                } else {
                    endSession();
                    startSession();
                    if (shouldRecordSession()) {
                        postHogSessionReplayHandler.start(false);
                        return;
                    }
                    return;
                }
            }
            PostHogConfig postHogConfig2 = this.config;
            if (postHogConfig2 == null || (logger = postHogConfig2.getLogger()) == null) {
                return;
            }
            logger.log("Could not start recording. Session replay isn't installed.");
        }
    }

    @Override // com.posthog.PostHogInterface
    public void stopSessionReplay() {
        com.posthog.internal.PostHogLogger logger;
        if (isEnabled()) {
            PostHogSessionReplayHandler postHogSessionReplayHandler = this.sessionReplayHandler;
            if (postHogSessionReplayHandler != null) {
                if (postHogSessionReplayHandler.isActive()) {
                    postHogSessionReplayHandler.stop();
                }
            } else {
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig == null || (logger = postHogConfig.getLogger()) == null) {
                    return;
                }
                logger.log("Session replay isn't installed.");
            }
        }
    }

    @Override // com.posthog.PostHogInterface
    public UUID getSessionId() {
        if (isEnabled()) {
            return PostHogSessionManager.INSTANCE.getActiveSessionId();
        }
        return null;
    }

    /* JADX INFO: compiled from: PostHog.kt */
    @Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0001H\u0007J\b\u0010\u001c\u001a\u00020\u000eH\u0007J\u001d\u0010\u001d\u001a\u00020\u0001\"\b\b\u0000\u0010\u001e*\u00020\u001f2\u0006\u0010 \u001a\u0002H\u001e¢\u0006\u0002\u0010!JS\u0010\"\u001a\u00020\u0001\"\b\b\u0000\u0010\u001e*\u00020\u001f2\u0006\u0010 \u001a\u0002H\u001e2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020$H\u0001¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u000e\"\b\b\u0000\u0010\u001e*\u00020\u001f2\u0006\u0010 \u001a\u0002H\u001eH\u0016¢\u0006\u0002\u0010.J\b\u0010/\u001a\u00020\u000eH\u0016J|\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u00010\b2\u0014\u00103\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00132\b\u00107\u001a\u0004\u0018\u000108H\u0016J&\u00109\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020;2\u0014\u00103\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0016J&\u0010<\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0014\u00103\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0016J<\u0010=\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\b2\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0016J\u0012\u0010(\u001a\u00020\u000e2\b\u0010>\u001a\u0004\u0018\u00010?H\u0016J'\u0010@\u001a\u00020)2\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020)2\b\u0010C\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0002\u0010DJ+\u0010E\u001a\u0004\u0018\u00010\u00142\u0006\u0010A\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u00010\u00142\b\u0010C\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0002\u0010FJ\u0010\u0010G\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010HH\u0016J\u001c\u0010J\u001a\u0004\u0018\u00010\u00142\u0006\u0010A\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u00010\u0014H\u0017J!\u0010K\u001a\u0004\u0018\u00010I2\u0006\u0010A\u001a\u00020\b2\b\u0010C\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0002\u0010LJ\b\u0010M\u001a\u00020\u000eH\u0016J4\u0010N\u001a\u00020\u000e2\u0014\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0014\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0016J$\u0010Q\u001a\u00020\u000e2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010R\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020)H\u0016J,\u0010S\u001a\u00020\u000e2\u0006\u0010T\u001a\u00020\b2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010(\u001a\u00020)H\u0016J\u001a\u0010V\u001a\u00020\u000e2\b\u0010T\u001a\u0004\u0018\u00010\b2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010W\u001a\u00020\u000eH\u0016J\b\u0010X\u001a\u00020\u000eH\u0016J\b\u0010Y\u001a\u00020\u000eH\u0016J.\u0010Z\u001a\u00020\u000e2\u0006\u0010T\u001a\u00020\b2\u0006\u0010A\u001a\u00020\b2\u0014\u0010U\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0016J&\u0010[\u001a\u00020\u000e2\u0006\u0010\\\u001a\u00020\b2\u0014\u00103\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0016J\u0010\u0010]\u001a\u00020\u000e2\u0006\u0010]\u001a\u00020\bH\u0016J\u001a\u0010^\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020\b2\b\u0010`\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010a\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020\b2\b\u0010`\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010b\u001a\u00020)H\u0016J\u0018\u0010c\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\b2\u0006\u0010d\u001a\u00020\u0014H\u0016J\u0010\u0010e\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\bH\u0016J\b\u00102\u001a\u00020\bH\u0016J\b\u0010f\u001a\u00020\bH\u0016J\b\u0010g\u001a\u00020\bH\u0016J\u0010\u0010h\u001a\u00020\u000e2\u0006\u0010i\u001a\u00020)H\u0016J\b\u0010j\u001a\u00020\u000eH\u0016J\b\u0010k\u001a\u00020\u000eH\u0016J\u0019\u0010l\u001a\u0004\u0018\u0001H\u001e\"\b\b\u0000\u0010\u001e*\u00020\u001fH\u0016¢\u0006\u0002\u0010mJ\b\u0010n\u001a\u00020)H\u0016J\b\u0010o\u001a\u00020)H\u0016J\u0010\u0010p\u001a\u00020\u000e2\u0006\u0010q\u001a\u00020)H\u0016J\b\u0010r\u001a\u00020\u000eH\u0016J\n\u0010s\u001a\u0004\u0018\u00010tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006u"}, d2 = {"Lcom/posthog/PostHog$Companion;", "Lcom/posthog/PostHogInterface;", "<init>", "()V", "shared", "defaultSharedInstance", "apiKeys", "", "", "logger", "Lcom/posthog/logs/PostHogLogger;", "getLogger", "()Lcom/posthog/logs/PostHogLogger;", "captureLog", "", "message", SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY, "Lcom/posthog/logs/PostHogLogSeverity;", "attributes", "", "", "traceId", "spanId", "traceFlags", "", "(Ljava/lang/String;Lcom/posthog/logs/PostHogLogSeverity;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "overrideSharedInstance", "postHog", "resetSharedInstance", "with", "T", "Lcom/posthog/PostHogConfig;", "config", "(Lcom/posthog/PostHogConfig;)Lcom/posthog/PostHogInterface;", "withInternal", "queueExecutor", "Ljava/util/concurrent/ExecutorService;", "replayExecutor", "featureFlagsExecutor", "cachedEventsExecutor", "reloadFeatureFlags", "", "logsExecutor", "withInternal$posthog", "(Lcom/posthog/PostHogConfig;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;ZLjava/util/concurrent/ExecutorService;)Lcom/posthog/PostHogInterface;", "setup", "(Lcom/posthog/PostHogConfig;)V", "close", "capture", "event", "distinctId", DiagnosticsEntry.PROPERTIES_KEY, "userProperties", "userPropertiesSetOnce", "groups", "timestamp", "Ljava/util/Date;", "captureException", "throwable", "", "addExceptionStep", "identify", "onFeatureFlags", "Lcom/posthog/PostHogOnFeatureFlags;", "isFeatureEnabled", "key", "defaultValue", "sendFeatureFlagEvent", "(Ljava/lang/String;ZLjava/lang/Boolean;)Z", "getFeatureFlag", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Boolean;)Ljava/lang/Object;", "getAllFeatureFlags", "", "Lcom/posthog/FeatureFlagResult;", "getFeatureFlagPayload", "getFeatureFlagResult", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/posthog/FeatureFlagResult;", "flush", "setPersonProperties", "userPropertiesToSet", "userPropertiesToSetOnce", "setPersonPropertiesForFlags", "resetPersonPropertiesForFlags", "setGroupPropertiesForFlags", "type", "groupProperties", "resetGroupPropertiesForFlags", b.au, "optIn", "optOut", "group", "screen", "screenTitle", "alias", "captureFeatureView", "flag", "flagVariant", "captureFeatureInteraction", "isOptOut", "register", "value", "unregister", "getAnonymousId", "getDeviceId", "debug", "enable", "startSession", "endSession", "getConfig", "()Lcom/posthog/PostHogConfig;", "isSessionActive", "isSessionReplayActive", "startSessionReplay", "resumeCurrent", "stopSessionReplay", "getSessionId", "Ljava/util/UUID;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements PostHogInterface {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // com.posthog.PostHogInterface
        public PostHogLogger getLogger() {
            return PostHog.shared.getLogger();
        }

        @Override // com.posthog.PostHogInterface
        public void captureLog(String message, PostHogLogSeverity severity, Map<String, ? extends Object> attributes, String traceId, String spanId, Integer traceFlags) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(severity, "severity");
            PostHog.shared.captureLog(message, severity, attributes, traceId, spanId, traceFlags);
        }

        public final void overrideSharedInstance(PostHogInterface postHog) {
            Intrinsics.checkNotNullParameter(postHog, "postHog");
            PostHog.shared = postHog;
        }

        public final void resetSharedInstance() {
            PostHog.shared = PostHog.defaultSharedInstance;
        }

        public final <T extends PostHogConfig> PostHogInterface with(T config) {
            Intrinsics.checkNotNullParameter(config, "config");
            PostHog postHog = new PostHog(null, null, null, null, null, false, 63, null);
            postHog.setup(config);
            return postHog;
        }

        public final <T extends PostHogConfig> PostHogInterface withInternal$posthog(T config, ExecutorService queueExecutor, ExecutorService replayExecutor, ExecutorService featureFlagsExecutor, ExecutorService cachedEventsExecutor, boolean reloadFeatureFlags, ExecutorService logsExecutor) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(queueExecutor, "queueExecutor");
            Intrinsics.checkNotNullParameter(replayExecutor, "replayExecutor");
            Intrinsics.checkNotNullParameter(featureFlagsExecutor, "featureFlagsExecutor");
            Intrinsics.checkNotNullParameter(cachedEventsExecutor, "cachedEventsExecutor");
            Intrinsics.checkNotNullParameter(logsExecutor, "logsExecutor");
            PostHog postHog = new PostHog(queueExecutor, replayExecutor, logsExecutor, featureFlagsExecutor, cachedEventsExecutor, reloadFeatureFlags, null);
            postHog.setup(config);
            return postHog;
        }

        @Override // com.posthog.PostHogCoreInterface
        public <T extends PostHogConfig> void setup(T config) {
            Intrinsics.checkNotNullParameter(config, "config");
            PostHog.shared.setup(config);
        }

        @Override // com.posthog.PostHogCoreInterface
        public void close() {
            PostHog.shared.close();
        }

        @Override // com.posthog.PostHogInterface
        public void capture(String event, String distinctId, Map<String, ? extends Object> properties, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce, Map<String, String> groups, Date timestamp) {
            Intrinsics.checkNotNullParameter(event, "event");
            PostHog.shared.capture(event, distinctId, properties, userProperties, userPropertiesSetOnce, groups, timestamp);
        }

        @Override // com.posthog.PostHogInterface
        public void captureException(Throwable throwable, Map<String, ? extends Object> properties) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            PostHog.shared.captureException(throwable, properties);
        }

        @Override // com.posthog.PostHogInterface
        public void addExceptionStep(String message, Map<String, ? extends Object> properties) {
            Intrinsics.checkNotNullParameter(message, "message");
            PostHog.shared.addExceptionStep(message, properties);
        }

        @Override // com.posthog.PostHogCoreInterface
        public void identify(String distinctId, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce) {
            Intrinsics.checkNotNullParameter(distinctId, "distinctId");
            PostHog.shared.identify(distinctId, userProperties, userPropertiesSetOnce);
        }

        @Override // com.posthog.PostHogInterface
        public void reloadFeatureFlags(PostHogOnFeatureFlags onFeatureFlags) {
            PostHog.shared.reloadFeatureFlags(onFeatureFlags);
        }

        @Override // com.posthog.PostHogInterface
        public boolean isFeatureEnabled(String key, boolean defaultValue, Boolean sendFeatureFlagEvent) {
            Intrinsics.checkNotNullParameter(key, "key");
            return PostHog.shared.isFeatureEnabled(key, defaultValue, sendFeatureFlagEvent);
        }

        @Override // com.posthog.PostHogInterface
        public Object getFeatureFlag(String key, Object defaultValue, Boolean sendFeatureFlagEvent) {
            Intrinsics.checkNotNullParameter(key, "key");
            return PostHog.shared.getFeatureFlag(key, defaultValue, sendFeatureFlagEvent);
        }

        @Override // com.posthog.PostHogInterface
        public List<FeatureFlagResult> getAllFeatureFlags() {
            return PostHog.shared.getAllFeatureFlags();
        }

        @Override // com.posthog.PostHogInterface
        @Deprecated(message = "Use getFeatureFlagResult() instead; note it sends the $feature_flag_called event by default.", replaceWith = @ReplaceWith(expression = "getFeatureFlagResult(key)?.payload", imports = {}))
        public Object getFeatureFlagPayload(String key, Object defaultValue) {
            Intrinsics.checkNotNullParameter(key, "key");
            return PostHog.shared.getFeatureFlagPayload(key, defaultValue);
        }

        @Override // com.posthog.PostHogInterface
        public FeatureFlagResult getFeatureFlagResult(String key, Boolean sendFeatureFlagEvent) {
            Intrinsics.checkNotNullParameter(key, "key");
            return PostHog.shared.getFeatureFlagResult(key, sendFeatureFlagEvent);
        }

        @Override // com.posthog.PostHogCoreInterface
        public void flush() {
            PostHog.shared.flush();
        }

        @Override // com.posthog.PostHogInterface
        public void setPersonProperties(Map<String, ? extends Object> userPropertiesToSet, Map<String, ? extends Object> userPropertiesToSetOnce) {
            PostHog.shared.setPersonProperties(userPropertiesToSet, userPropertiesToSetOnce);
        }

        @Override // com.posthog.PostHogInterface
        public void setPersonPropertiesForFlags(Map<String, ? extends Object> userProperties, boolean reloadFeatureFlags) {
            Intrinsics.checkNotNullParameter(userProperties, "userProperties");
            PostHog.shared.setPersonPropertiesForFlags(userProperties, reloadFeatureFlags);
        }

        @Override // com.posthog.PostHogInterface
        public void resetPersonPropertiesForFlags(boolean reloadFeatureFlags) {
            PostHog.shared.resetPersonPropertiesForFlags(reloadFeatureFlags);
        }

        @Override // com.posthog.PostHogInterface
        public void setGroupPropertiesForFlags(String type, Map<String, ? extends Object> groupProperties, boolean reloadFeatureFlags) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(groupProperties, "groupProperties");
            PostHog.shared.setGroupPropertiesForFlags(type, groupProperties, reloadFeatureFlags);
        }

        @Override // com.posthog.PostHogInterface
        public void resetGroupPropertiesForFlags(String type, boolean reloadFeatureFlags) {
            PostHog.shared.resetGroupPropertiesForFlags(type, reloadFeatureFlags);
        }

        @Override // com.posthog.PostHogInterface
        public void reset() {
            PostHog.shared.reset();
        }

        @Override // com.posthog.PostHogCoreInterface
        public void optIn() {
            PostHog.shared.optIn();
        }

        @Override // com.posthog.PostHogCoreInterface
        public void optOut() {
            PostHog.shared.optOut();
        }

        @Override // com.posthog.PostHogInterface
        public void group(String type, String key, Map<String, ? extends Object> groupProperties) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(key, "key");
            PostHog.shared.group(type, key, groupProperties);
        }

        @Override // com.posthog.PostHogInterface
        public void screen(String screenTitle, Map<String, ? extends Object> properties) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            PostHog.shared.screen(screenTitle, properties);
        }

        @Override // com.posthog.PostHogInterface
        public void alias(String alias) {
            Intrinsics.checkNotNullParameter(alias, "alias");
            PostHog.shared.alias(alias);
        }

        @Override // com.posthog.PostHogInterface
        public void captureFeatureView(String flag, String flagVariant) {
            Intrinsics.checkNotNullParameter(flag, "flag");
            PostHog.shared.captureFeatureView(flag, flagVariant);
        }

        @Override // com.posthog.PostHogInterface
        public void captureFeatureInteraction(String flag, String flagVariant) {
            Intrinsics.checkNotNullParameter(flag, "flag");
            PostHog.shared.captureFeatureInteraction(flag, flagVariant);
        }

        @Override // com.posthog.PostHogCoreInterface
        public boolean isOptOut() {
            return PostHog.shared.isOptOut();
        }

        @Override // com.posthog.PostHogInterface
        public void register(String key, Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            PostHog.shared.register(key, value);
        }

        @Override // com.posthog.PostHogInterface
        public void unregister(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            PostHog.shared.unregister(key);
        }

        @Override // com.posthog.PostHogInterface
        public String distinctId() {
            return PostHog.shared.distinctId();
        }

        @Override // com.posthog.PostHogInterface
        public String getAnonymousId() {
            return PostHog.shared.getAnonymousId();
        }

        @Override // com.posthog.PostHogInterface
        public String getDeviceId() {
            return PostHog.shared.getDeviceId();
        }

        @Override // com.posthog.PostHogCoreInterface
        public void debug(boolean enable) {
            PostHog.shared.debug(enable);
        }

        @Override // com.posthog.PostHogInterface
        public void startSession() {
            PostHog.shared.startSession();
        }

        @Override // com.posthog.PostHogInterface
        public void endSession() {
            PostHog.shared.endSession();
        }

        @Override // com.posthog.PostHogInterface
        public <T extends PostHogConfig> T getConfig() {
            return (T) PostHog.shared.getConfig();
        }

        @Override // com.posthog.PostHogInterface
        public boolean isSessionActive() {
            return PostHog.shared.isSessionActive();
        }

        @Override // com.posthog.PostHogInterface
        public boolean isSessionReplayActive() {
            return PostHog.shared.isSessionReplayActive();
        }

        @Override // com.posthog.PostHogInterface
        public void startSessionReplay(boolean resumeCurrent) {
            PostHog.shared.startSessionReplay(resumeCurrent);
        }

        @Override // com.posthog.PostHogInterface
        public void stopSessionReplay() {
            PostHog.shared.stopSessionReplay();
        }

        @Override // com.posthog.PostHogInterface
        public UUID getSessionId() {
            return PostHog.shared.getSessionId();
        }
    }

    static {
        PostHog postHog = new PostHog(null, null, null, null, null, false, 63, null);
        shared = postHog;
        defaultSharedInstance = postHog;
        apiKeys = new LinkedHashSet();
    }
}

package com.posthog.android.replay;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Switch;
import android.widget.TextView;
import androidx.compose.ui.node.RootForTest;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsOwner;
import androidx.compose.ui.semantics.SemanticsOwnerKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.facebook.react.uimanager.ViewProps;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.posthog.PostHogIntegration;
import com.posthog.PostHogInterface;
import com.posthog.android.PostHogAndroidConfig;
import com.posthog.android.internal.MainHandler;
import com.posthog.android.internal.PostHogAndroidUtilsKt;
import com.posthog.android.internal.PostHogScreenSizeInfo;
import com.posthog.android.replay.internal.NextDrawListener;
import com.posthog.android.replay.internal.NextDrawListenerKt;
import com.posthog.android.replay.internal.ViewTreeSnapshotStatus;
import com.posthog.internal.PostHogRemoteConfig;
import com.posthog.internal.PostHogSessionManager;
import com.posthog.internal.PostHogThreadFactory;
import com.posthog.internal.replay.PostHogSessionReplayHandler;
import com.posthog.internal.replay.RRCustomEvent;
import com.posthog.internal.replay.RRFullSnapshotEvent;
import com.posthog.internal.replay.RRIncrementalMouseInteractionData;
import com.posthog.internal.replay.RRIncrementalMouseInteractionEvent;
import com.posthog.internal.replay.RRIncrementalMutationData;
import com.posthog.internal.replay.RRIncrementalSnapshotEvent;
import com.posthog.internal.replay.RRMetaEvent;
import com.posthog.internal.replay.RRMouseInteraction;
import com.posthog.internal.replay.RRMutatedNode;
import com.posthog.internal.replay.RRRemovedNode;
import com.posthog.internal.replay.RRStyle;
import com.posthog.internal.replay.RRUtilsKt;
import com.posthog.internal.replay.RRWireframe;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import curtains.Curtains;
import curtains.DispatchState;
import curtains.OnRootViewsChangedListener;
import curtains.TouchEventInterceptor;
import curtains.WindowsKt;
import fr.greweb.reactnativeviewshot.ViewShot;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PostHogReplayIntegration.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000Ù\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\r*\u0001A\u0018\u0000 »\u00012\u00020\u00012\u00020\u0002:\u0002»\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001d\u001a\u00020\u001cH\u0002J\u0010\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\rH\u0002J\u001a\u0010H\u001a\u00020F2\u0006\u0010I\u001a\u00020\r2\b\b\u0002\u0010J\u001a\u00020/H\u0002J&\u0010M\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0006\u0012\u0004\u0018\u00010O0N2\u0006\u0010I\u001a\u00020\r2\u0006\u0010P\u001a\u00020/H\u0002J \u0010S\u001a\u00020F2\u0006\u0010T\u001a\u00020>2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020XH\u0002J\u0010\u0010Y\u001a\u00020F2\u0006\u0010Z\u001a\u00020\u000eH\u0002J\u0018\u0010[\u001a\u00020F2\u0006\u0010I\u001a\u00020\r2\u0006\u0010Z\u001a\u00020\u000eH\u0002J\u0010\u0010\\\u001a\u00020F2\u0006\u00106\u001a\u000207H\u0016J\b\u0010]\u001a\u00020FH\u0016J\u0012\u0010^\u001a\u0004\u0018\u000103*\u00060_R\u00020`H\u0002J$\u0010a\u001a\u00020F2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\r0c2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020e0cH\u0002J\f\u0010f\u001a\u00020/*\u00020\rH\u0002J\f\u0010g\u001a\u00020/*\u00020hH\u0002J\u001a\u0010i\u001a\u0004\u0018\u00010+*\u00020\r2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010-H\u0002J\f\u0010k\u001a\u00020/*\u00020\rH\u0002J\u000e\u0010l\u001a\u0004\u0018\u00010+*\u00020mH\u0002J\f\u0010n\u001a\u00020/*\u00020\rH\u0002J\f\u0010o\u001a\u00020/*\u00020\rH\u0002J\f\u0010p\u001a\u00020/*\u00020\rH\u0002J\u0016\u0010q\u001a\u00020/*\u00020\r2\b\b\u0002\u0010r\u001a\u00020/H\u0002J\u0016\u0010s\u001a\u00020/*\u00020\r2\b\b\u0002\u0010r\u001a\u00020/H\u0002J\u0016\u0010t\u001a\u00020/*\u00020m2\b\b\u0002\u0010r\u001a\u00020/H\u0002J.\u0010u\u001a\u00020/2\u0006\u0010I\u001a\u00020\r2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020+0w2\u000e\b\u0002\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00110yH\u0002J\u001e\u0010z\u001a\u00020F2\u0006\u0010I\u001a\u00020\r2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020+0wH\u0002J\f\u0010{\u001a\u00020+*\u00020|H\u0002J\u001b\u0010}\u001a\u00020/*\u00020~2\r\u0010\u007f\u001a\t\u0012\u0004\u0012\u00020/0\u0080\u0001H\u0002J\r\u0010\u0081\u0001\u001a\u00020/*\u00020\rH\u0002J\u0019\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001*\u00020\r2\u0007\u0010\u0086\u0001\u001a\u00020eH\u0003J\u0018\u0010\u0087\u0001\u001a\u00020/*\u00030\u0088\u00012\b\b\u0002\u0010r\u001a\u00020/H\u0002J\u0018\u0010\u0089\u0001\u001a\u00020/*\u00030\u008a\u00012\b\b\u0002\u0010r\u001a\u00020/H\u0002J-\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0085\u0001*\u00020\r2\u000b\b\u0002\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010r\u001a\u00020/H\u0002¢\u0006\u0003\u0010\u008d\u0001J\u0015\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0007\u0010\u0090\u0001\u001a\u00020hH\u0002J\u000e\u0010^\u001a\u0004\u0018\u000103*\u00020hH\u0003J,\u0010\u0091\u0001\u001a\u0004\u0018\u000103*\u00020h2\u0007\u0010\u0092\u0001\u001a\u00020\u00112\u0007\u0010\u0093\u0001\u001a\u00020\u00112\t\b\u0002\u0010\u0094\u0001\u001a\u00020/H\u0002J\u0010\u0010\u0095\u0001\u001a\u0004\u0018\u00010h*\u00030\u0096\u0001H\u0002J\f\u0010^\u001a\u000203*\u00020\u0011H\u0002J\u001d\u0010\u0097\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010\u0098\u0001*\n\u0012\u0005\u0012\u00030\u0085\u00010\u0098\u0001H\u0002JV\u0010\u0099\u0001\u001a-\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0085\u00010\u0098\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0085\u00010\u0098\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0085\u00010\u0098\u00010\u009a\u00012\u000f\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010\u0098\u00012\u000f\u0010\u009c\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010\u0098\u0001H\u0002J \u0010\u009d\u0001\u001a\u00030\u008f\u0001*\u00020h2\u0007\u0010\u0092\u0001\u001a\u00020\u00112\u0007\u0010\u0093\u0001\u001a\u00020\u0011H\u0002J\u0016\u0010\u009e\u0001\u001a\u00020$*\u00020V2\u0007\u0010\u009f\u0001\u001a\u00020\u0011H\u0002J\u0016\u0010 \u0001\u001a\u00020$*\u00020V2\u0007\u0010\u009f\u0001\u001a\u00020\u0011H\u0002J\u0018\u0010¡\u0001\u001a\u00020/*\u00020\r2\t\b\u0002\u0010¢\u0001\u001a\u00020/H\u0002J\r\u0010£\u0001\u001a\u00020/*\u00020\rH\u0002J\u000f\u0010¤\u0001\u001a\u0004\u0018\u00010h*\u00020hH\u0002J\r\u0010¥\u0001\u001a\u000203*\u000203H\u0002J\t\u0010¦\u0001\u001a\u00020/H\u0003J\u0012\u0010§\u0001\u001a\u00020F2\u0007\u0010¨\u0001\u001a\u00020/H\u0016J\t\u0010©\u0001\u001a\u00020FH\u0002J\t\u0010ª\u0001\u001a\u00020FH\u0016J\t\u0010«\u0001\u001a\u00020/H\u0016J*\u0010¬\u0001\u001a\u00020F2\u0007\u0010\u00ad\u0001\u001a\u0002032\u0016\u0010®\u0001\u001a\u0011\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000201\u0018\u00010¯\u0001H\u0016J\t\u0010°\u0001\u001a\u00020FH\u0016J\t\u0010±\u0001\u001a\u00020/H\u0002J\u001f\u0010²\u0001\u001a\u00020F2\t\u0010³\u0001\u001a\u0004\u0018\u0001032\t\b\u0002\u0010´\u0001\u001a\u00020/H\u0002J\u0011\u0010¶\u0001\u001a\u00020F2\u0006\u00108\u001a\u000209H\u0002J\u0011\u0010·\u0001\u001a\u00020F2\u0006\u00108\u001a\u000209H\u0002J\t\u0010¸\u0001\u001a\u00020FH\u0016J\t\u0010¹\u0001\u001a\u00020FH\u0002J\t\u0010º\u0001\u001a\u00020FH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0018\u001a\u0004\b%\u0010&R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0004\n\u0002\u0010?R\u0010\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0004\n\u0002\u0010BR\u000e\u0010C\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020LX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0082\u0001\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010\u0018\u001a\u0005\b\u0082\u0001\u00105R\u0016\u0010µ\u0001\u001a\u00020/8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u00105¨\u0006¼\u0001"}, d2 = {"Lcom/posthog/android/replay/PostHogReplayIntegration;", "Lcom/posthog/PostHogIntegration;", "Lcom/posthog/internal/replay/PostHogSessionReplayHandler;", "context", "Landroid/content/Context;", "config", "Lcom/posthog/android/PostHogAndroidConfig;", "mainHandler", "Lcom/posthog/android/internal/MainHandler;", "<init>", "(Landroid/content/Context;Lcom/posthog/android/PostHogAndroidConfig;Lcom/posthog/android/internal/MainHandler;)V", "decorViews", "Ljava/util/WeakHashMap;", "Landroid/view/View;", "Lcom/posthog/android/replay/internal/ViewTreeSnapshotStatus;", "passwordInputTypes", "", "", "executor", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "getExecutor", "()Ljava/util/concurrent/ScheduledExecutorService;", "executor$delegate", "Lkotlin/Lazy;", "pixelCopyThread", "Landroid/os/HandlerThread;", "pixelCopyHandler", "Landroid/os/Handler;", "ensurePixelCopyHandler", "displayMetrics", "Landroid/util/DisplayMetrics;", "getDisplayMetrics", "()Landroid/util/DisplayMetrics;", "displayMetrics$delegate", "screenDensity", "", "getScreenDensity", "()F", "screenDensity$delegate", "paint", "Landroid/graphics/Paint;", "reusableRect", "Landroid/graphics/Rect;", "reusablePoint", "Landroid/graphics/Point;", "isSessionReplayActive", "", "eventTriggersLock", "", "triggerActivatedSessionId", "", "isNativeSdk", "()Z", "postHog", "Lcom/posthog/PostHogInterface;", "replayQueue", "Lcom/posthog/android/replay/PostHogReplayQueue;", "replaySessionId", "bufferingLock", "hasPassedMinimumDuration", "cachedMinimumDurationMs", "", "Ljava/lang/Long;", "replayBufferDelegate", "com/posthog/android/replay/PostHogReplayIntegration$replayBufferDelegate$1", "Lcom/posthog/android/replay/PostHogReplayIntegration$replayBufferDelegate$1;", "isOnDrawnCalled", "isOnlyAnimationRedraw", "onDrawCallback", "", "decorView", "addView", "view", "added", "onRootViewsChangedListener", "Lcurtains/OnRootViewsChangedListener;", "detectKeyboardVisibility", "Lkotlin/Pair;", "Lcom/posthog/internal/replay/RRCustomEvent;", "visible", "onTouchEventListener", "Lcurtains/TouchEventInterceptor;", "generateMouseInteractions", "timestamp", "motionEvent", "Landroid/view/MotionEvent;", "type", "Lcom/posthog/internal/replay/RRMouseInteraction;", "resetViewSnapshotStates", "status", "clearViewListeners", "install", "uninstall", "toRGBColor", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "generateSnapshot", "viewRef", "Ljava/lang/ref/WeakReference;", "windowRef", "Landroid/view/Window;", "isVisible", "shouldMaskDrawable", "Landroid/graphics/drawable/Drawable;", "globalVisibleRect", "offset", "hasGlobalVisibleRect", "getTextAreaGlobalVisibleRect", "Landroid/widget/TextView;", "isViewStateStableForMatrixOperations", "isAnimationRunning", "isComputingLayout", "isTextInputSensitive", "ancestorUnmasked", "isAnyInputSensitive", "shouldMaskTextView", "findMaskableWidgets", "maskableWidgets", "", "visitedViews", "", "findMaskableComposeWidgets", "toRect", "Landroidx/compose/ui/geometry/Rect;", "hasActiveModifier", "Landroidx/compose/ui/semantics/SemanticsNode;", "key", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "isComposeView", "isComposeAvailable", "isComposeAvailable$delegate", "toScreenshotWireframe", "Lcom/posthog/internal/replay/RRWireframe;", "window", "shouldMaskImage", "Landroid/widget/ImageView;", "shouldMaskSpinner", "Landroid/widget/Spinner;", "toWireframe", "parentId", "(Landroid/view/View;Ljava/lang/Integer;Z)Lcom/posthog/internal/replay/RRWireframe;", "runDrawableConverter", "Landroid/graphics/Bitmap;", "drawable", ViewShot.Results.BASE_64, "width", "height", "cloned", "getFirstDrawable", "Landroid/graphics/drawable/LayerDrawable;", "flattenChildren", "", "findAddedAndRemovedItems", "Lkotlin/Triple;", "oldItems", "newItems", "toBitmap", "getRawXCompat", FirebaseAnalytics.Param.INDEX, "getRawYCompat", "isNoCapture", "maskInput", "isUnmasked", "copy", "mask", "isSupported", "start", "resumeCurrent", "clearSnapshotStates", "stop", "isActive", "onEvent", "event", DiagnosticsEntry.PROPERTIES_KEY, "", "onSessionIdChanged", "shouldWaitForEventTriggers", "resetSessionStateIfNeeded", "currentSessionId", "force", "isBuffering", "onReplayBufferSnapshot", "migrateBufferToQueueOnBackgroundThread", "onRemoteConfig", "updateCachedMinimumDuration", "resetBufferingState", "Companion", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogReplayIntegration implements PostHogIntegration, PostHogSessionReplayHandler {
    public static final String ANDROID_COMPOSE_VIEW = "AndroidComposeView";
    public static final String ANDROID_COMPOSE_VIEW_CLASS_NAME = "androidx.compose.ui.platform.AndroidComposeView";
    public static final String PH_NO_CAPTURE_LABEL = "ph-no-capture";
    public static final String PH_NO_MASK_LABEL = "ph-no-mask";
    private static volatile boolean integrationInstalled;
    private final Object bufferingLock;
    private Long cachedMinimumDurationMs;
    private final PostHogAndroidConfig config;
    private final Context context;
    private final WeakHashMap<View, ViewTreeSnapshotStatus> decorViews;

    /* JADX INFO: renamed from: displayMetrics$delegate, reason: from kotlin metadata */
    private final Lazy displayMetrics;
    private final Object eventTriggersLock;

    /* JADX INFO: renamed from: executor$delegate, reason: from kotlin metadata */
    private final Lazy executor;
    private volatile boolean hasPassedMinimumDuration;

    /* JADX INFO: renamed from: isComposeAvailable$delegate, reason: from kotlin metadata */
    private final Lazy isComposeAvailable;
    private volatile boolean isOnDrawnCalled;
    private volatile boolean isOnlyAnimationRedraw;
    private volatile boolean isSessionReplayActive;
    private final MainHandler mainHandler;
    private final OnRootViewsChangedListener onRootViewsChangedListener;
    private final TouchEventInterceptor onTouchEventListener;
    private final Paint paint;
    private final Set<Integer> passwordInputTypes;
    private Handler pixelCopyHandler;
    private HandlerThread pixelCopyThread;
    private PostHogInterface postHog;
    private final PostHogReplayIntegration$replayBufferDelegate$1 replayBufferDelegate;
    private PostHogReplayQueue replayQueue;
    private volatile String replaySessionId;
    private final Point reusablePoint;
    private final Rect reusableRect;

    /* JADX INFO: renamed from: screenDensity$delegate, reason: from kotlin metadata */
    private final Lazy screenDensity;
    private volatile String triggerActivatedSessionId;

    /* JADX WARN: Type inference failed for: r2v16, types: [com.posthog.android.replay.PostHogReplayIntegration$replayBufferDelegate$1] */
    public PostHogReplayIntegration(Context context, PostHogAndroidConfig config, MainHandler mainHandler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
        this.context = context;
        this.config = config;
        this.mainHandler = mainHandler;
        this.decorViews = new WeakHashMap<>();
        this.passwordInputTypes = SetsKt.setOf((Object[]) new Integer[]{128, 144, 224, 16});
        this.executor = LazyKt.lazy(new Function0() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PostHogReplayIntegration.executor_delegate$lambda$0();
            }
        });
        this.displayMetrics = LazyKt.lazy(new Function0() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PostHogReplayIntegration.displayMetrics_delegate$lambda$4(this.f$0);
            }
        });
        this.screenDensity = LazyKt.lazy(new Function0() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(PostHogReplayIntegration.screenDensity_delegate$lambda$5(this.f$0));
            }
        });
        Paint paint = new Paint();
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.paint = paint;
        this.reusableRect = new Rect();
        this.reusablePoint = new Point();
        this.eventTriggersLock = new Object();
        this.bufferingLock = new Object();
        this.replayBufferDelegate = new PostHogReplayBufferDelegate() { // from class: com.posthog.android.replay.PostHogReplayIntegration$replayBufferDelegate$1
            @Override // com.posthog.android.replay.PostHogReplayBufferDelegate
            public boolean isBuffering() {
                return this.this$0.isBuffering();
            }

            @Override // com.posthog.android.replay.PostHogReplayBufferDelegate
            public void onReplayBufferSnapshot(PostHogReplayQueue replayQueue) {
                Intrinsics.checkNotNullParameter(replayQueue, "replayQueue");
                this.this$0.onReplayBufferSnapshot(replayQueue);
            }
        };
        this.onRootViewsChangedListener = new OnRootViewsChangedListener() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda13
            @Override // curtains.OnRootViewsChangedListener
            public final void onRootViewsChanged(View view, boolean z) {
                PostHogReplayIntegration.onRootViewsChangedListener$lambda$15(this.f$0, view, z);
            }
        };
        this.onTouchEventListener = new TouchEventInterceptor() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda14
            @Override // curtains.TouchEventInterceptor
            public final DispatchState intercept(MotionEvent motionEvent, Function1 function1) {
                return PostHogReplayIntegration.onTouchEventListener$lambda$17(this.f$0, motionEvent, function1);
            }
        };
        this.isComposeAvailable = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PostHogReplayIntegration.isComposeAvailable_delegate$lambda$39(this.f$0));
            }
        });
    }

    private final ScheduledExecutorService getExecutor() {
        return (ScheduledExecutorService) this.executor.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledExecutorService executor_delegate$lambda$0() {
        return Executors.newSingleThreadScheduledExecutor(new PostHogThreadFactory("PostHogReplayThread"));
    }

    private final Handler ensurePixelCopyHandler() {
        Handler handler;
        HandlerThread handlerThread = this.pixelCopyThread;
        if (handlerThread != null && handlerThread.isAlive() && (handler = this.pixelCopyHandler) != null) {
            return handler;
        }
        HandlerThread handlerThread2 = new HandlerThread("PostHogReplayScreenshot");
        handlerThread2.start();
        Handler handler2 = new Handler(handlerThread2.getLooper());
        this.pixelCopyThread = handlerThread2;
        this.pixelCopyHandler = handler2;
        return handler2;
    }

    private final DisplayMetrics getDisplayMetrics() {
        return (DisplayMetrics) this.displayMetrics.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisplayMetrics displayMetrics_delegate$lambda$4(PostHogReplayIntegration postHogReplayIntegration) {
        return PostHogAndroidUtilsKt.displayMetrics(postHogReplayIntegration.context);
    }

    private final float getScreenDensity() {
        return ((Number) this.screenDensity.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float screenDensity_delegate$lambda$5(PostHogReplayIntegration postHogReplayIntegration) {
        return postHogReplayIntegration.getDisplayMetrics().density;
    }

    private final boolean isNativeSdk() {
        return !Intrinsics.areEqual(this.config.getSdkName(), "posthog-flutter");
    }

    private final void onDrawCallback(View decorView) {
        this.isOnDrawnCalled = true;
        this.isOnlyAnimationRedraw = decorView.hasTransientState() && !isAnimationRunning(decorView);
    }

    static /* synthetic */ void addView$default(PostHogReplayIntegration postHogReplayIntegration, View view, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        postHogReplayIntegration.addView(view, z);
    }

    private final void addView(View view, boolean added) {
        ViewTreeSnapshotStatus viewTreeSnapshotStatus;
        try {
            final Window phoneWindow = WindowsKt.getPhoneWindow(view);
            if (phoneWindow != null) {
                View viewPeekDecorView = phoneWindow.peekDecorView();
                boolean z = false;
                if (viewPeekDecorView != null && this.decorViews.get(viewPeekDecorView) != null) {
                    z = true;
                }
                if (added) {
                    if (WindowsKt.getWindowAttachCount(view) != 0 && z) {
                        this.config.getLogger().log("Session Replay already has onDecorViewReady.");
                        return;
                    }
                    WindowsKt.onDecorViewReady(phoneWindow, new Function1() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PostHogReplayIntegration.addView$lambda$14$lambda$11(this.f$0, phoneWindow, (View) obj);
                        }
                    });
                    WindowsKt.getTouchEventInterceptors(phoneWindow).add(this.onTouchEventListener);
                    return;
                }
                View viewPeekDecorView2 = phoneWindow.peekDecorView();
                if (viewPeekDecorView2 == null || (viewTreeSnapshotStatus = this.decorViews.get(viewPeekDecorView2)) == null) {
                    return;
                }
                clearViewListeners(viewPeekDecorView2, viewTreeSnapshotStatus);
            }
        } catch (Throwable th) {
            this.config.getLogger().log("Session Replay OnRootViewsChangedListener failed: " + th + '.');
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addView$lambda$14$lambda$11(final PostHogReplayIntegration postHogReplayIntegration, final Window window, final View decorView) {
        Intrinsics.checkNotNullParameter(decorView, "decorView");
        try {
            postHogReplayIntegration.decorViews.put(decorView, new ViewTreeSnapshotStatus(NextDrawListener.INSTANCE.onNextDraw$posthog_android_release(decorView, postHogReplayIntegration.mainHandler, postHogReplayIntegration.config.getDateProvider(), postHogReplayIntegration.config.getSessionReplayConfig().getThrottleDelayMs(), new Function0() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PostHogReplayIntegration.addView$lambda$14$lambda$11$lambda$8(this.f$0, decorView);
                }
            }, new Function0() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PostHogReplayIntegration.addView$lambda$14$lambda$11$lambda$10(this.f$0, decorView, window);
                }
            }), false, false, false, null, 30, null));
        } catch (Throwable th) {
            postHogReplayIntegration.config.getLogger().log("Session Replay onDecorViewReady failed: " + th + '.');
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addView$lambda$14$lambda$11$lambda$8(PostHogReplayIntegration postHogReplayIntegration, View view) {
        postHogReplayIntegration.onDrawCallback(view);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addView$lambda$14$lambda$11$lambda$10(final PostHogReplayIntegration postHogReplayIntegration, final View view, final Window window) {
        if (!postHogReplayIntegration.getIsSessionReplayActive() || !postHogReplayIntegration.isNativeSdk()) {
            return Unit.INSTANCE;
        }
        postHogReplayIntegration.getExecutor().submit(new Runnable() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                PostHogReplayIntegration.addView$lambda$14$lambda$11$lambda$10$lambda$9(this.f$0, view, window);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addView$lambda$14$lambda$11$lambda$10$lambda$9(PostHogReplayIntegration postHogReplayIntegration, View view, Window window) {
        try {
            postHogReplayIntegration.generateSnapshot(new WeakReference<>(view), new WeakReference<>(window));
        } catch (Throwable th) {
            postHogReplayIntegration.config.getLogger().log("Session Replay generateSnapshot failed: " + th + '.');
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRootViewsChangedListener$lambda$15(PostHogReplayIntegration postHogReplayIntegration, View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        postHogReplayIntegration.addView(view, z);
    }

    private final Pair<Boolean, RRCustomEvent> detectKeyboardVisibility(View view, boolean visible) {
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(view);
        if (rootWindowInsets == null) {
            return new Pair<>(Boolean.valueOf(visible), null);
        }
        boolean zIsVisible = rootWindowInsets.isVisible(WindowInsetsCompat.Type.ime());
        if (visible == zIsVisible) {
            return new Pair<>(Boolean.valueOf(visible), null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!zIsVisible) {
            linkedHashMap.put("open", false);
        } else {
            int i = rootWindowInsets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
            linkedHashMap.put("open", true);
            linkedHashMap.put("height", Integer.valueOf(PostHogAndroidUtilsKt.densityValue(i, getScreenDensity())));
        }
        return new Pair<>(Boolean.valueOf(zIsVisible), new RRCustomEvent("keyboard", linkedHashMap, this.config.getDateProvider().currentTimeMillis()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DispatchState onTouchEventListener$lambda$17(final PostHogReplayIntegration postHogReplayIntegration, MotionEvent motionEvent, Function1 dispatch) {
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        Intrinsics.checkNotNullParameter(dispatch, "dispatch");
        final long jCurrentTimeMillis = postHogReplayIntegration.config.getDateProvider().currentTimeMillis();
        try {
            DispatchState dispatchState = (DispatchState) dispatch.invoke(motionEvent);
            try {
                final MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                postHogReplayIntegration.getExecutor().submit(new Runnable() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda17
                    @Override // java.lang.Runnable
                    public final void run() {
                        PostHogReplayIntegration.onTouchEventListener$lambda$17$lambda$16(this.f$0, motionEventObtain, jCurrentTimeMillis);
                    }
                });
            } catch (Throwable unused) {
            }
            return dispatchState;
        } catch (Throwable th) {
            postHogReplayIntegration.config.getLogger().log("TouchEventInterceptor " + motionEvent + " failed: " + th + '.');
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTouchEventListener$lambda$17$lambda$16(PostHogReplayIntegration postHogReplayIntegration, MotionEvent motionEvent, long j) {
        try {
            if (postHogReplayIntegration.getIsSessionReplayActive()) {
                int action = motionEvent.getAction() & 255;
                if (action == 0) {
                    Intrinsics.checkNotNull(motionEvent);
                    postHogReplayIntegration.generateMouseInteractions(j, motionEvent, RRMouseInteraction.TouchStart);
                } else if (action == 1) {
                    Intrinsics.checkNotNull(motionEvent);
                    postHogReplayIntegration.generateMouseInteractions(j, motionEvent, RRMouseInteraction.TouchEnd);
                }
            }
        } catch (Throwable th) {
            try {
                postHogReplayIntegration.config.getLogger().log("Executor#OnTouchEventListener " + motionEvent + " failed: " + th + '.');
            } finally {
                motionEvent.recycle();
            }
        }
    }

    private final void generateMouseInteractions(long timestamp, MotionEvent motionEvent, RRMouseInteraction type) {
        ArrayList arrayList = new ArrayList();
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            try {
                try {
                    arrayList.add(new RRIncrementalMouseInteractionEvent(new RRIncrementalMouseInteractionData(motionEvent.getPointerId(i), type, PostHogAndroidUtilsKt.densityValue((int) getRawXCompat(motionEvent, i), getScreenDensity()), PostHogAndroidUtilsKt.densityValue((int) getRawYCompat(motionEvent, i), getScreenDensity()), null, 0, null, 112, null), timestamp));
                } catch (Throwable th) {
                    th = th;
                    this.config.getLogger().log("Reading MotionEvent pointers failed: " + th + '.');
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        RRUtilsKt.capture(arrayList, this.postHog);
    }

    private final void resetViewSnapshotStates(ViewTreeSnapshotStatus status) {
        status.setSentFullSnapshot(false);
        status.setSentMetaEvent(false);
        status.setKeyboardVisible(false);
        status.setLastSnapshot(null);
    }

    private final void clearViewListeners(final View view, final ViewTreeSnapshotStatus status) {
        if (NextDrawListenerKt.isAliveAndAttachedToWindow(view)) {
            this.mainHandler.getHandler().post(new Runnable() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    PostHogReplayIntegration.clearViewListeners$lambda$18(view, status, this);
                }
            });
        }
        Window phoneWindow = WindowsKt.getPhoneWindow(view);
        if (phoneWindow != null) {
            WindowsKt.getTouchEventInterceptors(phoneWindow).remove(this.onTouchEventListener);
        }
        this.decorViews.remove(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearViewListeners$lambda$18(View view, ViewTreeSnapshotStatus viewTreeSnapshotStatus, PostHogReplayIntegration postHogReplayIntegration) {
        if (NextDrawListenerKt.isAliveAndAttachedToWindow(view)) {
            try {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnDrawListener(viewTreeSnapshotStatus.getListener());
                }
            } catch (Throwable th) {
                postHogReplayIntegration.config.getLogger().log("Removing the viewTreeObserver failed: " + th + '.');
            }
        }
    }

    @Override // com.posthog.PostHogIntegration
    public void install(PostHogInterface postHog) {
        Intrinsics.checkNotNullParameter(postHog, "postHog");
        if (integrationInstalled || !isSupported()) {
            return;
        }
        integrationInstalled = true;
        this.postHog = postHog;
        PostHogReplayQueue replayQueueHolder = this.config.getReplayQueueHolder();
        this.replayQueue = replayQueueHolder;
        if (replayQueueHolder != null) {
            replayQueueHolder.clearBuffer$posthog_android_release();
        }
        PostHogReplayQueue postHogReplayQueue = this.replayQueue;
        if (postHogReplayQueue != null) {
            postHogReplayQueue.setBufferDelegate$posthog_android_release(this.replayBufferDelegate);
        }
        updateCachedMinimumDuration();
        Iterator<T> it = Curtains.getRootViews().iterator();
        while (it.hasNext()) {
            addView$default(this, (View) it.next(), false, 2, null);
        }
        try {
            Curtains.getOnRootViewsChangedListeners().add(this.onRootViewsChangedListener);
        } catch (Throwable th) {
            this.config.getLogger().log("Session Replay setup failed: " + th + '.');
        }
    }

    @Override // com.posthog.PostHogIntegration
    public void uninstall() {
        try {
            integrationInstalled = false;
            this.postHog = null;
            PostHogReplayQueue postHogReplayQueue = this.replayQueue;
            if (postHogReplayQueue != null) {
                postHogReplayQueue.setBufferDelegate$posthog_android_release(null);
            }
            this.replayQueue = null;
            this.replaySessionId = null;
            Curtains.getOnRootViewsChangedListeners().remove(this.onRootViewsChangedListener);
            Set<Map.Entry<View, ViewTreeSnapshotStatus>> setEntrySet = this.decorViews.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                clearViewListeners((View) key, (ViewTreeSnapshotStatus) value);
            }
            this.isSessionReplayActive = false;
            this.isOnDrawnCalled = false;
            this.isOnlyAnimationRedraw = false;
            HandlerThread handlerThread = this.pixelCopyThread;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            this.pixelCopyThread = null;
            this.pixelCopyHandler = null;
            clearSnapshotStates();
            this.decorViews.clear();
        } catch (Throwable th) {
            this.config.getLogger().log("Session Replay uninstall failed: " + th + '.');
        }
    }

    private final String toRGBColor(Resources.Theme theme) {
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(R.attr.windowBackground, typedValue, true);
        Integer numValueOf = (typedValue.type < 28 || typedValue.type > 31) ? null : Integer.valueOf(typedValue.data);
        if (numValueOf != null) {
            return toRGBColor(numValueOf.intValue());
        }
        return null;
    }

    private final void generateSnapshot(WeakReference<View> viewRef, WeakReference<Window> windowRef) {
        View view;
        ViewTreeSnapshotStatus viewTreeSnapshotStatus;
        Window window;
        RRWireframe wireframe$default;
        String strSubstringAfter$default;
        WindowManager.LayoutParams attributes;
        CharSequence title;
        String string;
        Resources.Theme theme;
        String rGBColor;
        RRStyle style;
        if (!getIsSessionReplayActive() || (view = viewRef.get()) == null || (viewTreeSnapshotStatus = this.decorViews.get(view)) == null || (window = windowRef.get()) == null || !NextDrawListenerKt.isAlive(view)) {
            return;
        }
        long jCurrentTimeMillis = this.config.getDateProvider().currentTimeMillis();
        if (this.config.getSessionReplayConfig().getScreenshot()) {
            wireframe$default = toScreenshotWireframe(view, window);
            if (wireframe$default == null) {
                return;
            }
        } else {
            wireframe$default = toWireframe$default(this, view, null, false, 3, null);
            if (wireframe$default == null) {
                return;
            }
        }
        RRStyle style2 = wireframe$default.getStyle();
        if ((style2 != null ? style2.getBackgroundColor() : null) == null && !this.config.getSessionReplayConfig().getScreenshot() && (theme = this.context.getTheme()) != null && (rGBColor = toRGBColor(theme)) != null && (style = wireframe$default.getStyle()) != null) {
            style.setBackgroundColor(rGBColor);
        }
        ArrayList arrayList = new ArrayList();
        if (!viewTreeSnapshotStatus.getSentMetaEvent()) {
            Window phoneWindow = WindowsKt.getPhoneWindow(view);
            if (phoneWindow == null || (attributes = phoneWindow.getAttributes()) == null || (title = attributes.getTitle()) == null || (string = title.toString()) == null || (strSubstringAfter$default = StringsKt.substringAfter$default(string, DomExceptionUtils.SEPARATOR, (String) null, 2, (Object) null)) == null) {
                strSubstringAfter$default = "";
            }
            String str = strSubstringAfter$default;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            PostHogScreenSizeInfo postHogScreenSizeInfoScreenSize = PostHogAndroidUtilsKt.screenSize(context);
            if (postHogScreenSizeInfoScreenSize == null) {
                return;
            }
            arrayList.add(new RRMetaEvent(postHogScreenSizeInfoScreenSize.getWidth(), postHogScreenSizeInfoScreenSize.getHeight(), jCurrentTimeMillis, str));
            viewTreeSnapshotStatus.setSentMetaEvent(true);
        }
        if (!viewTreeSnapshotStatus.getSentFullSnapshot()) {
            arrayList.add(new RRFullSnapshotEvent(CollectionsKt.listOf(wireframe$default), 0, 0, jCurrentTimeMillis));
            viewTreeSnapshotStatus.setSentFullSnapshot(true);
        } else {
            RRWireframe lastSnapshot = viewTreeSnapshotStatus.getLastSnapshot();
            Triple<List<RRWireframe>, List<RRWireframe>, List<RRWireframe>> tripleFindAddedAndRemovedItems = findAddedAndRemovedItems(flattenChildren(lastSnapshot != null ? CollectionsKt.listOf(lastSnapshot) : CollectionsKt.emptyList()), flattenChildren(CollectionsKt.listOf(wireframe$default)));
            List<RRWireframe> listComponent1 = tripleFindAddedAndRemovedItems.component1();
            List<RRWireframe> listComponent2 = tripleFindAddedAndRemovedItems.component2();
            List<RRWireframe> listComponent3 = tripleFindAddedAndRemovedItems.component3();
            ArrayList arrayList2 = new ArrayList();
            for (RRWireframe rRWireframe : listComponent1) {
                arrayList2.add(new RRMutatedNode(rRWireframe, rRWireframe.getParentId()));
            }
            ArrayList arrayList3 = new ArrayList();
            for (RRWireframe rRWireframe2 : listComponent2) {
                arrayList3.add(new RRRemovedNode(rRWireframe2.getId(), rRWireframe2.getParentId()));
            }
            ArrayList arrayList4 = new ArrayList();
            for (RRWireframe rRWireframe3 : listComponent3) {
                arrayList4.add(new RRMutatedNode(rRWireframe3, rRWireframe3.getParentId()));
            }
            ArrayList arrayList5 = arrayList2;
            if (!arrayList5.isEmpty() || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
                if (arrayList5.isEmpty()) {
                    arrayList5 = null;
                }
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = arrayList3;
                if (arrayList7.isEmpty()) {
                    arrayList7 = null;
                }
                ArrayList arrayList8 = arrayList4;
                arrayList.add(new RRIncrementalSnapshotEvent(new RRIncrementalMutationData(arrayList6, arrayList7, arrayList8.isEmpty() ? null : arrayList8, null, 8, null), jCurrentTimeMillis));
            }
        }
        Pair<Boolean, RRCustomEvent> pairDetectKeyboardVisibility = detectKeyboardVisibility(view, viewTreeSnapshotStatus.getKeyboardVisible());
        boolean zBooleanValue = pairDetectKeyboardVisibility.component1().booleanValue();
        RRCustomEvent rRCustomEventComponent2 = pairDetectKeyboardVisibility.component2();
        viewTreeSnapshotStatus.setKeyboardVisible(zBooleanValue);
        if (rRCustomEventComponent2 != null) {
            arrayList.add(rRCustomEventComponent2);
        }
        if (!arrayList.isEmpty()) {
            RRUtilsKt.capture(arrayList, this.postHog);
        }
        viewTreeSnapshotStatus.setLastSnapshot(wireframe$default);
    }

    private final boolean isVisible(View view) {
        try {
            if (view.getWidth() <= 0 || view.getHeight() <= 0 || !view.isAttachedToWindow() || view.getWindowVisibility() != 0) {
                return false;
            }
            for (Object parent = view; parent instanceof View; parent = ((View) parent).getParent()) {
                float transitionAlpha = Build.VERSION.SDK_INT >= 29 ? ((View) parent).getTransitionAlpha() : 1.0f;
                if (((View) parent).getAlpha() > 0.0f && transitionAlpha > 0.0f && ((View) parent).getVisibility() == 0) {
                }
                return false;
            }
            return hasGlobalVisibleRect(view);
        } catch (Throwable th) {
            this.config.getLogger().log("Session Replay isVisible failed: " + th + '.');
            return true;
        }
    }

    private final boolean shouldMaskDrawable(Drawable drawable) {
        if ((drawable instanceof InsetDrawable) || (drawable instanceof ColorDrawable) || (drawable instanceof VectorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof LayerDrawable)) {
            return false;
        }
        if (!(drawable instanceof BitmapDrawable)) {
            return true;
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
        return PostHogAndroidUtilsKt.isValid(bitmap);
    }

    static /* synthetic */ Rect globalVisibleRect$default(PostHogReplayIntegration postHogReplayIntegration, View view, Point point, int i, Object obj) {
        if ((i & 1) != 0) {
            point = null;
        }
        return postHogReplayIntegration.globalVisibleRect(view, point);
    }

    private final Rect globalVisibleRect(View view, Point point) {
        if (!isViewStateStableForMatrixOperations(view)) {
            return null;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect, point);
        return rect;
    }

    private final boolean hasGlobalVisibleRect(View view) {
        if (isViewStateStableForMatrixOperations(view)) {
            return view.getGlobalVisibleRect(this.reusableRect, this.reusablePoint);
        }
        return false;
    }

    private final Rect getTextAreaGlobalVisibleRect(TextView textView) {
        if (!(textView instanceof EditText) && !(textView instanceof Button)) {
            return globalVisibleRect$default(this, textView, null, 1, null);
        }
        Rect rectGlobalVisibleRect$default = globalVisibleRect$default(this, textView, null, 1, null);
        if (rectGlobalVisibleRect$default == null) {
            return null;
        }
        int compoundPaddingLeft = rectGlobalVisibleRect$default.left + textView.getCompoundPaddingLeft();
        int compoundPaddingTop = rectGlobalVisibleRect$default.top + textView.getCompoundPaddingTop();
        int compoundPaddingRight = rectGlobalVisibleRect$default.right - textView.getCompoundPaddingRight();
        int compoundPaddingBottom = rectGlobalVisibleRect$default.bottom - textView.getCompoundPaddingBottom();
        return (compoundPaddingRight <= compoundPaddingLeft || compoundPaddingBottom <= compoundPaddingTop) ? rectGlobalVisibleRect$default : new Rect(compoundPaddingLeft, compoundPaddingTop, compoundPaddingRight, compoundPaddingBottom);
    }

    private final boolean isViewStateStableForMatrixOperations(View view) {
        View rootView;
        try {
            if (view.isAttachedToWindow() && ((view.isLaidOut() || PostHogSessionManager.INSTANCE.isReactNative()) && view.getWidth() > 0 && view.getHeight() > 0 && !view.isInLayout() && !view.hasTransientState() && !isAnimationRunning(view) && !isComputingLayout(view) && (rootView = view.getRootView()) != null)) {
                if (rootView.isAttachedToWindow()) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            this.config.getLogger().log("Session Replay view state check failed: " + th + '.');
            return false;
        }
    }

    private final boolean isAnimationRunning(View view) {
        Animation animation = view.getAnimation();
        if (animation == null || !animation.hasStarted()) {
            return false;
        }
        Animation animation2 = view.getAnimation();
        return animation2 == null || !animation2.hasEnded();
    }

    private final boolean isComputingLayout(View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        return viewGroup != null && viewGroup.isInLayout();
    }

    static /* synthetic */ boolean isTextInputSensitive$default(PostHogReplayIntegration postHogReplayIntegration, View view, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return postHogReplayIntegration.isTextInputSensitive(view, z);
    }

    private final boolean isTextInputSensitive(View view, boolean z) {
        if (z || isUnmasked(view)) {
            return false;
        }
        return isNoCapture(view, this.config.getSessionReplayConfig().getMaskAllTextInputs());
    }

    static /* synthetic */ boolean isAnyInputSensitive$default(PostHogReplayIntegration postHogReplayIntegration, View view, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return postHogReplayIntegration.isAnyInputSensitive(view, z);
    }

    private final boolean isAnyInputSensitive(View view, boolean z) {
        if (z || isUnmasked(view)) {
            return false;
        }
        return isNoCapture(view, this.config.getSessionReplayConfig().getMaskAllTextInputs()) || this.config.getSessionReplayConfig().getMaskAllImages();
    }

    static /* synthetic */ boolean shouldMaskTextView$default(PostHogReplayIntegration postHogReplayIntegration, TextView textView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return postHogReplayIntegration.shouldMaskTextView(textView, z);
    }

    private final boolean shouldMaskTextView(TextView textView, boolean z) {
        return isTextInputSensitive(textView, z) || this.passwordInputTypes.contains(Integer.valueOf(textView.getInputType() - 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean findMaskableWidgets$default(PostHogReplayIntegration postHogReplayIntegration, View view, List list, Set set, int i, Object obj) {
        if ((i & 4) != 0) {
            set = new LinkedHashSet();
        }
        return postHogReplayIntegration.findMaskableWidgets(view, list, set);
    }

    private final boolean findMaskableWidgets(View view, List<Rect> maskableWidgets, Set<Integer> visitedViews) {
        Rect rectGlobalVisibleRect$default;
        Rect rectGlobalVisibleRect$default2;
        Rect rectGlobalVisibleRect$default3;
        Rect textAreaGlobalVisibleRect;
        int iIdentityHashCode = System.identityHashCode(view);
        if (visitedViews.contains(Integer.valueOf(iIdentityHashCode))) {
            return true;
        }
        visitedViews.add(Integer.valueOf(iIdentityHashCode));
        if (isComposeView(view)) {
            findMaskableComposeWidgets(view, maskableWidgets);
        } else {
            if (!isUnmasked(view)) {
                if (isNoCapture$default(this, view, false, 1, null)) {
                    Rect rectGlobalVisibleRect$default4 = globalVisibleRect$default(this, view, null, 1, null);
                    if (rectGlobalVisibleRect$default4 != null) {
                        maskableWidgets.add(rectGlobalVisibleRect$default4);
                    }
                } else if (view instanceof TextView) {
                    TextView textView = (TextView) view;
                    CharSequence text = textView.getText();
                    String string = text != null ? text.toString() : null;
                    boolean zShouldMaskTextView$default = (string == null || string.length() == 0) ? false : shouldMaskTextView$default(this, textView, false, 1, null);
                    CharSequence hint = textView.getHint();
                    String string2 = hint != null ? hint.toString() : null;
                    if (!zShouldMaskTextView$default) {
                        String str = string2;
                        if (!(str == null || str.length() == 0)) {
                            zShouldMaskTextView$default = shouldMaskTextView$default(this, textView, false, 1, null);
                        }
                    }
                    if (zShouldMaskTextView$default && (textAreaGlobalVisibleRect = getTextAreaGlobalVisibleRect(textView)) != null) {
                        maskableWidgets.add(textAreaGlobalVisibleRect);
                    }
                } else if (view instanceof Spinner) {
                    if (shouldMaskSpinner$default(this, (Spinner) view, false, 1, null) && (rectGlobalVisibleRect$default3 = globalVisibleRect$default(this, view, null, 1, null)) != null) {
                        maskableWidgets.add(rectGlobalVisibleRect$default3);
                    }
                } else if (view instanceof ImageView) {
                    if (shouldMaskImage$default(this, (ImageView) view, false, 1, null) && (rectGlobalVisibleRect$default2 = globalVisibleRect$default(this, view, null, 1, null)) != null) {
                        maskableWidgets.add(rectGlobalVisibleRect$default2);
                    }
                } else if (view instanceof WebView) {
                    if (isAnyInputSensitive$default(this, view, false, 1, null) && (rectGlobalVisibleRect$default = globalVisibleRect$default(this, view, null, 1, null)) != null) {
                        maskableWidgets.add(rectGlobalVisibleRect$default);
                    }
                } else if ((view instanceof ViewGroup) && ((ViewGroup) view).getChildCount() > 0) {
                }
            }
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    if (this.isOnDrawnCalled && !this.isOnlyAnimationRedraw) {
                        this.config.getLogger().log("Session Replay screenshot discarded due to screen changes.");
                        return false;
                    }
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt != null && isVisible(childAt) && !findMaskableWidgets(childAt, maskableWidgets, visitedViews)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private final void findMaskableComposeWidgets(final View view, final List<Rect> maskableWidgets) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.mainHandler.getHandler().post(new Runnable() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                PostHogReplayIntegration.findMaskableComposeWidgets$lambda$38(view, this, countDownLatch, maskableWidgets);
            }
        });
        try {
            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            this.config.getLogger().log("Session Replay findMaskableComposeWidgets failed: " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void findMaskableComposeWidgets$lambda$38(View view, PostHogReplayIntegration postHogReplayIntegration, CountDownLatch countDownLatch, List list) {
        SemanticsOwner semanticsOwner;
        try {
            RootForTest rootForTest = view instanceof RootForTest ? (RootForTest) view : null;
            if (rootForTest != null && (semanticsOwner = rootForTest.getSemanticsOwner()) != null) {
                for (SemanticsNode semanticsNode : SemanticsOwnerKt.getAllSemanticsNodes(semanticsOwner, true, true)) {
                    boolean zContains = semanticsNode.getConfig().contains(SemanticsProperties.INSTANCE.getText());
                    boolean zContains2 = semanticsNode.getConfig().contains(SemanticsProperties.INSTANCE.getEditableText());
                    boolean zContains3 = semanticsNode.getConfig().contains(SemanticsProperties.INSTANCE.getPassword());
                    boolean zContains4 = semanticsNode.getConfig().contains(SemanticsProperties.INSTANCE.getContentDescription());
                    boolean zHasActiveModifier = postHogReplayIntegration.hasActiveModifier(semanticsNode, PostHogMaskModifier.INSTANCE.getPostHogReplayMask$posthog_android_release());
                    if (!postHogReplayIntegration.hasActiveModifier(semanticsNode, PostHogMaskModifier.INSTANCE.getPostHogReplayUnmask$posthog_android_release())) {
                        if (zHasActiveModifier) {
                            list.add(postHogReplayIntegration.toRect(semanticsNode.getBoundsInWindow()));
                        } else {
                            if ((!zContains && !zContains2) || (!postHogReplayIntegration.config.getSessionReplayConfig().getMaskAllTextInputs() && !zContains3)) {
                                if (zContains4 && postHogReplayIntegration.config.getSessionReplayConfig().getMaskAllImages()) {
                                    list.add(postHogReplayIntegration.toRect(semanticsNode.getBoundsInWindow()));
                                }
                            }
                            list.add(postHogReplayIntegration.toRect(semanticsNode.getBoundsInWindow()));
                        }
                    }
                }
                return;
            }
            postHogReplayIntegration.config.getLogger().log("View is not a RootForTest: " + view);
        } catch (Throwable th) {
            try {
                postHogReplayIntegration.config.getLogger().log("Session Replay findMaskableComposeWidgets (main thread) failed: " + th);
            } finally {
                countDownLatch.countDown();
            }
        }
    }

    private final Rect toRect(androidx.compose.ui.geometry.Rect rect) {
        return new Rect((int) rect.getLeft(), (int) rect.getTop(), (int) rect.getRight(), (int) rect.getBottom());
    }

    private final boolean hasActiveModifier(SemanticsNode semanticsNode, SemanticsPropertyKey<Boolean> semanticsPropertyKey) {
        while (semanticsNode != null) {
            if (semanticsNode.getConfig().contains(semanticsPropertyKey) && ((Boolean) semanticsNode.getConfig().get(semanticsPropertyKey)).booleanValue()) {
                return true;
            }
            semanticsNode = semanticsNode.getParent();
        }
        return false;
    }

    private final boolean isComposeView(View view) {
        if (isComposeAvailable()) {
            String name = view.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.contains$default((CharSequence) name, (CharSequence) ANDROID_COMPOSE_VIEW, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isComposeAvailable() {
        return ((Boolean) this.isComposeAvailable.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isComposeAvailable_delegate$lambda$39(PostHogReplayIntegration postHogReplayIntegration) {
        try {
            Class.forName(ANDROID_COMPOSE_VIEW_CLASS_NAME);
            return true;
        } catch (Throwable th) {
            postHogReplayIntegration.config.getLogger().log("Compose not available: " + th + '.');
            return false;
        }
    }

    private final RRWireframe toScreenshotWireframe(View view, Window window) {
        final View view2;
        int i;
        String str;
        String str2;
        boolean z;
        String strWebpBase64$default;
        if (!isVisible(view)) {
            return null;
        }
        int iIdentityHashCode = System.identityHashCode(view);
        int[] iArr = new int[2];
        if (isViewStateStableForMatrixOperations(view)) {
            view2 = view;
            view2.getLocationOnScreen(iArr);
        } else {
            view2 = view;
            iArr[0] = 0;
            iArr[1] = 0;
        }
        int iDensityValue = PostHogAndroidUtilsKt.densityValue(iArr[0], getScreenDensity());
        int iDensityValue2 = PostHogAndroidUtilsKt.densityValue(iArr[1], getScreenDensity());
        int iDensityValue3 = PostHogAndroidUtilsKt.densityValue(view2.getWidth(), getScreenDensity());
        int iDensityValue4 = PostHogAndroidUtilsKt.densityValue(view2.getHeight(), getScreenDensity());
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        Handler handlerEnsurePixelCopyHandler = ensurePixelCopyHandler();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        try {
            this.isOnDrawnCalled = false;
            this.isOnlyAnimationRedraw = false;
            PixelCopy.request(window, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda5
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i2) {
                    PostHogReplayIntegration.toScreenshotWireframe$lambda$41(this.f$0, booleanRef, view2, bitmapCreateBitmap, booleanRef2, countDownLatch, i2);
                }
            }, handlerEnsurePixelCopyHandler);
            i = 1;
        } catch (Throwable th) {
            this.config.getLogger().log("Session Replay PixelCopy failed: " + th + '.');
            booleanRef.element = false;
            i = 1;
            booleanRef2.element = true;
            countDownLatch.countDown();
        }
        try {
            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
            if (booleanRef.element) {
                str = null;
                z = false;
                try {
                    strWebpBase64$default = PostHogAndroidUtilsKt.webpBase64$default(bitmapCreateBitmap, 0, i, null);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        this.config.getLogger().log("Session Replay PixelCopy timed out: " + th + '.');
                        str2 = str;
                    } finally {
                        boolean z2 = false;
                        this.isOnDrawnCalled = z2;
                        this.isOnlyAnimationRedraw = z2;
                        if (booleanRef2.element && !bitmapCreateBitmap.isRecycled()) {
                            bitmapCreateBitmap.recycle();
                        }
                    }
                }
            } else {
                z = false;
                strWebpBase64$default = null;
            }
            this.isOnDrawnCalled = z;
            this.isOnlyAnimationRedraw = z;
            if (booleanRef2.element && !bitmapCreateBitmap.isRecycled()) {
                bitmapCreateBitmap.recycle();
            }
            str2 = strWebpBase64$default;
        } catch (Throwable th3) {
            th = th3;
            str = null;
        }
        return new RRWireframe(iIdentityHashCode, iDensityValue, iDensityValue2, iDensityValue3, iDensityValue4, null, "screenshot", null, null, null, null, str2, new RRStyle(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null), null, null, null, null, null, 255904, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toScreenshotWireframe$lambda$41(PostHogReplayIntegration postHogReplayIntegration, Ref.BooleanRef booleanRef, View view, Bitmap bitmap, Ref.BooleanRef booleanRef2, CountDownLatch countDownLatch, int i) {
        try {
            if (i != 0) {
                postHogReplayIntegration.config.getLogger().log("Session Replay PixelCopy failed: " + i + '.');
                booleanRef.element = false;
            } else if (!postHogReplayIntegration.isOnDrawnCalled || postHogReplayIntegration.isOnlyAnimationRedraw) {
                ArrayList<Rect> arrayList = new ArrayList();
                if (findMaskableWidgets$default(postHogReplayIntegration, view, arrayList, null, 4, null)) {
                    if (!PostHogAndroidUtilsKt.isValid(bitmap)) {
                        postHogReplayIntegration.config.getLogger().log("Session Replay Bitmap is invalid.");
                        booleanRef.element = false;
                    } else {
                        try {
                            Canvas canvas = new Canvas(bitmap);
                            for (Rect rect : arrayList) {
                                if (postHogReplayIntegration.isOnDrawnCalled && !postHogReplayIntegration.isOnlyAnimationRedraw) {
                                    postHogReplayIntegration.config.getLogger().log("Session Replay screenshot discarded due to screen changes.");
                                    booleanRef.element = false;
                                } else {
                                    canvas.drawRoundRect(new RectF(rect), 10.0f, 10.0f, postHogReplayIntegration.paint);
                                }
                            }
                        } catch (Throwable th) {
                            postHogReplayIntegration.config.getLogger().log("Session Replay Canvas creation failed: " + th + '.');
                            booleanRef.element = false;
                        }
                    }
                } else {
                    postHogReplayIntegration.config.getLogger().log("Session Replay screenshot discarded due to screen changes.");
                    booleanRef.element = false;
                }
            } else {
                postHogReplayIntegration.config.getLogger().log("Session Replay screenshot discarded due to screen changes.");
                booleanRef.element = false;
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    static /* synthetic */ boolean shouldMaskImage$default(PostHogReplayIntegration postHogReplayIntegration, ImageView imageView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return postHogReplayIntegration.shouldMaskImage(imageView, z);
    }

    private final boolean shouldMaskImage(ImageView imageView, boolean z) {
        Drawable drawable;
        if (!z) {
            ImageView imageView2 = imageView;
            if (!isUnmasked(imageView2) && isNoCapture(imageView2, this.config.getSessionReplayConfig().getMaskAllImages()) && (drawable = imageView.getDrawable()) != null && shouldMaskDrawable(drawable)) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean shouldMaskSpinner$default(PostHogReplayIntegration postHogReplayIntegration, Spinner spinner, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return postHogReplayIntegration.shouldMaskSpinner(spinner, z);
    }

    private final boolean shouldMaskSpinner(Spinner spinner, boolean z) {
        return isTextInputSensitive(spinner, z);
    }

    static /* synthetic */ RRWireframe toWireframe$default(PostHogReplayIntegration postHogReplayIntegration, View view, Integer num, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return postHogReplayIntegration.toWireframe(view, num, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0203 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0214  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final RRWireframe toWireframe(View view, Integer num, boolean z) {
        RRStyle rRStyle;
        String str;
        String str2;
        Object objValueOf;
        String str3;
        Boolean boolValueOf;
        String str4;
        String str5;
        Ref.ObjectRef objectRef;
        String strBase64$default;
        Integer numValueOf;
        String str6;
        String str7;
        RRWireframe wireframe;
        String str8;
        Drawable drawable;
        String string;
        String strMask;
        String str9;
        int gravity;
        String str10;
        TextView textView;
        int i;
        int i2;
        String str11;
        boolean z2;
        if (!isVisible(view)) {
            return null;
        }
        boolean z3 = true;
        boolean z4 = z || isUnmasked(view);
        int iIdentityHashCode = System.identityHashCode(view);
        char c = 2;
        int[] iArr = new int[2];
        if (isViewStateStableForMatrixOperations(view)) {
            view.getLocationOnScreen(iArr);
        } else {
            iArr[0] = 0;
            iArr[1] = 0;
        }
        int iDensityValue = PostHogAndroidUtilsKt.densityValue(iArr[0], getScreenDensity());
        int iDensityValue2 = PostHogAndroidUtilsKt.densityValue(iArr[1], getScreenDensity());
        int iDensityValue3 = PostHogAndroidUtilsKt.densityValue(view.getWidth(), getScreenDensity());
        int iDensityValue4 = PostHogAndroidUtilsKt.densityValue(view.getHeight(), getScreenDensity());
        String str12 = view.getId() == 16908335 ? "status_bar" : null;
        if (view.getId() == 16908336) {
            str12 = "navigation_bar";
        }
        String str13 = str12;
        RRStyle rRStyle2 = new RRStyle(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
        Drawable background = view.getBackground();
        if (background == null) {
            rRStyle = rRStyle2;
        } else {
            String rGBColor = toRGBColor(background);
            if (rGBColor != null) {
                rRStyle2.setBackgroundColor(rGBColor);
                rRStyle = rRStyle2;
            } else {
                rRStyle = rRStyle2;
                rRStyle.setBackgroundImage(base64$default(this, background, view.getWidth(), view.getHeight(), false, 4, null));
            }
        }
        String str14 = "input";
        if (view instanceof TextView) {
            TextView textView2 = (TextView) view;
            CharSequence text = textView2.getText();
            String string2 = text != null ? text.toString() : null;
            String str15 = string2;
            if (str15 == null || str15.length() == 0) {
                string2 = null;
            } else if (shouldMaskTextView(textView2, z4)) {
                string2 = mask(string2);
            }
            CharSequence hint = textView2.getHint();
            String string3 = hint != null ? hint.toString() : null;
            String str16 = string2;
            if ((str16 == null || str16.length() == 0) && (str9 = string3) != null && str9.length() != 0) {
                string2 = !shouldMaskTextView(textView2, z4) ? string3 : mask(string3);
            }
            rRStyle.setColor(toRGBColor(textView2.getCurrentTextColor()));
            if ((view instanceof Button) && !(view instanceof CompoundButton)) {
                rRStyle.setBorderWidth(1);
                rRStyle.setBorderColor("#000000");
                objValueOf = string2;
                str3 = "button";
                str = "input";
                str2 = null;
            } else {
                str2 = string2;
                str = "text";
                objValueOf = null;
                str3 = null;
            }
            Typeface typeface = textView2.getTypeface();
            if (typeface != null) {
                if (Intrinsics.areEqual(typeface, Typeface.DEFAULT)) {
                    rRStyle.setFontFamily("sans-serif");
                } else if (Intrinsics.areEqual(typeface, Typeface.DEFAULT_BOLD)) {
                    rRStyle.setFontFamily("sans-serif-bold");
                } else if (Intrinsics.areEqual(typeface, Typeface.MONOSPACE)) {
                    rRStyle.setFontFamily("monospace");
                } else if (Intrinsics.areEqual(typeface, Typeface.SERIF)) {
                    rRStyle.setFontFamily("serif");
                }
            }
            rRStyle.setFontSize(Integer.valueOf(PostHogAndroidUtilsKt.densityValue((int) textView2.getTextSize(), getScreenDensity())));
            String str17 = "right";
            String str18 = "center";
            switch (textView2.getTextAlignment()) {
                case 1:
                    int gravity2 = textView2.getGravity() & 7;
                    if (gravity2 == 1) {
                        str17 = "center";
                        rRStyle.setHorizontalAlign(str17);
                        gravity = textView2.getGravity() & 112;
                        if (gravity == 16 || gravity == 17) {
                            str10 = "center";
                            rRStyle.setVerticalAlign(str10);
                        } else {
                            if (gravity == 48) {
                                str10 = "top";
                            } else if (gravity == 80) {
                                str10 = ViewProps.BOTTOM;
                            }
                            rRStyle.setVerticalAlign(str10);
                        }
                        break;
                    } else if (gravity2 == 3) {
                        str17 = "left";
                        rRStyle.setHorizontalAlign(str17);
                        gravity = textView2.getGravity() & 112;
                        if (gravity == 16) {
                            str10 = "center";
                            rRStyle.setVerticalAlign(str10);
                            break;
                        }
                    } else {
                        if (gravity2 != 5) {
                            if (gravity2 != 17) {
                                if (gravity2 == 8388611 || gravity2 != 8388613) {
                                }
                            }
                        }
                        rRStyle.setHorizontalAlign(str17);
                        gravity = textView2.getGravity() & 112;
                        if (gravity == 16) {
                        }
                    }
                    break;
                case 2:
                case 5:
                    rRStyle.setVerticalAlign("center");
                    rRStyle.setHorizontalAlign("left");
                    break;
                case 3:
                case 6:
                    rRStyle.setVerticalAlign("center");
                    rRStyle.setHorizontalAlign("right");
                    break;
                case 4:
                    rRStyle.setVerticalAlign("center");
                    rRStyle.setHorizontalAlign("center");
                    break;
                default:
                    rRStyle.setVerticalAlign("center");
                    rRStyle.setHorizontalAlign("left");
                    break;
            }
            Drawable[] compoundDrawables = textView2.getCompoundDrawables();
            Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
            Drawable[] drawableArr = compoundDrawables;
            int length = drawableArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                int i5 = i4 + 1;
                Drawable drawable2 = drawableArr[i3];
                if (drawable2 != null) {
                    i = length;
                    i2 = i3;
                    textView = textView2;
                    int i6 = i4;
                    str11 = str18;
                    z2 = z3;
                    String strBase64$default2 = base64$default(this, drawable2, textView2.getWidth(), textView2.getHeight(), false, 4, null);
                    if (i6 == 0) {
                        rRStyle.setIconLeft(strBase64$default2);
                    } else if (i6 == 2) {
                        rRStyle.setIconRight(strBase64$default2);
                    }
                } else {
                    textView = textView2;
                    i = length;
                    i2 = i3;
                    str11 = str18;
                    z2 = z3;
                }
                i3 = i2 + 1;
                i4 = i5;
                length = i;
                z3 = z2;
                textView2 = textView;
                str18 = str11;
            }
            TextView textView3 = textView2;
            String str19 = str18;
            if (!Intrinsics.areEqual(rRStyle.getVerticalAlign(), str19)) {
                rRStyle.setPaddingTop(Integer.valueOf(PostHogAndroidUtilsKt.densityValue(textView3.getTotalPaddingTop(), getScreenDensity())));
                rRStyle.setPaddingBottom(Integer.valueOf(PostHogAndroidUtilsKt.densityValue(textView3.getTotalPaddingBottom(), getScreenDensity())));
            }
            if (!Intrinsics.areEqual(rRStyle.getHorizontalAlign(), str19)) {
                rRStyle.setPaddingLeft(Integer.valueOf(PostHogAndroidUtilsKt.densityValue(textView3.getTotalPaddingLeft(), getScreenDensity())));
                rRStyle.setPaddingRight(Integer.valueOf(PostHogAndroidUtilsKt.densityValue(textView3.getTotalPaddingRight(), getScreenDensity())));
            }
        } else {
            str = str13;
            str2 = null;
            objValueOf = null;
            str3 = null;
        }
        if (view instanceof CheckBox) {
            boolValueOf = Boolean.valueOf(((CheckBox) view).isChecked());
            str3 = "checkbox";
            str4 = str2;
            str = "input";
            str2 = null;
        } else {
            boolValueOf = null;
            str4 = null;
        }
        if (view instanceof RadioGroup) {
            str = "radio_group";
        }
        if (view instanceof RadioButton) {
            boolValueOf = Boolean.valueOf(((RadioButton) view).isChecked());
            str3 = "radio";
            str5 = str2;
            str = "input";
            str2 = null;
        } else {
            str5 = str4;
        }
        Boolean boolValueOf2 = boolValueOf;
        if (view instanceof EditText) {
            str3 = "text_area";
            objValueOf = str2;
            str = "input";
            str2 = null;
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (view instanceof Spinner) {
            Spinner spinner = (Spinner) view;
            boolean zShouldMaskSpinner = shouldMaskSpinner(spinner, z4);
            Object selectedItem = spinner.getSelectedItem();
            if (selectedItem != null) {
                if (!zShouldMaskSpinner) {
                    strMask = selectedItem.toString();
                } else {
                    strMask = mask(selectedItem.toString());
                }
                objValueOf = strMask;
            }
            SpinnerAdapter adapter = spinner.getAdapter();
            if (adapter != null) {
                ArrayList arrayList = new ArrayList();
                int count = adapter.getCount();
                int i7 = 0;
                while (i7 < count) {
                    Object item = adapter.getItem(i7);
                    char c2 = c;
                    if (item != null && (string = item.toString()) != null) {
                        if (zShouldMaskSpinner) {
                            string = mask(string);
                        }
                        arrayList.add(string);
                    }
                    i7++;
                    c = c2;
                }
                ArrayList arrayList2 = arrayList;
                boolean zIsEmpty = arrayList2.isEmpty();
                T t = arrayList2;
                if (zIsEmpty) {
                    t = 0;
                }
                objectRef2.element = t;
            }
            str3 = "select";
            str = "input";
        }
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            str = "image";
            if (shouldMaskImage(imageView, z4) || (drawable = imageView.getDrawable()) == null) {
                objectRef = objectRef2;
                strBase64$default = null;
            } else {
                objectRef = objectRef2;
                strBase64$default = base64$default(this, drawable, imageView.getWidth(), imageView.getHeight(), false, 4, null);
            }
        } else {
            objectRef = objectRef2;
            strBase64$default = null;
        }
        if (view instanceof ProgressBar) {
            ProgressBar progressBar = (ProgressBar) view;
            if (progressBar.isIndeterminate()) {
                str8 = "circular";
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(progressBar.getMax());
                objValueOf = Integer.valueOf(progressBar.getProgress());
                str8 = "horizontal";
            }
            rRStyle.setBar(str8);
            str3 = "progress";
            str = "input";
        } else {
            numValueOf = null;
        }
        if (view instanceof RatingBar) {
            rRStyle.setBar("rating");
            RatingBar ratingBar = (RatingBar) view;
            numValueOf = Integer.valueOf(ratingBar.getMax() / 2);
            objValueOf = Float.valueOf(ratingBar.getRating());
        }
        Integer num2 = numValueOf;
        if (view instanceof Switch) {
            boolValueOf2 = Boolean.valueOf(((Switch) view).isChecked());
            str6 = "toggle";
            str7 = str2;
            str2 = null;
        } else {
            str6 = str3;
            str14 = str;
            str7 = str5;
        }
        Boolean bool = boolValueOf2;
        if (view instanceof WebView) {
            str14 = "web_view";
        }
        ArrayList arrayList3 = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                int childCount = viewGroup.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = viewGroup.getChildAt(i8);
                    if (childAt != null && (wireframe = toWireframe(childAt, Integer.valueOf(iIdentityHashCode), z4)) != null) {
                        arrayList3.add(wireframe);
                    }
                }
            }
        }
        ArrayList arrayList4 = arrayList3;
        return new RRWireframe(iIdentityHashCode, iDensityValue, iDensityValue2, iDensityValue3, iDensityValue4, arrayList4.isEmpty() ? null : arrayList4, str14, str6, str2, str7, objValueOf, strBase64$default, rRStyle, Boolean.valueOf(!view.isEnabled()), bool, (List) objectRef.element, num, num2);
    }

    private final Bitmap runDrawableConverter(Drawable drawable) {
        PostHogDrawableConverter drawableConverter = this.config.getSessionReplayConfig().getDrawableConverter();
        if (drawableConverter != null) {
            return drawableConverter.convert(drawable);
        }
        return null;
    }

    private final String toRGBColor(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return toRGBColor(((ColorDrawable) drawable).getColor());
        }
        if (drawable instanceof RippleDrawable) {
            try {
                Drawable firstDrawable = getFirstDrawable((LayerDrawable) drawable);
                if (firstDrawable != null) {
                    return toRGBColor(firstDrawable);
                }
                return null;
            } catch (Throwable unused) {
            }
        } else {
            if (drawable instanceof InsetDrawable) {
                Drawable drawable2 = ((InsetDrawable) drawable).getDrawable();
                if (drawable2 != null) {
                    return toRGBColor(drawable2);
                }
                return null;
            }
            if (drawable instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                int[] colors = gradientDrawable.getColors();
                if (colors != null) {
                    if (!(colors.length == 0)) {
                        int i = colors[0];
                        return toRGBColor(Color.rgb(Color.red(i), Color.green(i), Color.blue(i)));
                    }
                }
                ColorStateList color = gradientDrawable.getColor();
                if (color != null && color.getDefaultColor() != -1) {
                    return toRGBColor(color.getDefaultColor());
                }
            }
        }
        return null;
    }

    static /* synthetic */ String base64$default(PostHogReplayIntegration postHogReplayIntegration, Drawable drawable, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = false;
        }
        return postHogReplayIntegration.base64(drawable, i, i2, z);
    }

    private final String base64(Drawable drawable, int i, int i2, boolean z) {
        int i3;
        int i4;
        Drawable drawable2;
        Bitmap bitmapRunDrawableConverter = runDrawableConverter(drawable);
        if (bitmapRunDrawableConverter != null) {
            return PostHogAndroidUtilsKt.webpBase64$default(bitmapRunDrawableConverter, 0, 1, null);
        }
        if (!z && (drawable = copy(drawable)) == null) {
            return null;
        }
        try {
            if (drawable instanceof BitmapDrawable) {
                try {
                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                    Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
                    return PostHogAndroidUtilsKt.webpBase64$default(bitmap, 0, 1, null);
                } catch (Throwable unused) {
                }
            } else if (drawable instanceof LayerDrawable) {
                Drawable firstDrawable = getFirstDrawable((LayerDrawable) drawable);
                if (firstDrawable != null) {
                    return base64$default(this, firstDrawable, i, i2, false, 4, null);
                }
            } else {
                i4 = i;
                i3 = i2;
                if ((drawable instanceof InsetDrawable) && (drawable2 = ((InsetDrawable) drawable).getDrawable()) != null) {
                    return base64$default(this, drawable2, i4, i3, false, 4, null);
                }
                Bitmap bitmap2 = toBitmap(drawable, i4, i3);
                String strWebpBase64$default = PostHogAndroidUtilsKt.webpBase64$default(bitmap2, 0, 1, null);
                bitmap2.recycle();
                return strWebpBase64$default;
            }
            Bitmap bitmap22 = toBitmap(drawable, i4, i3);
            String strWebpBase64$default2 = PostHogAndroidUtilsKt.webpBase64$default(bitmap22, 0, 1, null);
            bitmap22.recycle();
            return strWebpBase64$default2;
        } catch (Throwable unused2) {
            return null;
        }
        i4 = i;
        i3 = i2;
    }

    private final Drawable getFirstDrawable(LayerDrawable layerDrawable) {
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        for (int i = 0; i < numberOfLayers; i++) {
            Drawable drawable = layerDrawable.getDrawable(i);
            if (drawable != null) {
                return drawable;
            }
        }
        return null;
    }

    private final String toRGBColor(int i) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(i & ViewCompat.MEASURED_SIZE_MASK)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final List<RRWireframe> flattenChildren(List<RRWireframe> list) {
        ArrayList arrayList = new ArrayList();
        for (RRWireframe rRWireframe : list) {
            arrayList.add(rRWireframe);
            List<RRWireframe> childWireframes = rRWireframe.getChildWireframes();
            if (childWireframes != null) {
                arrayList.addAll(flattenChildren(childWireframes));
            }
        }
        return arrayList;
    }

    private final Triple<List<RRWireframe>, List<RRWireframe>, List<RRWireframe>> findAddedAndRemovedItems(List<RRWireframe> oldItems, List<RRWireframe> newItems) {
        RRWireframe rRWireframeCopy$default;
        RRWireframe rRWireframe;
        List<RRWireframe> list = oldItems;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(Integer.valueOf(((RRWireframe) obj).getId()), obj);
        }
        List<RRWireframe> list2 = newItems;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj2 : list2) {
            linkedHashMap2.put(Integer.valueOf(((RRWireframe) obj2).getId()), obj2);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((RRWireframe) it.next()).getId()));
        }
        HashSet hashSet = new HashSet(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((RRWireframe) it2.next()).getId()));
        }
        HashSet hashSet2 = new HashSet(arrayList2);
        HashSet hashSet3 = hashSet;
        Set setMinus = SetsKt.minus((Set) hashSet2, (Iterable) hashSet3);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            if (setMinus.contains(Integer.valueOf(((RRWireframe) obj3).getId()))) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = arrayList3;
        HashSet hashSet4 = hashSet2;
        Set setMinus2 = SetsKt.minus((Set) hashSet, (Iterable) hashSet4);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : list) {
            if (setMinus2.contains(Integer.valueOf(((RRWireframe) obj4).getId()))) {
                arrayList5.add(obj4);
            }
        }
        ArrayList arrayList6 = arrayList5;
        ArrayList arrayList7 = new ArrayList();
        for (Integer num : CollectionsKt.intersect(hashSet3, hashSet4)) {
            RRWireframe rRWireframe2 = (RRWireframe) linkedHashMap.get(num);
            if (rRWireframe2 != null && (rRWireframeCopy$default = RRWireframe.copy$default(rRWireframe2, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 262111, null)) != null && (rRWireframe = (RRWireframe) linkedHashMap2.get(num)) != null && !Intrinsics.areEqual(rRWireframeCopy$default, RRWireframe.copy$default(rRWireframe, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 262111, null))) {
                arrayList7.add(rRWireframe);
            }
        }
        return new Triple<>(arrayList4, arrayList6, arrayList7);
    }

    private final Bitmap toBitmap(Drawable drawable, int i, int i2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getDisplayMetrics(), i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0, PorterDuff.Mode.MULTIPLY);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private final float getRawXCompat(MotionEvent motionEvent, int i) {
        if (i < 0 || i >= motionEvent.getPointerCount()) {
            return motionEvent.getRawX();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return motionEvent.getRawX(i);
        }
        return motionEvent.getRawX();
    }

    private final float getRawYCompat(MotionEvent motionEvent, int i) {
        if (i < 0 || i >= motionEvent.getPointerCount()) {
            return motionEvent.getRawY();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return motionEvent.getRawY(i);
        }
        return motionEvent.getRawY();
    }

    static /* synthetic */ boolean isNoCapture$default(PostHogReplayIntegration postHogReplayIntegration, View view, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return postHogReplayIntegration.isNoCapture(view, z);
    }

    private final boolean isNoCapture(View view, boolean z) {
        CharSequence contentDescription;
        String string;
        if (!z) {
            Object tag = view.getTag();
            String str = tag instanceof String ? (String) tag : null;
            if ((str == null || !StringsKt.contains((CharSequence) str, (CharSequence) PH_NO_CAPTURE_LABEL, true)) && ((contentDescription = view.getContentDescription()) == null || (string = contentDescription.toString()) == null || !StringsKt.contains((CharSequence) string, (CharSequence) PH_NO_CAPTURE_LABEL, true))) {
                return false;
            }
        }
        return true;
    }

    private final boolean isUnmasked(View view) {
        CharSequence contentDescription;
        String string;
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        return (str != null && StringsKt.contains((CharSequence) str, (CharSequence) PH_NO_MASK_LABEL, true)) || !((contentDescription = view.getContentDescription()) == null || (string = contentDescription.toString()) == null || !StringsKt.contains((CharSequence) string, (CharSequence) PH_NO_MASK_LABEL, true));
    }

    private final Drawable copy(Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            return constantState.newDrawable();
        }
        return null;
    }

    private final String mask(String str) {
        return StringsKt.repeat("*", str.length());
    }

    private final boolean isSupported() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @Override // com.posthog.internal.replay.PostHogSessionReplayHandler
    public void start(boolean resumeCurrent) {
        UUID sessionId;
        String string = null;
        string = null;
        if (shouldWaitForEventTriggers()) {
            PostHogRemoteConfig remoteConfigHolder = this.config.getRemoteConfigHolder();
            this.config.getLogger().log("[Session Replay] Event triggers configured. Integration will not start until any of these events are captured: " + (remoteConfigHolder != null ? remoteConfigHolder.getEventTriggers() : null));
            return;
        }
        PostHogInterface postHogInterface = this.postHog;
        if (postHogInterface != null && (sessionId = postHogInterface.getSessionId()) != null) {
            string = sessionId.toString();
        }
        resetSessionStateIfNeeded(string, !resumeCurrent);
        this.isSessionReplayActive = true;
        if (resumeCurrent) {
            return;
        }
        this.mainHandler.getHandler().post(new Runnable() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                PostHogReplayIntegration.start$lambda$67(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$67(PostHogReplayIntegration postHogReplayIntegration) {
        Set<View> setKeySet = postHogReplayIntegration.decorViews.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            ((View) it.next()).postInvalidate();
        }
    }

    private final void clearSnapshotStates() {
        Set<Map.Entry<View, ViewTreeSnapshotStatus>> setEntrySet = this.decorViews.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            resetViewSnapshotStates((ViewTreeSnapshotStatus) value);
        }
    }

    @Override // com.posthog.internal.replay.PostHogSessionReplayHandler
    public void stop() {
        this.isSessionReplayActive = false;
        this.isOnDrawnCalled = false;
        this.isOnlyAnimationRedraw = false;
    }

    @Override // com.posthog.internal.replay.PostHogSessionReplayHandler
    /* JADX INFO: renamed from: isActive, reason: from getter */
    public boolean getIsSessionReplayActive() {
        return this.isSessionReplayActive;
    }

    @Override // com.posthog.internal.replay.PostHogSessionReplayHandler
    public void onEvent(String event, Map<String, ? extends Object> properties) {
        UUID sessionId;
        String string;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        PostHogInterface postHogInterface = this.postHog;
        if (postHogInterface == null || (sessionId = postHogInterface.getSessionId()) == null || (string = sessionId.toString()) == null) {
            return;
        }
        PostHogRemoteConfig remoteConfigHolder = this.config.getRemoteConfigHolder();
        Set<String> eventTriggers = remoteConfigHolder != null ? remoteConfigHolder.getEventTriggers() : null;
        Set<String> set = eventTriggers;
        if (set == null || set.isEmpty()) {
            return;
        }
        synchronized (this.eventTriggersLock) {
            str = this.triggerActivatedSessionId;
        }
        if (!Intrinsics.areEqual(str, string) && eventTriggers.contains(event)) {
            synchronized (this.eventTriggersLock) {
                this.triggerActivatedSessionId = string;
                Unit unit = Unit.INSTANCE;
            }
            this.config.getLogger().log("[Session Replay] Event trigger matched: " + event + ". Starting replay for session " + string + '.');
            start(true);
        }
    }

    @Override // com.posthog.internal.replay.PostHogSessionReplayHandler
    public void onSessionIdChanged() {
        String str;
        if (this.postHog == null) {
            return;
        }
        UUID uuidPeekSessionId = PostHogSessionManager.INSTANCE.peekSessionId();
        final String string = uuidPeekSessionId != null ? uuidPeekSessionId.toString() : null;
        resetSessionStateIfNeeded$default(this, string, false, 2, null);
        final PostHogRemoteConfig remoteConfigHolder = this.config.getRemoteConfigHolder();
        Set<String> eventTriggers = remoteConfigHolder != null ? remoteConfigHolder.getEventTriggers() : null;
        synchronized (this.eventTriggersLock) {
            str = this.triggerActivatedSessionId;
        }
        Set<String> set = eventTriggers;
        if (set != null && !set.isEmpty() && !Intrinsics.areEqual(str, string)) {
            if (this.isSessionReplayActive) {
                this.config.getLogger().log("[Session Replay] Session changed. Stopping until trigger is matched.");
                stop();
                return;
            }
            return;
        }
        if (string == null) {
            if (this.isSessionReplayActive) {
                this.config.getLogger().log("[Session Replay] Session cleared. Stopping recording.");
                this.mainHandler.getHandler().post(new Runnable() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.stop();
                    }
                });
                return;
            }
            return;
        }
        this.config.getLogger().log("[Session Replay] Session changed. Re-initializing recording for new session.");
        this.mainHandler.getHandler().post(new Runnable() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                PostHogReplayIntegration.onSessionIdChanged$lambda$73(this.f$0, remoteConfigHolder, string);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSessionIdChanged$lambda$73(PostHogReplayIntegration postHogReplayIntegration, PostHogRemoteConfig postHogRemoteConfig, String str) {
        if (!postHogReplayIntegration.config.getSessionReplay()) {
            if (postHogReplayIntegration.isSessionReplayActive) {
                postHogReplayIntegration.stop();
            }
        } else if (postHogRemoteConfig == null || !postHogRemoteConfig.getSessionReplayFlagActive()) {
            if (postHogReplayIntegration.isSessionReplayActive) {
                postHogReplayIntegration.stop();
            }
        } else if (!postHogRemoteConfig.makeSamplingDecision(str)) {
            if (postHogReplayIntegration.isSessionReplayActive) {
                postHogReplayIntegration.stop();
            }
        } else {
            if (postHogReplayIntegration.isSessionReplayActive) {
                postHogReplayIntegration.stop();
            }
            postHogReplayIntegration.start(false);
        }
    }

    private final boolean shouldWaitForEventTriggers() {
        UUID sessionId;
        String string;
        String str;
        PostHogInterface postHogInterface = this.postHog;
        if (postHogInterface != null && (sessionId = postHogInterface.getSessionId()) != null && (string = sessionId.toString()) != null) {
            PostHogRemoteConfig remoteConfigHolder = this.config.getRemoteConfigHolder();
            Set<String> eventTriggers = remoteConfigHolder != null ? remoteConfigHolder.getEventTriggers() : null;
            if (eventTriggers != null && !eventTriggers.isEmpty()) {
                synchronized (this.eventTriggersLock) {
                    str = this.triggerActivatedSessionId;
                }
                return !Intrinsics.areEqual(str, string);
            }
        }
        return false;
    }

    static /* synthetic */ void resetSessionStateIfNeeded$default(PostHogReplayIntegration postHogReplayIntegration, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        postHogReplayIntegration.resetSessionStateIfNeeded(str, z);
    }

    private final void resetSessionStateIfNeeded(String currentSessionId, boolean force) {
        if (force || !Intrinsics.areEqual(this.replaySessionId, currentSessionId)) {
            this.replaySessionId = currentSessionId;
            clearSnapshotStates();
            resetBufferingState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isBuffering() {
        synchronized (this.bufferingLock) {
            Long l = this.cachedMinimumDurationMs;
            if (l != null && l.longValue() > 0) {
                return !this.hasPassedMinimumDuration;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onReplayBufferSnapshot(PostHogReplayQueue replayQueue) {
        Long l;
        synchronized (this.bufferingLock) {
            l = this.cachedMinimumDurationMs;
        }
        if (l != null) {
            if (l.longValue() > 0) {
                Long bufferDurationMs$posthog_android_release = replayQueue.getBufferDurationMs$posthog_android_release();
                if ((bufferDurationMs$posthog_android_release != null ? bufferDurationMs$posthog_android_release.longValue() : 0L) >= l.longValue()) {
                    this.config.getLogger().log("[Session Replay] Minimum duration met. Migrating " + replayQueue.getBufferDepth$posthog_android_release() + " buffered events to replay queue.");
                    synchronized (this.bufferingLock) {
                        this.hasPassedMinimumDuration = true;
                        Unit unit = Unit.INSTANCE;
                    }
                    migrateBufferToQueueOnBackgroundThread(replayQueue);
                    return;
                }
                return;
            }
        }
        synchronized (this.bufferingLock) {
            this.hasPassedMinimumDuration = true;
            Unit unit2 = Unit.INSTANCE;
        }
        migrateBufferToQueueOnBackgroundThread(replayQueue);
    }

    private final void migrateBufferToQueueOnBackgroundThread(final PostHogReplayQueue replayQueue) {
        try {
            getExecutor().submit(new Runnable() { // from class: com.posthog.android.replay.PostHogReplayIntegration$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    PostHogReplayIntegration.migrateBufferToQueueOnBackgroundThread$lambda$79(replayQueue, this);
                }
            });
        } catch (Throwable th) {
            this.config.getLogger().log("Session Replay scheduling migrateBufferToQueue failed: " + th + '.');
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void migrateBufferToQueueOnBackgroundThread$lambda$79(PostHogReplayQueue postHogReplayQueue, PostHogReplayIntegration postHogReplayIntegration) {
        try {
            postHogReplayQueue.migrateBufferToQueue$posthog_android_release();
        } catch (Throwable th) {
            postHogReplayIntegration.config.getLogger().log("Session Replay migrateBufferToQueue failed: " + th + '.');
        }
    }

    @Override // com.posthog.PostHogIntegration
    public void onRemoteConfig() {
        updateCachedMinimumDuration();
    }

    private final void updateCachedMinimumDuration() {
        PostHogRemoteConfig remoteConfigHolder = this.config.getRemoteConfigHolder();
        Long sessionRecordingMinimumDurationMs = remoteConfigHolder != null ? remoteConfigHolder.getSessionRecordingMinimumDurationMs() : null;
        synchronized (this.bufferingLock) {
            this.cachedMinimumDurationMs = sessionRecordingMinimumDurationMs;
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void resetBufferingState() {
        synchronized (this.bufferingLock) {
            this.hasPassedMinimumDuration = false;
            Unit unit = Unit.INSTANCE;
        }
        PostHogReplayQueue postHogReplayQueue = this.replayQueue;
        if (postHogReplayQueue != null) {
            postHogReplayQueue.clearBuffer$posthog_android_release();
        }
    }
}

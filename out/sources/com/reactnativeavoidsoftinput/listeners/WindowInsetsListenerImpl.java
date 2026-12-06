package com.reactnativeavoidsoftinput.listeners;

import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.facebook.react.uimanager.DisplayMetricsHolder;
import com.facebook.react.uimanager.PixelUtil;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: WindowInsetsListenerImpl.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002J\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002J\u0018\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0012\u0010\u001b\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/reactnativeavoidsoftinput/listeners/WindowInsetsListenerImpl;", "Lcom/reactnativeavoidsoftinput/listeners/WindowInsetsListener;", "<init>", "()V", "debounceShowJob", "Lkotlinx/coroutines/Job;", "debounceHideJob", "debounceHeightChangeJob", "softInputListener", "Lcom/reactnativeavoidsoftinput/listeners/SoftInputListener;", "previousHeight", "", "previousScreenHeight", "persistedFrom", "Ljava/lang/Integer;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "minSoftInputHeightToDetect", "onShow", "", "from", "to", "onHide", "onHeightChange", "onApplyWindowInsetsListener", "view", "Landroid/view/View;", "setSoftInputListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "registerWindowInsetsListener", "unregisterWindowInsetsListener", "Companion", "react-native-avoid-softinput_reactnative81Release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WindowInsetsListenerImpl implements WindowInsetsListener {
    private static final long DEBOUNCE_DELAY_IN_MS = 250;
    private Job debounceHeightChangeJob;
    private Job debounceHideJob;
    private Job debounceShowJob;
    private Integer persistedFrom;
    private int previousHeight;
    private SoftInputListener softInputListener;
    private int previousScreenHeight = DisplayMetricsHolder.getScreenDisplayMetrics().heightPixels;
    private final CoroutineScope coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault());
    private final int minSoftInputHeightToDetect = (int) PixelUtil.toPixelFromDIP(60.0f);

    private final void onShow(int from, int to) {
        Job job = this.debounceShowJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.debounceHideJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.debounceShowJob = BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new C52141(from, to, null), 3, null);
    }

    /* JADX INFO: renamed from: com.reactnativeavoidsoftinput.listeners.WindowInsetsListenerImpl$onShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WindowInsetsListenerImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.reactnativeavoidsoftinput.listeners.WindowInsetsListenerImpl$onShow$1", f = "WindowInsetsListenerImpl.kt", i = {}, l = {33}, m = "invokeSuspend", n = {}, s = {})
    static final class C52141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $from;
        final /* synthetic */ int $to;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C52141(int i, int i2, Continuation<? super C52141> continuation) {
            super(2, continuation);
            this.$from = i;
            this.$to = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WindowInsetsListenerImpl.this.new C52141(this.$from, this.$to, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C52141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(WindowInsetsListenerImpl.DEBOUNCE_DELAY_IN_MS, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SoftInputListener softInputListener = WindowInsetsListenerImpl.this.softInputListener;
            if (softInputListener != null) {
                softInputListener.onSoftInputShown(this.$from, this.$to);
            }
            WindowInsetsListenerImpl.this.debounceShowJob = null;
            return Unit.INSTANCE;
        }
    }

    private final void onHide(int from, int to) {
        Job job = this.debounceHideJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.debounceShowJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.debounceHideJob = BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new C52131(from, to, null), 3, null);
    }

    /* JADX INFO: renamed from: com.reactnativeavoidsoftinput.listeners.WindowInsetsListenerImpl$onHide$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WindowInsetsListenerImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.reactnativeavoidsoftinput.listeners.WindowInsetsListenerImpl$onHide$1", f = "WindowInsetsListenerImpl.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
    static final class C52131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $from;
        final /* synthetic */ int $to;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C52131(int i, int i2, Continuation<? super C52131> continuation) {
            super(2, continuation);
            this.$from = i;
            this.$to = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WindowInsetsListenerImpl.this.new C52131(this.$from, this.$to, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C52131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(WindowInsetsListenerImpl.DEBOUNCE_DELAY_IN_MS, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SoftInputListener softInputListener = WindowInsetsListenerImpl.this.softInputListener;
            if (softInputListener != null) {
                softInputListener.onSoftInputHidden(this.$from, this.$to);
            }
            WindowInsetsListenerImpl.this.debounceHideJob = null;
            return Unit.INSTANCE;
        }
    }

    private final void onHeightChange(int from, int to) {
        Job job = this.debounceHeightChangeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.debounceHeightChangeJob = BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(from, to, null), 3, null);
    }

    /* JADX INFO: renamed from: com.reactnativeavoidsoftinput.listeners.WindowInsetsListenerImpl$onHeightChange$1, reason: invalid class name */
    /* JADX INFO: compiled from: WindowInsetsListenerImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.reactnativeavoidsoftinput.listeners.WindowInsetsListenerImpl$onHeightChange$1", f = "WindowInsetsListenerImpl.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $from;
        final /* synthetic */ int $to;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$from = i;
            this.$to = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WindowInsetsListenerImpl.this.new AnonymousClass1(this.$from, this.$to, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(WindowInsetsListenerImpl.DEBOUNCE_DELAY_IN_MS, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            int i2 = DisplayMetricsHolder.getScreenDisplayMetrics().heightPixels;
            SoftInputListener softInputListener = WindowInsetsListenerImpl.this.softInputListener;
            if (softInputListener != null) {
                softInputListener.onSoftInputHeightChange(this.$from, this.$to, i2 != WindowInsetsListenerImpl.this.previousScreenHeight);
            }
            WindowInsetsListenerImpl.this.previousScreenHeight = i2;
            WindowInsetsListenerImpl.this.persistedFrom = null;
            WindowInsetsListenerImpl.this.previousHeight = this.$to;
            WindowInsetsListenerImpl.this.debounceHeightChangeJob = null;
            return Unit.INSTANCE;
        }
    }

    private final void onApplyWindowInsetsListener(View view) {
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(view);
        if (rootWindowInsets == null) {
            return;
        }
        Insets insets = rootWindowInsets.getInsets(WindowInsetsCompat.Type.ime());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        Insets insets2 = rootWindowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        if (this.persistedFrom == null) {
            this.persistedFrom = Integer.valueOf(this.previousHeight);
        }
        int iMax = Math.max(insets.bottom - insets2.bottom, 0);
        Integer num = this.persistedFrom;
        onHeightChange(num != null ? num.intValue() : this.previousHeight, iMax);
        int i = this.previousHeight;
        if (i != iMax && iMax > this.minSoftInputHeightToDetect) {
            onShow(i, iMax);
            return;
        }
        if (i != 0 && iMax <= this.minSoftInputHeightToDetect) {
            onHide(i, 0);
            return;
        }
        Job job = this.debounceHideJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.reactnativeavoidsoftinput.listeners.WindowInsetsListener
    public void setSoftInputListener(SoftInputListener listener) {
        this.softInputListener = listener;
    }

    @Override // com.reactnativeavoidsoftinput.listeners.WindowInsetsListener
    public void registerWindowInsetsListener(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.reactnativeavoidsoftinput.listeners.WindowInsetsListenerImpl$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return WindowInsetsListenerImpl.registerWindowInsetsListener$lambda$0(this.f$0, view2, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat registerWindowInsetsListener$lambda$0(WindowInsetsListenerImpl windowInsetsListenerImpl, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        windowInsetsListenerImpl.onApplyWindowInsetsListener(v);
        return insets;
    }

    @Override // com.reactnativeavoidsoftinput.listeners.WindowInsetsListener
    public void unregisterWindowInsetsListener(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewCompat.setOnApplyWindowInsetsListener(view, null);
    }
}

package com.inmobi.media;

import android.content.Context;
import android.media.AudioManager;
import com.inmobi.media.core.config.models.AdConfig;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes13.dex */
public final class r {
    public static AudioManager b;
    public static C4623l c;
    public static Job f;
    public static Function1 i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f6670a = new r();
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static final AtomicReference e = new AtomicReference(null);
    public static final CoroutineScope g = AbstractC4664ma.e;
    public static final CopyOnWriteArraySet h = new CopyOnWriteArraySet();

    public static final Unit a(long j, C4458f3 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i2 = it.f6425a;
        if (i2 != 101) {
            if (i2 == 102) {
                Job job = f;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                f = null;
            }
        } else if (f == null && d.get()) {
            f = AbstractC4487g4.a(g, 0L, j, new C4738p(null));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #0 {all -> 0x002a, blocks: (B:2:0x0000, B:4:0x000d, B:6:0x0011, B:14:0x0023, B:9:0x0018, B:11:0x001c), top: B:21:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b() {
        try {
            Y5.f6284a.getClass();
            if (Y5.y()) {
                AudioManager audioManager = b;
                if (audioManager == null || !audioManager.isStreamMute(3)) {
                    if (!AbstractC4674mk.g) {
                        return false;
                    }
                }
            } else {
                AudioManager audioManager2 = b;
                if (audioManager2 == null || audioManager2.getStreamVolume(3) != 0) {
                }
            }
            return true;
        } catch (Throwable unused) {
            return AbstractC4674mk.g;
        }
    }

    public static void a(final long j) {
        Function1 function1 = new Function1() { // from class: com.inmobi.media.r$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return r.a(j, (C4458f3) obj);
            }
        };
        i = function1;
        ((C4974xd) AbstractC4674mk.f.getValue()).a(new int[]{102, 101}, function1);
    }

    public static void a(final Y9 y9) {
        final Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            if (y9 != null) {
                ((Z9) y9).b("AdAudioTracker", "Context is null. Cannot start audio volume tracking");
            }
            a((Float) null);
            return;
        }
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        final long muteChangeInterval = ((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getMraid3().getMuteChangeInterval();
        Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(AbstractC4544i4.a(new Function0() { // from class: com.inmobi.media.r$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return r.a(y9, context, muteChangeInterval);
            }
        }));
        if (thM15027exceptionOrNullimpl != null) {
            if (y9 != null) {
                ((Z9) y9).b("AdAudioTracker", "Error starting audio volume tracking - " + thM15027exceptionOrNullimpl.getMessage());
            }
            a((Float) null);
        }
    }

    public static final Object a(Y9 y9, Context context, long j) {
        if (d.compareAndSet(false, true)) {
            return BuildersKt__Builders_commonKt.launch$default(g, null, null, new C4766q(y9, context, j, null), 3, null);
        }
        if (y9 == null) {
            return null;
        }
        ((Z9) y9).c("AdAudioTracker", "Audio volume tracking is already started");
        return Unit.INSTANCE;
    }

    public static void a(final Context context, Y9 y9) {
        Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(AbstractC4544i4.a(new Function0() { // from class: com.inmobi.media.r$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return r.a(context);
            }
        }));
        if (thM15027exceptionOrNullimpl == null || y9 == null) {
            return;
        }
        ((Z9) y9).b("AdAudioTracker", "Error cleaning up audio volume tracker - " + thM15027exceptionOrNullimpl.getMessage());
    }

    public static final Unit a(final Context context) {
        final C4623l c4623l = c;
        if (c4623l != null) {
            AbstractC4544i4.a(new Function0() { // from class: com.inmobi.media.r$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return r.a(context, c4623l);
                }
            });
            c = null;
        }
        Job job = f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Function1 function1 = i;
        if (function1 != null) {
            ((C4974xd) AbstractC4674mk.f.getValue()).a(function1);
        }
        i = null;
        f = null;
        return Unit.INSTANCE;
    }

    public static final Unit a(Context context, C4623l c4623l) {
        context.unregisterReceiver(c4623l);
        return Unit.INSTANCE;
    }

    public final synchronized float a() {
        try {
            boolean zB = b();
            AudioManager audioManager = b;
            int streamVolume = audioManager != null ? audioManager.getStreamVolume(3) : 0;
            AudioManager audioManager2 = b;
            int streamMaxVolume = audioManager2 != null ? audioManager2.getStreamMaxVolume(3) : 0;
            if (zB) {
                return 0.0f;
            }
            if (streamVolume < 0) {
                return 0.0f;
            }
            if (streamVolume > streamMaxVolume) {
                return 1.0f;
            }
            if (streamMaxVolume == 0) {
                return 0.0f;
            }
            return streamVolume / streamMaxVolume;
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public static void a(Float f2) {
        if (Intrinsics.areEqual((Float) e.getAndSet(f2), f2)) {
            return;
        }
        Iterator it = h.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC4594k interfaceC4594k = (InterfaceC4594k) ((WeakReference) it.next()).get();
            if (interfaceC4594k != null) {
                ((C4701nj) interfaceC4594k).a(f2 != null ? Float.valueOf(AbstractC4487g4.a(f2.floatValue() * 100.0f)) : null);
            }
        }
    }
}

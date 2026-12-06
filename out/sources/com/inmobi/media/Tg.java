package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.squareup.picasso.Picasso;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes13.dex */
public final class Tg implements Application.ActivityLifecycleCallbacks {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Activity activity, ContinuationImpl continuationImpl) {
        Rg rg;
        Mutex mutex;
        WeakReference weakReference;
        if (continuationImpl instanceof Rg) {
            rg = (Rg) continuationImpl;
            int i = rg.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                rg.e = i - Integer.MIN_VALUE;
            } else {
                rg = new Rg(this, continuationImpl);
            }
        }
        Object obj = rg.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = rg.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = Ug.b;
            rg.f6141a = activity;
            rg.b = mutex;
            rg.e = 1;
            if (mutex.lock(null, rg) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = rg.b;
            Activity activity2 = rg.f6141a;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            activity = activity2;
        }
        try {
            if (Ug.f6208a != null) {
                int size = Ug.c.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        weakReference = null;
                        break;
                    }
                    ArrayList arrayList = Ug.c;
                    if (Intrinsics.areEqual((Context) ((WeakReference) arrayList.get(i3)).get(), activity)) {
                        weakReference = (WeakReference) arrayList.get(i3);
                        break;
                    }
                    i3++;
                }
                if (weakReference != null) {
                    Boxing.boxBoolean(Ug.c.remove(weakReference));
                }
                ArrayList arrayList2 = Ug.c;
                CollectionsKt.removeAll((List) arrayList2, new Function1() { // from class: com.inmobi.media.Tg$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(Tg.a((WeakReference) obj2));
                    }
                });
                if (arrayList2.isEmpty()) {
                    a(activity);
                }
                Unit unit = Unit.INSTANCE;
            }
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new Sg(this, activity, null), 3, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public static final boolean a(WeakReference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.get() == null;
    }

    public final void a(Activity activity) {
        Picasso picasso = Ug.f6208a;
        Intrinsics.checkNotNullExpressionValue("Ug", "access$getTAG$p(...)");
        String str = "Picasso instance " + Ug.f6208a + " shutdown";
        activity.getApplication().unregisterActivityLifecycleCallbacks(this);
        Picasso picasso2 = Ug.f6208a;
        if (picasso2 != null) {
            picasso2.shutdown();
        }
        Ug.f6208a = null;
    }
}

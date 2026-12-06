package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsSession;
import androidx.core.content.ContextCompat;
import com.facebook.react.uimanager.ViewProps;
import com.inmobi.ads.R;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.r3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4798r3 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6673a;
    public final C4685n3 b;
    public final Yb c;
    public final String d;
    public final F5 e;
    public final Context f;
    public final WeakReference g;
    public final Application h;
    public final G5 i;
    public boolean j;
    public final WeakReference k;
    public final WeakReference l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f6674n;

    public C4798r3(String urlToLoad, C4685n3 c4685n3, Context context, C4758pj c4758pj, Ji redirectionValidator, Yb yb, String api) {
        Intrinsics.checkNotNullParameter(urlToLoad, "urlToLoad");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(redirectionValidator, "redirectionValidator");
        Intrinsics.checkNotNullParameter(api, "api");
        this.f6673a = urlToLoad;
        this.b = c4685n3;
        this.c = yb;
        this.d = api;
        F5 f5 = new F5();
        this.e = f5;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.f = applicationContext;
        boolean z = context instanceof Activity;
        Activity activity = z ? (Activity) context : null;
        this.g = activity != null ? new WeakReference(activity) : null;
        Activity activity2 = z ? (Activity) context : null;
        Application application = activity2 != null ? activity2.getApplication() : null;
        this.h = application;
        this.i = new G5(c4758pj, yb);
        this.k = new WeakReference(c4758pj);
        this.l = new WeakReference(redirectionValidator);
        Intrinsics.checkNotNullParameter(this, "connectionCallback");
        f5.c = this;
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this);
        }
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this);
        }
    }

    public final C4559ik a() {
        return new C4559ik(new C4713o3(this), new C4742p3(), new C4770q3(this));
    }

    public final void b() {
        Object objM15024constructorimpl;
        if (this.f6674n) {
            return;
        }
        this.f6674n = true;
        F5 f5 = this.e;
        Context context = this.f;
        f5.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        D5 d5 = f5.b;
        if (d5 != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                context.unbindService(d5);
                objM15024constructorimpl = Result.m15024constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
            Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
            Result.m15023boximpl(objM15024constructorimpl);
        }
        f5.f5861a = null;
        f5.d = null;
        f5.b = null;
        f5.c = null;
        Application application = this.h;
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this);
        }
        WeakReference weakReference = this.g;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.k.clear();
        this.l.clear();
    }

    public final Context c() {
        WeakReference weakReference = this.g;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        return (activity == null || activity.isFinishing() || activity.isDestroyed()) ? this.f : activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference weakReference = this.g;
        Activity activity2 = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity2 == null || Intrinsics.areEqual(activity2, activity)) {
            b();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.f6674n || !this.m) {
            return;
        }
        WeakReference weakReference = this.g;
        Activity activity2 = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity2 == null || Intrinsics.areEqual(activity2, activity)) {
            b();
        }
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

    public final void a(Uri uri) {
        CustomTabsIntent.Builder builder;
        CustomTabsSession customTabsSessionNewSession;
        Context contextC = c();
        C4685n3 c4685n3 = this.b;
        if (c4685n3 != null && (contextC instanceof Activity)) {
            try {
                builder = a(c4685n3);
            } catch (Error e) {
                String str = "Error while opening partial tab: " + e.getMessage();
                F5 f5 = this.e;
                CustomTabsSession customTabsSession = f5.d;
                if (customTabsSession == null) {
                    CustomTabsClient customTabsClient = f5.f5861a;
                    customTabsSessionNewSession = customTabsClient != null ? customTabsClient.newSession(new E5(f5)) : null;
                    f5.d = customTabsSessionNewSession;
                    customTabsSession = customTabsSessionNewSession;
                }
                builder = new CustomTabsIntent.Builder(customTabsSession);
                builder.setUrlBarHidingEnabled(true);
            }
        } else {
            F5 f52 = this.e;
            CustomTabsSession customTabsSession2 = f52.d;
            if (customTabsSession2 == null) {
                CustomTabsClient customTabsClient2 = f52.f5861a;
                customTabsSessionNewSession = customTabsClient2 != null ? customTabsClient2.newSession(new E5(f52)) : null;
                f52.d = customTabsSessionNewSession;
                customTabsSession2 = customTabsSessionNewSession;
            }
            builder = new CustomTabsIntent.Builder(customTabsSession2);
            builder.setUrlBarHidingEnabled(true);
        }
        CustomTabsIntent customTabsIntentBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(customTabsIntentBuild, "build(...)");
        C4758pj c4758pj = (C4758pj) this.k.get();
        Yb yb = this.c;
        Object obj = this.l.get();
        Intrinsics.checkNotNull(obj);
        C5.a(contextC, customTabsIntentBuild, uri, c4758pj, yb, (Ji) obj, this.d);
    }

    public final CustomTabsIntent.Builder a(C4685n3 c4685n3) {
        Bitmap bitmap;
        F5 f5 = this.e;
        CustomTabsSession customTabsSessionNewSession = f5.d;
        if (customTabsSessionNewSession == null) {
            CustomTabsClient customTabsClient = f5.f5861a;
            customTabsSessionNewSession = customTabsClient != null ? customTabsClient.newSession(new E5(f5)) : null;
            f5.d = customTabsSessionNewSession;
        }
        CustomTabsIntent.Builder closeButtonPosition = new CustomTabsIntent.Builder(customTabsSessionNewSession).setCloseButtonPosition(2);
        Intrinsics.checkNotNullExpressionValue(closeButtonPosition, "setCloseButtonPosition(...)");
        try {
            closeButtonPosition.setShareState(2);
            closeButtonPosition.setShowTitle(false);
            closeButtonPosition.setDownloadButtonEnabled(false);
            Intrinsics.checkNotNull(closeButtonPosition.setBookmarksButtonEnabled(false));
        } catch (Error e) {
            String str = "Error while setting custom tab intent properties: " + e.getMessage();
        }
        if (c4685n3.b) {
            Context context = this.f;
            int i = R.drawable.im_close_transparent;
            Intrinsics.checkNotNullParameter(context, "<this>");
            Drawable drawable = ContextCompat.getDrawable(context, i);
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable != null ? drawable.getIntrinsicWidth() : 24, drawable != null ? drawable.getIntrinsicHeight() : 24, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "Bitmap.createBitmap(width, height, config)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                if (drawable != null) {
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                }
                if (drawable != null) {
                    drawable.draw(canvas);
                }
                bitmap = bitmapCreateBitmap;
            }
            closeButtonPosition.setCloseButtonIcon(bitmap);
        }
        C4660m6 c4660m6H = AbstractC4601k6.h();
        Hg hgA = Ig.a(AbstractC4601k6.g());
        if (hgA != Hg.b && hgA != Hg.d) {
            closeButtonPosition.setInitialActivityHeightPx((int) (((int) (c4660m6H.b * c4685n3.f6588a)) * c4660m6H.c), 2);
        } else {
            int i2 = (int) (c4660m6H.f6569a * c4685n3.f6588a);
            closeButtonPosition.setInitialActivityWidthPx((int) (i2 * c4660m6H.c));
            closeButtonPosition.setActivitySideSheetBreakpointDp(i2);
        }
        closeButtonPosition.setUrlBarHidingEnabled(true);
        return closeButtonPosition;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(int i, int i2, int i3, int i4, int i5) {
        String str = "Custom Tabs layout: left=" + i + ", top=" + i2 + ", right=" + i3 + ", bottom=" + i4 + ", state=" + i5;
        C4758pj c4758pj = (C4758pj) this.k.get();
        if (c4758pj != null) {
            Y9 y9 = c4758pj.f6640a.i;
            if (y9 != null) {
                String str2 = Ej.j1;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                ((Z9) y9).a(str2, "onCCTLayout");
            }
            Ej ej = c4758pj.f6640a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", "customTabLayout");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("left", AbstractC4487g4.a(i));
            jSONObject2.put("top", AbstractC4487g4.a(i2));
            jSONObject2.put("right", AbstractC4487g4.a(i3));
            jSONObject2.put(ViewProps.BOTTOM, AbstractC4487g4.a(i4));
            jSONObject2.put("state", i5);
            Unit unit = Unit.INSTANCE;
            jSONObject.put("layout", jSONObject2);
            ej.b(jSONObject);
        }
    }
}

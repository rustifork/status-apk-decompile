package com.ironsource.adqualitysdk.sdk.i;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ףּ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1205 extends AbstractC0524 implements InterfaceC0662 {

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public C1214 f3680;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public boolean f3681;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public boolean f3682;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public boolean f3683;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public boolean f3684;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public Class f3685;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public C0929 f3686;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static final String f3679 = StringFog.decrypt("0lUz7QXx9UrSUg/lHfztVuE=\n", "kzZHhHOYgTM=\n");

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public static final String f3678 = StringFog.decrypt("WpZJkLOUnM1KllHMuYPdwl2IUd+2j4faSp1PkKmCmI14nXfWtZGd\n", "Ofkkvtrm86M=\n");

    public C1205(JSONObject jSONObject, C0633 c0633) {
        super(c0633);
        this.f3684 = false;
        this.f3683 = false;
        this.f3682 = false;
        this.f3681 = false;
        C1214 c1214 = new C1214(jSONObject);
        this.f1239 = c1214;
        this.f3680 = c1214;
        AbstractC5073n.m10816(new C1297(this));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static boolean m11285(C1205 c1205, Activity activity) {
        c1205.getClass();
        Class<?> cls = activity.getClass();
        Class cls2 = c1205.f3685;
        if (cls2 != null) {
            return c1205.f3680.f3723 ? cls2.equals(cls) : cls2.isAssignableFrom(cls);
        }
        return false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C1279 c1279 = new C1279(this, activity, bundle);
        if (this.f3680.f3722) {
            AbstractC5073n.m10815(c1279);
        } else {
            AbstractC5073n.m10817(c1279);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C1320 c1320 = new C1320(this, activity);
        if (this.f3680.f3722) {
            AbstractC5073n.m10815(c1320);
        } else {
            AbstractC5073n.m10817(c1320);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        AbstractC5073n.m10819(new C1235(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C1239 c1239 = new C1239(this, activity);
        if (this.f3680.f3722) {
            AbstractC5073n.m10815(c1239);
        } else {
            AbstractC5073n.m10817(c1239);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C1238 c1238 = new C1238(this, activity, bundle);
        if (this.f3680.f3722) {
            AbstractC5073n.m10815(c1238);
        } else {
            AbstractC5073n.m10817(c1238);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        AbstractC5073n.m10819(new C1251(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        C1226 c1226 = new C1226(this, activity);
        if (this.f3680.f3722) {
            AbstractC5073n.m10815(c1226);
        } else {
            AbstractC5073n.m10817(c1226);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0524
    /* JADX INFO: renamed from: ﾇ */
    public final void mo10812(Object obj, ArrayList arrayList) {
        Activity activity = (Activity) obj;
        C1214 c1214 = this.f3680;
        AbstractC5076o0.m10836(activity, WebView.class, c1214.f3724, c1214.f3725, false, false, null, c1214.f1349, arrayList);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0524
    /* JADX INFO: renamed from: ﾒ */
    public final InterfaceC0709 mo10813() {
        return this;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0524
    /* JADX INFO: renamed from: ﾇ */
    public final View mo10810(Object obj) {
        return ((Activity) obj).findViewById(R.id.content);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0662
    /* JADX INFO: renamed from: ﾇ */
    public final void mo10884(Activity activity) {
        AbstractC5073n.m10819(new C1295(this, activity));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0524
    /* JADX INFO: renamed from: ﾇ */
    public final M0 mo10811() {
        return new N0();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0662
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10885(Activity activity) {
        AbstractC5073n.m10819(new C1296(this, activity));
    }
}

package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class m1 extends AbstractC0524 implements k1, View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static final String f494 = StringFog.decrypt("ekNMEFjoPrtIXWMQf/4GtkFPUA==\n", "LSoidDefaNI=\n");

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public l1 f495;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final WeakHashMap f496;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public Class f497;

    public m1(JSONObject jSONObject) {
        super(null);
        this.f496 = new WeakHashMap();
        this.f495 = new l1();
        m10814(jSONObject);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        try {
            View viewM10808 = m10808(view, this.f497);
            if (viewM10808 != null) {
                if (!this.f496.containsKey(viewM10808)) {
                    this.f496.put(viewM10808, Boolean.TRUE);
                    m10917(new JSONObject(), (Object) viewM10808, Integer.toHexString(viewM10808.hashCode()));
                }
                view.removeOnLayoutChangeListener(this);
            }
        } catch (Throwable th) {
            AbstractC1303.m11318(f494, StringFog.decrypt("GavZWXbiFtF8tsV6ZbsQyiiaw1dqpRo=\n", "XNmrNgTCf78=\n"), th, false);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0524
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void mo10812(Object obj, ArrayList arrayList) {
        View view = (View) obj;
        l1 l1Var = this.f495;
        AbstractC5076o0.m10833(view, WebView.class, l1Var.f477, true, false, null, l1Var.f1349, arrayList);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0524
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final InterfaceC0709 mo10813() {
        return this;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10814(JSONObject jSONObject) {
        l1 l1Var = new l1(jSONObject);
        this.f1239 = l1Var;
        this.f495 = l1Var;
        try {
            this.f497 = Class.forName(l1Var.f478);
            C0896.m11050().m11052(this);
        } catch (ClassNotFoundException e) {
            AbstractC0522.m10902(f494, StringFog.decrypt("r3MhXHNrUeaZdTZdaCVar55uc1Z3LlP7mSE1QW4mHQ==\n", "6gFTMwFLPY8=\n") + l1Var.f478 + StringFog.decrypt("KwY=\n", "ESYFVGsurDc=\n") + e.getLocalizedMessage());
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0524
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final View mo10810(Object obj) {
        return (View) obj;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0524
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final M0 mo10811() {
        return new O0();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.k1
    /* JADX INFO: renamed from: ﾇ */
    public final void mo10795(View view) {
        View viewM10808 = m10808(view, this.f497);
        if (viewM10808 == null || this.f496.remove(viewM10808) == null) {
            return;
        }
        m10914(view);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.k1
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10796(View view) {
        View viewM10809;
        View viewM10808 = m10808(view, this.f497);
        if (viewM10808 != null) {
            if (this.f496.containsKey(viewM10808)) {
                return;
            }
            this.f496.put(viewM10808, Boolean.TRUE);
            m10917(new JSONObject(), (Object) viewM10808, Integer.toHexString(viewM10808.hashCode()));
            return;
        }
        if (TextUtils.isEmpty(this.f495.f476) || (viewM10809 = m10809(view, this.f495.f476)) == null) {
            return;
        }
        viewM10809.addOnLayoutChangeListener(this);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static View m10808(View view, Class cls) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (cls.isAssignableFrom(childAt.getClass())) {
                return childAt;
            }
            View viewM10808 = m10808(childAt, cls);
            if (viewM10808 != null) {
                return viewM10808;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static View m10809(View view, String str) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getClass().getName().startsWith(str)) {
                return childAt;
            }
            View viewM10809 = m10809(childAt, str);
            if (viewM10809 != null) {
                return viewM10809;
            }
        }
        return null;
    }
}

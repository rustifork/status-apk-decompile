package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.media.ads.network.common.model.InlineParams;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class Fk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yq f5874a;
    public final Y9 b;

    public Fk(yq wvFactory, Y9 y9) {
        Intrinsics.checkNotNullParameter(wvFactory, "wvFactory");
        this.f5874a = wvFactory;
        this.b = y9;
    }

    public final Ej a() {
        Ej ejA = a("default");
        if (ejA != null) {
            return ejA;
        }
        Y9 y9 = this.b;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
            ((Z9) y9).b("Fk", "AdRenderView is null, cannot initialize webview.");
        }
        return null;
    }

    public final void b(String sourceId, String targetId) throws JSONException {
        Object next;
        Integer numA;
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Y9 y9 = this.b;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
            ((Z9) y9).a("Fk", "showWebView " + this);
        }
        Ej ejA = a(sourceId);
        if (ejA == null) {
            return;
        }
        Ej ejA2 = a(targetId);
        if (ejA2 == null) {
            Lazy lazy = Vj.f6232a;
            JSONObject jSONObjectA = Ek.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA.put("errorCode", 304);
            ejA.b("showWebView", jSONObjectA);
            return;
        }
        if (Intrinsics.areEqual(targetId, "default")) {
            a(ejA, targetId, "showWebView");
            return;
        }
        if (!(ejA2 instanceof Mj)) {
            Lazy lazy2 = Vj.f6232a;
            JSONObject jSONObjectA2 = Ek.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA2.put("errorCode", 305);
            ejA.b("showWebView", jSONObjectA2);
            return;
        }
        Ej ejA3 = a();
        if (ejA3 != null && !ejA3.isAttachedToWindow()) {
            Lazy lazy3 = Vj.f6232a;
            JSONObject jSONObjectA3 = Ek.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA3.put("errorCode", 305);
            ejA.b("showWebView", jSONObjectA3);
            return;
        }
        Integer numA2 = ejA2.getWvStateMachine().a(5);
        if (numA2 != null) {
            int iIntValue = numA2.intValue();
            Lazy lazy4 = Vj.f6232a;
            JSONObject jSONObjectA4 = Ek.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA4.put("errorCode", iIntValue);
            ejA.b("showWebView", jSONObjectA4);
            return;
        }
        Iterator it = MapsKt.toMap(this.f5874a.b).values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Ej ej = (Ej) next;
            if (ej.getWvStateMachine().b == 105 && !Intrinsics.areEqual(ej, ejA2) && !Intrinsics.areEqual(ej.getRoute().b, "default")) {
                break;
            }
        }
        Ej ej2 = (Ej) next;
        if (ej2 != null && (numA = ej2.getWvStateMachine().a(7)) != null) {
            int iIntValue2 = numA.intValue();
            Lazy lazy5 = Vj.f6232a;
            JSONObject jSONObjectA5 = Ek.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA5.put("errorCode", iIntValue2);
            ejA.b("showWebView", jSONObjectA5);
        }
        Mj mj = (Mj) ejA2;
        if (mj.isAttachedToWindow()) {
            a(ejA2, ejA, targetId);
            return;
        }
        a(ejA, mj);
        a(ejA2);
        Tp viewableAd = mj.getViewableAd();
        Map<View, FriendlyObstructionPurpose> friendlyViews = ejA2.getFriendlyViews();
        if (friendlyViews == null) {
            friendlyViews = new HashMap<>();
        }
        viewableAd.a(friendlyViews);
    }

    public final Ej a(String id) {
        yq yqVar = this.f5874a;
        yqVar.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Ej ej = (Ej) yqVar.b.get(id);
        if (ej != null) {
            return ej;
        }
        Y9 y9 = this.b;
        if (y9 == null) {
            return null;
        }
        Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
        ((Z9) y9).b("Fk", "View with ID: " + id + " not found.");
        return null;
    }

    public final void a(Ej ej, Mj mj) {
        Y9 y9 = this.b;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
            ((Z9) y9).a("Fk", "setUpLayoutForAd " + this);
        }
        Ej ejA = a();
        Context containerContext = ejA != null ? ejA.getContainerContext() : null;
        if (containerContext == null) {
            Y9 y92 = this.b;
            if (y92 != null) {
                Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
                ((Z9) y92).b("Fk", "Context is null, cannot initialize webview.");
            }
            containerContext = null;
        }
        if (containerContext == null) {
            return;
        }
        if (!(containerContext instanceof InMobiAdActivity)) {
            Y9 y93 = this.b;
            if (y93 != null) {
                Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
                ((Z9) y93).b("Fk", "Context is not an instance of InMobiAdActivity.");
            }
            a(ej, mj.getRoute().b, "loadWebView");
            return;
        }
        mj.setFullScreenActivityContext((Activity) containerContext);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(10);
        Y9 y94 = this.b;
        if (y94 != null) {
            Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
            ((Z9) y94).a("Fk", "target View's Viewable ad - " + mj.getViewableAd());
        }
        View viewC = mj.getViewableAd().c();
        ViewGroup viewGroup = (ViewGroup) ((InMobiAdActivity) containerContext).findViewById(65534);
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RelativeLayout relativeLayout = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        if ((viewC != null ? viewC.getParent() : null) != null) {
            ViewParent parent = viewC.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(viewC);
            }
        }
        relativeLayout.addView(viewC, layoutParams2);
        viewGroup.addView(relativeLayout, layoutParams);
        mj.a(relativeLayout);
        Y9 y95 = this.b;
        if (y95 != null) {
            Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
            ((Z9) y95).a("Fk", "Target View added - the inflatedView is - " + viewC);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.inmobi.media.Tp] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View, com.inmobi.media.Ej] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public final void a(Ej ej) {
        ?? viewableAd;
        Y9 y9 = this.b;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
            ((Z9) y9).a("Fk", "Add renderViewSibling as friendlyView for omsdkTracking  " + this);
        }
        ViewParent parent = ej.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            ej = viewGroup;
        }
        Ej ejA = a();
        if (ejA == null || (viewableAd = ejA.getViewableAd()) == 0) {
            return;
        }
        viewableAd.a(ej, FriendlyObstructionPurpose.OTHER);
    }

    public final void a(String sourceId, String targetId, String html) throws JSONException {
        Context context;
        Ej ejA;
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Intrinsics.checkNotNullParameter(html, "html");
        Y9 y9 = this.b;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
            ((Z9) y9).a("Fk", "loadWebView " + this);
        }
        Ej ejA2 = a();
        Context containerContext = ejA2 != null ? ejA2.getContainerContext() : null;
        if (containerContext == null) {
            Y9 y92 = this.b;
            if (y92 != null) {
                Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
                ((Z9) y92).b("Fk", "Context is null, cannot initialize webview.");
            }
            context = null;
        } else {
            context = containerContext;
        }
        if (context == null || (ejA = a(sourceId)) == null) {
            return;
        }
        if (Intrinsics.areEqual(targetId, "default")) {
            a(ejA, targetId, "loadWebView");
            return;
        }
        Ej ejA3 = a();
        if (ejA3 == null) {
            ejA.b("loadWebView", Vj.a(targetId, 304));
            return;
        }
        Ej ejA4 = a(targetId);
        if (ejA4 != null) {
            int i = ejA4.getWvStateMachine().b;
            Lazy lazy = Vj.f6232a;
            JSONObject jSONObjectA = Ek.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA.put("errorCode", i);
            ejA.b("loadWebView", jSONObjectA);
            return;
        }
        Mj mjA = a(ejA3, targetId, this, ejA, context, SystemClock.elapsedRealtime());
        if (mjA != null) {
            mjA.i(html);
        }
    }

    public static final Mj a(Ej ej, String str, Fk fk, Ej ej2, Context context, long j) {
        String str2;
        C4739p0 c4739p0A;
        C4739p0 c4739p0;
        Ij ij;
        C4739p0 adMetaData = ej.getAdMetaData();
        if (adMetaData != null) {
            Ij ij2 = ej.getAdMetaData().s;
            if (ij2 != null) {
                C4961x0 placement = ij2.f5943a;
                String markupType = ij2.b;
                String impressionId = ij2.c;
                String telemetryMetadataBlob = ij2.d;
                int i = ij2.e;
                String creativeType = ij2.f;
                String creativeId = ij2.g;
                boolean z = ij2.h;
                int i2 = ij2.i;
                C4824s1 c4824s1 = ij2.j;
                Nj nj = ij2.k;
                InlineParams inlineParams = ij2.m;
                Intrinsics.checkNotNullParameter(placement, "placement");
                Intrinsics.checkNotNullParameter(markupType, "markupType");
                Intrinsics.checkNotNullParameter(impressionId, "impressionId");
                Intrinsics.checkNotNullParameter(telemetryMetadataBlob, "telemetryMetadataBlob");
                Intrinsics.checkNotNullParameter(creativeType, "creativeType");
                Intrinsics.checkNotNullParameter(creativeId, "creativeId");
                c4739p0 = adMetaData;
                str2 = str;
                ij = new Ij(placement, markupType, impressionId, telemetryMetadataBlob, i, creativeType, creativeId, z, i2, c4824s1, nj, str2, inlineParams);
            } else {
                str2 = str;
                c4739p0 = adMetaData;
                ij = null;
            }
            c4739p0A = C4739p0.a(c4739p0, ij, 3665663);
        } else {
            str2 = str;
            c4739p0A = null;
        }
        if (c4739p0A == null) {
            Y9 y9 = fk.b;
            if (y9 != null) {
                Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
                ((Z9) y9).b("Fk", "AdMetaData is null, cannot initialize webview.");
            }
            return null;
        }
        Ej ejA = fk.f5874a.a(new C4475fk(ej2.getRoute().b, str2), context, (short) 1, c4739p0A, ej.getAdConfig());
        Mj mj = ejA instanceof Mj ? (Mj) ejA : null;
        if (mj == null) {
            Y9 y92 = fk.b;
            if (y92 != null) {
                Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
                ((Z9) y92).b("Fk", "Failed to create Sibling WebView with ID: " + str2);
            }
            ej2.b("loadWebView", Vj.a(str2, 313));
            return null;
        }
        Integer numA = mj.getWvStateMachine().a(1);
        if (numA != null) {
            ej2.b("loadWebView", Vj.a(str2, numA.intValue()));
        }
        mj.b0();
        Oj renderViewTelemetry = mj.getRenderViewTelemetry();
        if (renderViewTelemetry != null) {
            renderViewTelemetry.b = j;
        }
        return mj;
    }

    public final void a(String sourceId, String targetId) throws JSONException {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Ej ejA = a(sourceId);
        if (ejA == null) {
            return;
        }
        Ej ejA2 = a(targetId);
        if (ejA2 == null) {
            Lazy lazy = Vj.f6232a;
            JSONObject jSONObjectA = Ek.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA.put("errorCode", 304);
            ejA.b("destroyWebView", jSONObjectA);
            return;
        }
        if (Intrinsics.areEqual(targetId, "default")) {
            a(ejA, targetId, "destroyWebView");
            return;
        }
        Integer numA = ejA2.getWvStateMachine().a(8);
        if (numA != null) {
            int iIntValue = numA.intValue();
            Lazy lazy2 = Vj.f6232a;
            JSONObject jSONObjectA2 = Ek.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA2.put("errorCode", iIntValue);
            ejA.b("destroyWebView", jSONObjectA2);
            return;
        }
        ejA2.b();
        ejA.a(ejA, targetId);
        Y9 y9 = this.b;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
            ((Z9) y9).a("Fk", "WebView with ID: " + targetId + " removed from parent.");
        }
    }

    public final void a(Ej ej, String str, String str2) {
        Y9 y9 = this.b;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
            ((Z9) y9).b("Fk", "Cannot perform operations on default WebView with ID: " + str);
        }
        ej.b(str2, Vj.a(str, 303));
    }

    public final void a(Ej ej, Ej ej2, String str) throws JSONException {
        ViewParent parent = ej.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            viewGroup = ej;
        }
        ViewParent parent2 = viewGroup.getParent();
        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup2 == null) {
            ej2.b("showWebView", Vj.a(str, 307));
            return;
        }
        if (viewGroup2.indexOfChild(viewGroup) != -1) {
            viewGroup2.bringChildToFront(viewGroup);
            Y9 y9 = this.b;
            if (y9 != null) {
                Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
                ((Z9) y9).a("Fk", "Sibling view brought to front: " + ej);
            }
        } else {
            Y9 y92 = this.b;
            if (y92 != null) {
                Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
                ((Z9) y92).b("Fk", "Sibling view not found in parent: " + ej);
            }
        }
        ej2.c(ej2, str);
    }

    public final void b(String sourceId, String targetId, String message) throws JSONException {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Intrinsics.checkNotNullParameter(message, "message");
        Ej ejA = a(sourceId);
        if (ejA == null) {
            return;
        }
        Ej ejA2 = a(targetId);
        if (ejA2 == null) {
            Lazy lazy = Vj.f6232a;
            JSONObject jSONObjectA = Ek.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA.put("errorCode", 304);
            ejA.b("sendMessage", jSONObjectA);
            return;
        }
        int i = ejA2.getWvStateMachine().b;
        if (!Intrinsics.areEqual(ejA2.getRoute().b, "default") && CollectionsKt.listOf((Object[]) new Integer[]{101, 104, 107}).contains(Integer.valueOf(i))) {
            Y9 y9 = this.b;
            if (y9 != null) {
                Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
                ((Z9) y9).b("Fk", "WebView is not in state to receive messages: " + targetId);
            }
            int i2 = ejA2.getWvStateMachine().b;
            Lazy lazy2 = Vj.f6232a;
            JSONObject jSONObjectA2 = Ek.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA2.put("errorCode", i2);
            ejA.b("sendMessage", jSONObjectA2);
            return;
        }
        Y9 y92 = this.b;
        if (y92 != null) {
            Intrinsics.checkNotNullExpressionValue("Fk", "TAG");
            ((Z9) y92).a("Fk", "Sending message to WebView ID: " + targetId);
        }
        ejA2.h(message);
    }
}

package com.inmobi.media;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes13.dex */
public final class Sk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y9 f6169a;
    public int b = 101;
    public final ArrayList c = CollectionsKt.arrayListOf(101);
    public final LinkedHashMap d;

    public Sk(Y9 y9) {
        this.f6169a = y9;
        List listListOf = CollectionsKt.listOf((Object[]) new Lm[]{new Lm(101, 1, 102, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.a(this.f$0);
            }
        }), new Lm(101, 4, 104, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.b(this.f$0);
            }
        }), new Lm(102, 2, 103, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.l(this.f$0);
            }
        }), new Lm(102, 3, 104, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.m(this.f$0);
            }
        }), new Lm(102, 4, 104, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.n(this.f$0);
            }
        }), new Lm(102, 8, 107, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.o(this.f$0);
            }
        }), new Lm(102, 5, 105, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.p(this.f$0);
            }
        }), new Lm(103, 5, 105, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.q(this.f$0);
            }
        }), new Lm(106, 5, 105, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.r(this.f$0);
            }
        }), new Lm(106, 7, 105, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.s(this.f$0);
            }
        }), new Lm(103, 8, 107, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.c(this.f$0);
            }
        }), new Lm(103, 4, 104, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.d(this.f$0);
            }
        }), new Lm(106, 2, 106, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.e(this.f$0);
            }
        }), new Lm(106, 4, 104, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.f(this.f$0);
            }
        }), new Lm(106, 8, 107, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.g(this.f$0);
            }
        }), new Lm(104, 8, 107, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.h(this.f$0);
            }
        }), new Lm(105, 7, 106, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.i(this.f$0);
            }
        }), new Lm(105, 4, 104, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.j(this.f$0);
            }
        }), new Lm(105, 2, 105, new Function0() { // from class: com.inmobi.media.Sk$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Sk.k(this.f$0);
            }
        })});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            Lm lm = (Lm) obj;
            linkedHashMap.put(TuplesKt.to(Integer.valueOf(lm.f6013a), Integer.valueOf(lm.b)), obj);
        }
        this.d = linkedHashMap;
    }

    public static final Unit a(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "SDK loads HTML in EndCardWebView");
        }
        return Unit.INSTANCE;
    }

    public static final Unit b(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "Error: Render process gone from IDLE");
        }
        return Unit.INSTANCE;
    }

    public static final Unit c(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "WebView destroyed from LOADED");
        }
        return Unit.INSTANCE;
    }

    public static final Unit d(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "Error: WebView load FAILED due to Render Process Gone from LOADED");
        }
        return Unit.INSTANCE;
    }

    public static final Unit e(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "FireAdReady came in shown and Invisible state, no change in state");
        }
        return Unit.INSTANCE;
    }

    public static final Unit f(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "Error: Render process gone from INVISIBLE");
        }
        return Unit.INSTANCE;
    }

    public static final Unit g(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "WebView destroyed when it is not visible");
        }
        return Unit.INSTANCE;
    }

    public static final Unit h(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "WebView destroyed from FAILED");
        }
        return Unit.INSTANCE;
    }

    public static final Unit i(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "WebView invisible from SHOWN");
        }
        return Unit.INSTANCE;
    }

    public static final Unit j(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "Error: Render process gone from SHOWN");
        }
        return Unit.INSTANCE;
    }

    public static final Unit k(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "FireAdReady came in SHOWN state, no change in state");
        }
        return Unit.INSTANCE;
    }

    public static final Unit l(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", " Fire Ad ready from LOADING");
        }
        return Unit.INSTANCE;
    }

    public static final Unit m(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", " Fire Ad failed from LOADING");
        }
        return Unit.INSTANCE;
    }

    public static final Unit n(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "Error: Render process gone from LOADING");
        }
        return Unit.INSTANCE;
    }

    public static final Unit o(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", " WebView destroyed from LOADING");
        }
        return Unit.INSTANCE;
    }

    public static final Unit p(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", " WebView Show called and started rendering from LOADING");
        }
        return Unit.INSTANCE;
    }

    public static final Unit q(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "WebView Show called and started rendering from LOADED");
        }
        return Unit.INSTANCE;
    }

    public static final Unit r(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "WebView Show called on a view part of viewHierarchy but not on top");
        }
        return Unit.INSTANCE;
    }

    public static final Unit s(Sk sk) {
        Y9 y9 = sk.f6169a;
        if (y9 != null) {
            ((Z9) y9).a("StateMachine", "Focus changed from Invisible to show");
        }
        return Unit.INSTANCE;
    }

    public final Integer a(int i) {
        String str;
        Lm lm = (Lm) this.d.get(TuplesKt.to(Integer.valueOf(this.b), Integer.valueOf(i)));
        if (lm != null) {
            lm.d.invoke();
            Map map = Tk.f6190a;
            int i2 = this.b;
            Map map2 = Tk.f6190a;
            String str2 = (String) map2.get(Integer.valueOf(i2));
            switch (i) {
                case 1:
                    str = "IMRAID_LOAD_WEBVIEW";
                    break;
                case 2:
                    str = "FIRE_AD_READY";
                    break;
                case 3:
                    str = "FIRE_AD_FAILED";
                    break;
                case 4:
                    str = "ON_RENDER_PROCESS_GONE";
                    break;
                case 5:
                    str = "SHOW_WEBVIEW";
                    break;
                case 6:
                    str = "IMRAID_RENDERED";
                    break;
                case 7:
                    str = "IMRAID_FOCUS_CHANGE";
                    break;
                case 8:
                    str = "IMRAID_DESTROY_WEBVIEW";
                    break;
                default:
                    str = "UNKNOWN";
                    break;
            }
            System.out.println((Object) ("Transition: " + str2 + " --[" + str + "]--> " + ((String) map2.get(Integer.valueOf(lm.c)))));
            this.c.add(Integer.valueOf(lm.c));
            Y9 y9 = this.f6169a;
            if (y9 != null) {
                ((Z9) y9).a("StateMachine", "history - " + this.c);
            }
            this.b = lm.c;
            return null;
        }
        return Integer.valueOf(this.b);
    }
}

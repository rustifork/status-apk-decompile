package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.r6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4801r6 extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f6676a;
    public int b;
    public C4940w6 c;
    public InterfaceC4885u6 d;
    public InterfaceC4677mn e;
    public Y9 f;
    public Lq g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4801r6(Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f6676a = activity;
        this.b = -1;
    }

    public final void a(String expandInput, EnumC4829s6 inputType, boolean z, long j, String placementType, String impressionId, String creativeId, Yb yb) {
        Intrinsics.checkNotNullParameter(expandInput, "expandInput");
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        Intrinsics.checkNotNullParameter(impressionId, "impressionId");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        String str = "initBrowser called with {expandInput: " + expandInput + ", bottomNavBarVisible: " + z + "}";
        if (this.c == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C4940w6 c4940w6 = new C4940w6(context, j, placementType, impressionId, creativeId, new Function1() { // from class: com.inmobi.media.r6$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4801r6.a(this.f$0, (JSONObject) obj);
                }
            }, this.f);
            this.c = c4940w6;
            c4940w6.setId(65517);
        }
        C4940w6 c4940w62 = this.c;
        if (c4940w62 != null) {
            c4940w62.setLandingPageTelemetryControlInfo(yb);
        }
        if (this.b != expandInput.hashCode()) {
            if (inputType == EnumC4829s6.f6701a) {
                C4940w6 c4940w63 = this.c;
                if (c4940w63 != null) {
                    c4940w63.loadUrl(expandInput);
                }
            } else {
                C4940w6 c4940w64 = this.c;
                if (c4940w64 != null) {
                    c4940w64.loadData(expandInput, "text/html", "UTF-8");
                }
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(10);
            layoutParams.addRule(2, 65533);
            C4940w6 c4940w65 = this.c;
            if (c4940w65 != null) {
                c4940w65.setLayoutParams(layoutParams);
            }
            if (findViewById(65517) == null) {
                addView(this.c, layoutParams);
            }
        }
        this.b = expandInput.hashCode();
        if (!z) {
            View viewFindViewById = findViewById(65533);
            if (viewFindViewById != null) {
                removeView(viewFindViewById);
                return;
            }
            return;
        }
        if (findViewById(65533) != null) {
            return;
        }
        float f = AbstractC4601k6.d().c;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setId(65533);
        linearLayout.setWeightSum(100.0f);
        linearLayout.setBackgroundResource(R.drawable.bottom_bar);
        linearLayout.setBackgroundColor(-7829368);
        setBackgroundColor(-7829368);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, (int) (48 * f));
        layoutParams2.addRule(12);
        addView(linearLayout, layoutParams2);
        if (AbstractC4487g4.a(this.f6676a)) {
            Lq lq = this.g;
            if (lq != null) {
                lq.a();
            }
            this.g = new Lq(this.f6676a, new C4773q6(layoutParams2), this.f);
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams3.weight = 25.0f;
        b(linearLayout, layoutParams3);
        d(linearLayout, layoutParams3);
        a(linearLayout, layoutParams3);
        c(linearLayout, layoutParams3);
    }

    public final void b(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        K5 k5 = new K5(context, (byte) 2, this.f);
        k5.setId(65516);
        k5.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.media.r6$$ExternalSyntheticLambda2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C4801r6.b(this.f$0, view, motionEvent);
            }
        });
        linearLayout.addView(k5, layoutParams);
    }

    public final void c(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        K5 k5 = new K5(context, (byte) 6, this.f);
        k5.setId(1048283);
        k5.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.media.r6$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C4801r6.c(this.f$0, view, motionEvent);
            }
        });
        linearLayout.addView(k5, layoutParams);
    }

    public final void d(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        K5 k5 = new K5(context, (byte) 3, this.f);
        k5.setId(65502);
        k5.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.media.r6$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C4801r6.d(this.f$0, view, motionEvent);
            }
        });
        linearLayout.addView(k5, layoutParams);
    }

    public final InterfaceC4677mn getUserLeftApplicationListener() {
        return this.e;
    }

    public final void setEmbeddedBrowserUpdateListener(InterfaceC4885u6 browserUpdateListener) {
        Intrinsics.checkNotNullParameter(browserUpdateListener, "browserUpdateListener");
        this.d = browserUpdateListener;
    }

    public final void setLogger(Y9 logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f = logger;
    }

    public final void setUserLeftApplicationListener(InterfaceC4677mn interfaceC4677mn) {
        this.e = interfaceC4677mn;
    }

    public static final boolean b(C4801r6 c4801r6, View view, MotionEvent motionEvent) {
        C4913v6 c4913v6;
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            C4940w6 c4940w6 = c4801r6.c;
            if (c4940w6 != null && (c4913v6 = c4940w6.h) != null) {
                C4913v6.a(c4913v6, 5, true, null, 12);
            }
            InterfaceC4885u6 interfaceC4885u6 = c4801r6.d;
            if (interfaceC4885u6 != null) {
                C4916v9.a(((C4888u9) interfaceC4885u6).f6746a);
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean d(C4801r6 c4801r6, View view, MotionEvent motionEvent) {
        C4913v6 c4913v6;
        C4913v6 c4913v62;
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            C4940w6 c4940w6 = c4801r6.c;
            if (c4940w6 != null && (c4913v62 = c4940w6.h) != null) {
                C4913v6.a(c4913v62, 6, true, null, 12);
            }
            C4940w6 c4940w62 = c4801r6.c;
            if (c4940w62 != null && (c4913v6 = c4940w62.h) != null) {
                C4913v6.a(c4913v6, 6, true, null, 12);
            }
            C4940w6 c4940w63 = c4801r6.c;
            if (c4940w63 != null) {
                c4940w63.reload();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean c(C4801r6 c4801r6, View view, MotionEvent motionEvent) {
        C4940w6 c4940w6 = c4801r6.c;
        if (c4940w6 == null) {
            return true;
        }
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            if (c4940w6.canGoForward()) {
                c4940w6.goForward();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final Unit a(C4801r6 c4801r6, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        InterfaceC4885u6 interfaceC4885u6 = c4801r6.d;
        if (interfaceC4885u6 != null) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            D d = ((C4888u9) interfaceC4885u6).f6746a.b;
            Ej ej = d instanceof Ej ? (Ej) d : null;
            if (ej != null) {
                ej.c(jsonObject);
            }
        }
        return Unit.INSTANCE;
    }

    public final void a(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        K5 k5 = new K5(context, (byte) 4, this.f);
        k5.setId(65503);
        k5.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.media.r6$$ExternalSyntheticLambda3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C4801r6.a(this.f$0, view, motionEvent);
            }
        });
        linearLayout.addView(k5, layoutParams);
    }

    public static final boolean a(C4801r6 c4801r6, View view, MotionEvent motionEvent) {
        C4940w6 c4940w6 = c4801r6.c;
        if (c4940w6 == null) {
            InterfaceC4885u6 interfaceC4885u6 = c4801r6.d;
            if (interfaceC4885u6 != null) {
                C4916v9.a(((C4888u9) interfaceC4885u6).f6746a);
            }
            return true;
        }
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            if (c4940w6.canGoBack()) {
                c4940w6.goBack();
            } else {
                InterfaceC4885u6 interfaceC4885u62 = c4801r6.d;
                if (interfaceC4885u62 != null) {
                    C4916v9.a(((C4888u9) interfaceC4885u62).f6746a);
                }
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }
}

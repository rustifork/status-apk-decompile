package io.bidmachine.rendering.internal;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import io.bidmachine.rendering.Repository;
import io.bidmachine.rendering.internal.v;
import io.bidmachine.rendering.internal.view.e;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.Background;
import io.bidmachine.rendering.model.Border;
import io.bidmachine.rendering.model.ElementLayoutParams;
import io.bidmachine.util.ViewUtils;
import io.bidmachine.util.ViewUtilsKt;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static final a g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10959a;
    private final AdPhaseParams b;
    private final HashSet c;
    private final v d;
    private ViewGroup e;
    private int f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(Object assetsHolder, Context context, Repository repository, AdPhaseParams adPhaseParams) {
        v vVarA;
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(adPhaseParams, "adPhaseParams");
        this.f10959a = assetsHolder;
        this.b = adPhaseParams;
        this.c = new HashSet();
        Background background = adPhaseParams.getBackground();
        if (background != null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            vVarA = w.a(background, applicationContext, repository);
        } else {
            vVarA = null;
        }
        this.d = vVarA;
        this.f = -1;
    }

    private final void d() {
        v vVar;
        ViewGroup viewGroup = this.e;
        if (viewGroup == null || (vVar = this.d) == null) {
            return;
        }
        v.a(vVar, this.f10959a, (View) viewGroup, (Integer) null, (Border) null, false, new v.a(0L, null, 3, null), 12, (Object) null);
    }

    public final boolean a(ViewGroup viewGroup, ViewGroup container, List list, List list2) {
        Unit unit;
        ViewGroup rootContainer = viewGroup;
        Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
        Intrinsics.checkNotNullParameter(container, "container");
        List<b> ads = list;
        Intrinsics.checkNotNullParameter(ads, "ads");
        List<b> controls = list2;
        Intrinsics.checkNotNullParameter(controls, "controls");
        Context context = container.getContext();
        a();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(ViewUtils.generateViewId());
        v vVar = this.d;
        if (vVar != null) {
            v.a(vVar, this.f10959a, (View) frameLayout, (Integer) null, (Border) null, false, (v.a) null, 60, (Object) null);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            ViewUtilsKt.setBackgroundColorSafely(frameLayout, this.b.getBackgroundColor());
        }
        this.e = frameLayout;
        io.bidmachine.rendering.internal.view.e eVar = new io.bidmachine.rendering.internal.view.e(context);
        int iGenerateViewId = ViewUtils.generateViewId();
        this.f = iGenerateViewId;
        eVar.setId(iGenerateViewId);
        eVar.setTag(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS);
        for (b bVar : ads) {
            Intrinsics.checkNotNullExpressionValue(context, "context");
            io.bidmachine.rendering.internal.view.e eVar2 = eVar;
            Context context2 = context;
            a(context2, rootContainer, eVar2, ads, bVar);
            rootContainer = viewGroup;
            ads = list;
            eVar = eVar2;
            context = context2;
        }
        Context context3 = context;
        io.bidmachine.rendering.internal.view.e eVar3 = eVar;
        ViewGroup viewGroup2 = this.e;
        if (viewGroup2 != null) {
            viewGroup2.addView(eVar3, ViewUtils.createMatchParentParams());
        }
        io.bidmachine.rendering.internal.view.e eVar4 = new io.bidmachine.rendering.internal.view.e(context3);
        eVar4.setTag("controls");
        for (b bVar2 : controls) {
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            a(context3, viewGroup, eVar4, controls, bVar2);
            controls = list2;
        }
        ViewGroup viewGroup3 = this.e;
        if (viewGroup3 != null) {
            viewGroup3.addView(eVar4, ViewUtils.createMatchParentParams());
        }
        container.addView(this.e, 0, ViewUtils.createMatchParentParams());
        return true;
    }

    public final AdPhaseParams b() {
        return this.b;
    }

    public final ViewGroup c() {
        return this.e;
    }

    public final void a() {
        v vVar = this.d;
        if (vVar != null) {
            vVar.a();
        }
        this.c.clear();
        this.f = -1;
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            ViewUtilsKt.removeFromParent(viewGroup);
        }
        this.e = null;
    }

    public final void a(Context context, ViewGroup rootContainer, io.bidmachine.rendering.internal.view.e elementsContainer, List adElements, b adElement) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
        Intrinsics.checkNotNullParameter(elementsContainer, "elementsContainer");
        Intrinsics.checkNotNullParameter(adElements, "adElements");
        Intrinsics.checkNotNullParameter(adElement, "adElement");
        View viewI = adElement.i();
        if (viewI == null) {
            return;
        }
        ElementLayoutParams elementLayoutParams = adElement.g().getElementLayoutParams();
        int widthPx = elementLayoutParams.getWidthPx(context);
        int heightPx = elementLayoutParams.getHeightPx(context);
        if (widthPx <= 0) {
            widthPx = -1;
        }
        if (heightPx <= 0) {
            heightPx = -1;
        }
        e.a aVar = new e.a(widthPx, heightPx);
        aVar.a(context, elementLayoutParams, adElements);
        elementsContainer.addView(viewI, aVar);
        try {
            adElement.a(rootContainer);
            if (elementsContainer.getId() == this.f) {
                this.c.add(adElement);
            }
        } catch (Throwable th) {
            k.b(th);
        }
    }

    public final void a(io.bidmachine.rendering.internal.adform.a adForm) {
        Intrinsics.checkNotNullParameter(adForm, "adForm");
        this.c.remove(adForm);
        if (this.c.isEmpty()) {
            d();
        }
    }
}

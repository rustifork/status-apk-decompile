package io.bidmachine.internal;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import io.bidmachine.util.AutoSizeTextView;
import io.bidmachine.util.ViewUtilsKt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.bidmachine.internal.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6217l extends AutoSizeTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f10808a;

    public C6217l(Context context) {
        super(context);
    }

    private final void b() {
        a aVar = this.f10808a;
        if (aVar != null) {
            aVar.a();
        }
        this.f10808a = null;
    }

    public final void a(View baseAutoSizeView, float f) {
        Intrinsics.checkNotNullParameter(baseAutoSizeView, "baseAutoSizeView");
        b();
        a aVar = new a(this, f);
        aVar.a(baseAutoSizeView);
        this.f10808a = aVar;
    }

    /* JADX INFO: renamed from: io.bidmachine.internal.l$a */
    public static final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f10809a;
        private final WeakReference b;
        private WeakReference c;
        private int d;
        private int e;

        public a(View childView, float f) {
            Intrinsics.checkNotNullParameter(childView, "childView");
            this.f10809a = f;
            this.b = new WeakReference(childView);
        }

        public final void a(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.c = new WeakReference(view);
            view.addOnLayoutChangeListener(this);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            View view2;
            if (view == null) {
                return;
            }
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if ((i9 == this.d && i10 == this.e) || (view2 = (View) this.b.get()) == null) {
                return;
            }
            this.d = i9;
            this.e = i10;
            float f = ((i10 * i9) * this.f10809a) / i9;
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams == null) {
                view2.setLayoutParams(new ViewGroup.LayoutParams(i9, (int) f));
                return;
            }
            layoutParams.width = i9;
            layoutParams.height = (int) f;
            view2.requestLayout();
        }

        public final void a() {
            View view;
            WeakReference weakReference = this.c;
            if (weakReference == null || (view = (View) weakReference.get()) == null) {
                return;
            }
            view.removeOnLayoutChangeListener(this);
        }
    }

    public final void a() {
        b();
        ViewUtilsKt.removeFromParent(this);
    }
}

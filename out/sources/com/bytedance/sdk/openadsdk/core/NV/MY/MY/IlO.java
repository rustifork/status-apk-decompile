package com.bytedance.sdk.openadsdk.core.NV.MY.MY;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.adsdk.ugeno.MY.EO;
import com.bytedance.adsdk.ugeno.tV;
import com.bytedance.adsdk.ugeno.yoga.MY.EO;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends FrameLayout {
    private final C0280IlO EO;
    private final RecyclerView IlO;
    private final List<EO> MY;
    private tV tV;

    public IlO(Context context) {
        super(context);
        this.MY = new CopyOnWriteArrayList();
        C0280IlO c0280IlO = new C0280IlO();
        this.EO = c0280IlO;
        RecyclerView recyclerView = new RecyclerView(context);
        this.IlO = recyclerView;
        addView(recyclerView);
        recyclerView.setAdapter(c0280IlO);
    }

    public void setOrientation(int i) {
        if (i == 1) {
            this.IlO.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        } else {
            this.IlO.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        tV tVVar = this.tV;
        if (tVVar != null) {
            int[] iArrIlO = tVVar.IlO(i, i2);
            super.onMeasure(iArrIlO[0], iArrIlO[1]);
        } else {
            super.onMeasure(i, i2);
        }
        tV tVVar2 = this.tV;
        if (tVVar2 != null) {
            tVVar2.Cc();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tV tVVar = this.tV;
        if (tVVar != null) {
            tVVar.vCE();
        }
        super.onLayout(z, i, i2, i3, i4);
        tV tVVar2 = this.tV;
        if (tVVar2 != null) {
            tVVar2.IlO(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        tV tVVar = this.tV;
        if (tVVar != null) {
            tVVar.Bc();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tV tVVar = this.tV;
        if (tVVar != null) {
            tVVar.lEW();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        tV tVVar = this.tV;
        if (tVVar != null) {
            tVVar.MY(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void IlO(EO<View> eo) {
        if (eo == null) {
            return;
        }
        this.MY.add(eo);
        C0280IlO c0280IlO = this.EO;
        if (c0280IlO != null) {
            c0280IlO.notifyDataSetChanged();
        }
    }

    public void IlO(tV tVVar) {
        this.tV = tVVar;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.NV.MY.MY.MY my) {
        ViewGroup.LayoutParams layoutParams = this.IlO.getLayoutParams();
        layoutParams.width = my.nvX();
        layoutParams.height = my.YA();
        this.IlO.setLayoutParams(layoutParams);
    }

    private static class MY extends RecyclerView.ViewHolder {
        private final ViewGroup IlO;

        public MY(View view) {
            super(view);
            this.IlO = (ViewGroup) view;
        }

        public void IlO(EO eo) {
            View viewEV = eo.EV();
            ViewParent parent = viewEV.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(viewEV);
            }
            this.IlO.removeAllViews();
            this.IlO.addView(viewEV, new EO.IlO(eo.nvX(), eo.YA()));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.NV.MY.MY.IlO$IlO, reason: collision with other inner class name */
    private class C0280IlO extends RecyclerView.Adapter<MY> {
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return i;
        }

        private C0280IlO() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public MY onCreateViewHolder(ViewGroup viewGroup, int i) {
            com.bytedance.adsdk.ugeno.yoga.MY.EO eo = new com.bytedance.adsdk.ugeno.yoga.MY.EO(viewGroup.getContext());
            com.bytedance.adsdk.ugeno.MY.EO eo2 = (com.bytedance.adsdk.ugeno.MY.EO) IlO.this.MY.get(i);
            eo.setLayoutParams(new ViewGroup.LayoutParams(eo2.nvX(), eo2.YA()));
            return new MY(eo);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(MY my, int i) {
            my.IlO((com.bytedance.adsdk.ugeno.MY.EO) IlO.this.MY.get(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return IlO.this.MY.size();
        }
    }
}

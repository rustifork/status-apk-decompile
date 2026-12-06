package com.bytedance.sdk.component.adexpress.dynamic.EO;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.vCE.OOq;
import com.google.common.base.Ascii;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes9.dex */
public class DmF extends FrameLayout implements lEW {
    private com.bytedance.sdk.component.adexpress.vCE.es Bc;
    private Bc Cc;
    private int DmF;
    private com.bytedance.sdk.component.adexpress.dynamic.tV.Bc EO;
    private com.bytedance.sdk.component.adexpress.dynamic.tV.NV EV;
    private Context IlO;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc MY;
    private boolean NV;
    private View.OnTouchListener lEW;
    private com.bytedance.sdk.component.adexpress.MY.hp rp;
    private View tV;
    private String vCE;

    public DmF(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        super(context);
        this.IlO = context;
        this.MY = cc;
        this.EO = bc;
        Bc();
    }

    public DmF(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc, com.bytedance.sdk.component.adexpress.dynamic.tV.NV nv, com.bytedance.sdk.component.adexpress.MY.hp hpVar) {
        super(context);
        this.IlO = context;
        this.MY = cc;
        this.EO = bc;
        this.EV = nv;
        this.rp = hpVar;
        Bc();
    }

    private void Bc() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.vCE = this.EO.gQ();
        this.DmF = this.EO.quf();
        this.NV = this.EO.wD();
        Bc bcIlO = NV.IlO(this.IlO, this.MY, this.EO, this.EV, this.rp);
        this.Cc = bcIlO;
        if (bcIlO != null) {
            this.tV = bcIlO.EO();
            if (this.EO.HSR()) {
                setBackgroundColor(Color.parseColor("#50000000"));
            }
            if (TextUtils.equals(this.vCE, "6")) {
                if (this.EO.nm() && !TextUtils.isEmpty(this.EO.ii())) {
                    this.Bc = new com.bytedance.sdk.component.adexpress.vCE.es(this.IlO, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc.IlO(this.EO.ii()));
                } else {
                    this.Bc = new com.bytedance.sdk.component.adexpress.vCE.es(this.IlO, Color.parseColor("#99000000"));
                }
                FrameLayout frameLayout = new FrameLayout(this.IlO);
                frameLayout.addView(this.Bc, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setClipChildren(true);
                addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.EO.DmF.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DmF.this.Bc.MY();
                    }
                });
            }
            if (IlO(this.vCE) && com.bytedance.sdk.component.adexpress.tV.MY()) {
                int color = Color.parseColor("#99000000");
                if (this.EO.nm() && !TextUtils.isEmpty(this.EO.ii())) {
                    try {
                        color = com.bytedance.sdk.component.adexpress.dynamic.tV.Bc.IlO(this.EO.ii());
                    } catch (Exception unused) {
                    }
                }
                View view = new View(this.IlO);
                view.setBackgroundColor(color);
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            addView(this.Cc.EO());
            IlO(this.Cc.EO());
            setVisibility(0);
        }
    }

    private boolean IlO(String str) {
        return TextUtils.equals(str, "24") || TextUtils.equals(str, "23") || TextUtils.equals(str, "25") || TextUtils.equals(str, "22") || TextUtils.equals(str, "1");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.lEW instanceof com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.EO) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void IlO(ViewGroup viewGroup) {
        if (this.tV == null) {
            return;
        }
        String str = this.vCE;
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case 48:
                if (str.equals("0")) {
                    b = 0;
                }
                break;
            case 49:
                if (str.equals("1")) {
                    b = 1;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    b = 2;
                }
                break;
            case 53:
                if (str.equals(CampaignEx.CLICKMODE_ON)) {
                    b = 3;
                }
                break;
            case 54:
                if (str.equals("6")) {
                    b = 4;
                }
                break;
            case 55:
                if (str.equals("7")) {
                    b = 5;
                }
                break;
            case 56:
                if (str.equals("8")) {
                    b = 6;
                }
                break;
            case 57:
                if (str.equals("9")) {
                    b = 7;
                }
                break;
            case 1567:
                if (str.equals("10")) {
                    b = 8;
                }
                break;
            case 1568:
                if (str.equals("11")) {
                    b = 9;
                }
                break;
            case 1569:
                if (str.equals("12")) {
                    b = 10;
                }
                break;
            case 1570:
                if (str.equals("13")) {
                    b = Ascii.VT;
                }
                break;
            case 1571:
                if (str.equals("14")) {
                    b = Ascii.FF;
                }
                break;
            case 1573:
                if (str.equals("16")) {
                    b = Ascii.CR;
                }
                break;
            case 1574:
                if (str.equals("17")) {
                    b = Ascii.SO;
                }
                break;
            case 1575:
                if (str.equals("18")) {
                    b = Ascii.SI;
                }
                break;
            case 1598:
                if (str.equals("20")) {
                    b = Ascii.DLE;
                }
                break;
            case 1600:
                if (str.equals("22")) {
                    b = 17;
                }
                break;
            case 1601:
                if (str.equals("23")) {
                    b = Ascii.DC2;
                }
                break;
            case 1602:
                if (str.equals("24")) {
                    b = 19;
                }
                break;
            case 1603:
                if (str.equals("25")) {
                    b = Ascii.DC4;
                }
                break;
            case 1607:
                if (str.equals("29")) {
                    b = Ascii.NAK;
                }
                break;
        }
        switch (b) {
            case 0:
                this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.Cc(this, this.DmF);
                setBackgroundColor(Color.parseColor("#80000000"));
                break;
            case 1:
            case 4:
                if (!this.EO.nm() || TextUtils.isEmpty(this.EO.ii())) {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.vCE(this);
                break;
            case 2:
            case 5:
                setBackgroundColor(Color.parseColor("#80000000"));
                this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.MY(this, this);
                break;
            case 3:
                if (this.EO.nm() && !TextUtils.isEmpty(this.EO.ii())) {
                    setBackgroundColor(com.bytedance.sdk.component.adexpress.dynamic.tV.Bc.IlO(this.EO.ii()));
                } else {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.EO(this);
                this.tV.setTag(2);
                break;
            case 6:
            case 9:
                this.MY.setClipChildren(false);
                this.MY.setClipChildren(false);
                ViewGroup viewGroup2 = (ViewGroup) this.MY.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.vCE(this);
                break;
            case 7:
            case 14:
                this.tV.setTag(2);
                break;
            case 8:
                this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.tV(this, this.DmF, this.NV);
                break;
            case 10:
                this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.EO(this);
                this.tV.setTag(2);
                break;
            case 11:
            case 19:
                if (this.vCE.equals("24") && com.bytedance.sdk.component.adexpress.tV.MY()) {
                    this.MY.setClipChildren(false);
                    this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.vCE(this);
                } else {
                    this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.Cc(this, this.DmF);
                }
                break;
            case 12:
                this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.MY(this, this);
                break;
            case 13:
                View view = this.tV;
                if (view != null && (view instanceof com.bytedance.sdk.component.adexpress.vCE.xF) && ((com.bytedance.sdk.component.adexpress.vCE.xF) view).getShakeLayout() != null) {
                    ((com.bytedance.sdk.component.adexpress.vCE.xF) this.tV).getShakeLayout().setTag(2);
                }
                this.tV.setTag(2);
                break;
            case 15:
                View view2 = this.tV;
                if (view2 != null && (view2 instanceof OOq) && ((OOq) view2).getWriggleLayout() != null) {
                    ((OOq) this.tV).getWriggleLayout().setTag(2);
                }
                this.tV.setTag(2);
                break;
            case 16:
                this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.IlO(this, this.DmF, viewGroup);
                break;
            case 17:
                if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                    this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.lEW(this, this.NV);
                } else {
                    this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.Bc(this, this.DmF, viewGroup);
                }
                break;
            case 18:
                if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                    this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.vCE(this);
                }
                break;
            case 20:
                if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                    this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.lEW(this, this.NV);
                }
                break;
            case 21:
                View view3 = this.tV;
                if (view3 != null && (view3 instanceof com.bytedance.sdk.component.adexpress.vCE.vCE) && ((com.bytedance.sdk.component.adexpress.vCE.vCE) view3).getShakeView() != null) {
                    ((com.bytedance.sdk.component.adexpress.vCE.vCE) this.tV).getShakeView().setTag(2);
                }
                this.lEW = new com.bytedance.sdk.component.adexpress.dynamic.EO.IlO.Cc(this, this.DmF);
                break;
        }
        View.OnTouchListener onTouchListener = this.lEW;
        if (onTouchListener != null) {
            setOnTouchListener(onTouchListener);
        }
        if (lEW()) {
            this.tV.setTag(2);
            setOnClickListener((View.OnClickListener) this.MY.getDynamicClickListener());
        }
    }

    private boolean lEW() {
        return (this.EO.wD() || TextUtils.equals("9", this.vCE) || TextUtils.equals("16", this.vCE) || TextUtils.equals("17", this.vCE) || TextUtils.equals("18", this.vCE) || TextUtils.equals("20", this.vCE) || TextUtils.equals("29", this.vCE) || TextUtils.equals("10", this.vCE)) ? false : true;
    }

    public void EO() {
        Bc bc = this.Cc;
        if (bc != null) {
            bc.IlO();
        }
    }

    public void tV() {
        Bc bc = this.Cc;
        if (bc != null) {
            bc.MY();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            Bc bc = this.Cc;
            if (bc != null) {
                bc.MY();
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void Cc() {
        if (this.tV != null && TextUtils.equals(this.vCE, "2")) {
            View view = this.tV;
            if (view instanceof com.bytedance.sdk.component.adexpress.vCE.EO) {
                ((com.bytedance.sdk.component.adexpress.vCE.EO) view).EO();
            }
        }
    }

    public void vCE() {
        if (this.tV != null && TextUtils.equals(this.vCE, "2")) {
            View view = this.tV;
            if (view instanceof com.bytedance.sdk.component.adexpress.vCE.EO) {
                ((com.bytedance.sdk.component.adexpress.vCE.EO) view).tV();
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO.lEW
    public void IlO() {
        if (TextUtils.equals(this.vCE, "6")) {
            com.bytedance.sdk.component.adexpress.vCE.es esVar = this.Bc;
            if (esVar != null) {
                esVar.EO();
                postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.EO.DmF.2
                    @Override // java.lang.Runnable
                    public void run() {
                        DmF.this.DmF();
                    }
                }, 300L);
                return;
            }
            return;
        }
        if (TextUtils.equals(this.vCE, "20")) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.EO.DmF.3
                @Override // java.lang.Runnable
                public void run() {
                    DmF.this.DmF();
                }
            }, 400L);
        } else {
            DmF();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO.lEW
    public void MY() {
        if (lEW()) {
            setOnClickListener((View.OnClickListener) this.MY.getDynamicClickListener());
            performClick();
            if (this.EO.ED()) {
                return;
            }
            setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void DmF() {
        if (this.lEW != null) {
            setOnClickListener((View.OnClickListener) this.MY.getDynamicClickListener());
            performClick();
            if (this.EO.ED()) {
                return;
            }
            setVisibility(8);
        }
    }
}

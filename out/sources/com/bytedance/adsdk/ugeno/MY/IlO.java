package com.bytedance.adsdk.ugeno.MY;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import com.facebook.react.uimanager.ViewProps;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes9.dex */
public class IlO<E extends ViewGroup> extends EO {
    protected List<EO<View>> IlO;

    public IlO(Context context) {
        this(context, null);
    }

    public IlO(Context context, IlO ilO) {
        super(context, ilO);
        this.IlO = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.MY.EO
    public void MY() {
        super.MY();
    }

    public void IlO(EO eo) {
        if (eo == null) {
            return;
        }
        this.IlO.add(eo);
        View viewEV = eo.EV();
        if (viewEV != null) {
            ((ViewGroup) this.Cc).addView(viewEV);
        }
    }

    public void IlO(EO eo, ViewGroup.LayoutParams layoutParams) {
        if (eo == null) {
            return;
        }
        this.IlO.add(eo);
        View viewEV = eo.EV();
        if (viewEV != null) {
            ((ViewGroup) this.Cc).addView(viewEV, layoutParams);
        }
    }

    public List<EO<View>> DmF() {
        return this.IlO;
    }

    @Override // com.bytedance.adsdk.ugeno.MY.EO
    public EO IlO(String str) {
        EO<T> EO;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.EV)) {
            return this;
        }
        for (EO<View> eo : this.IlO) {
            if (eo != null && (EO = eo.EO(str)) != 0) {
                return EO;
            }
        }
        return null;
    }

    @Override // com.bytedance.adsdk.ugeno.MY.EO
    public EO MY(String str) {
        EO<T> eoTV;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.rp)) {
            return this;
        }
        for (EO<View> eo : this.IlO) {
            if (eo != null && (eoTV = eo.tV(str)) != 0) {
                return eoTV;
            }
        }
        return null;
    }

    public C0217IlO NV() {
        return new C0217IlO(this);
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.MY.IlO$IlO, reason: collision with other inner class name */
    public static class C0217IlO {
        protected boolean AXM;
        protected float Bc;
        protected float Cc;
        protected float DmF;
        protected float EV;
        protected float NV;
        protected float bWL;
        protected boolean cL;

        /* JADX INFO: renamed from: cl, reason: collision with root package name */
        protected boolean f5339cl;
        protected boolean ea;
        protected boolean es;
        protected float hp;
        protected ViewGroup.LayoutParams kBB;
        protected float lEW;
        protected boolean oeT;
        protected IlO pP;
        protected float rp;
        protected boolean vAh;
        protected float vCE;
        protected boolean xF;
        protected boolean zPa;
        protected float IlO = -2.0f;
        protected float MY = -2.0f;
        protected float EO = 0.0f;
        protected float tV = 0.0f;

        public C0217IlO(IlO ilO) {
            this.pP = ilO;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public void IlO(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            str.hashCode();
            byte b = -1;
            switch (str.hashCode()) {
                case -1501175880:
                    if (str.equals(ViewProps.PADDING_LEFT)) {
                        b = 0;
                    }
                    break;
                case -1375815020:
                    if (str.equals(ViewProps.MIN_WIDTH)) {
                        b = 1;
                    }
                    break;
                case -1221029593:
                    if (str.equals("height")) {
                        b = 2;
                    }
                    break;
                case -1081309778:
                    if (str.equals("margin")) {
                        b = 3;
                    }
                    break;
                case -1044792121:
                    if (str.equals(ViewProps.MARGIN_TOP)) {
                        b = 4;
                    }
                    break;
                case -806339567:
                    if (str.equals("padding")) {
                        b = 5;
                    }
                    break;
                case -289173127:
                    if (str.equals(ViewProps.MARGIN_BOTTOM)) {
                        b = 6;
                    }
                    break;
                case -133587431:
                    if (str.equals(ViewProps.MIN_HEIGHT)) {
                        b = 7;
                    }
                    break;
                case 90130308:
                    if (str.equals(ViewProps.PADDING_TOP)) {
                        b = 8;
                    }
                    break;
                case 113126854:
                    if (str.equals("width")) {
                        b = 9;
                    }
                    break;
                case 202355100:
                    if (str.equals(ViewProps.PADDING_BOTTOM)) {
                        b = 10;
                    }
                    break;
                case 713848971:
                    if (str.equals(ViewProps.PADDING_RIGHT)) {
                        b = Ascii.VT;
                    }
                    break;
                case 975087886:
                    if (str.equals(ViewProps.MARGIN_RIGHT)) {
                        b = Ascii.FF;
                    }
                    break;
                case 1970934485:
                    if (str.equals(ViewProps.MARGIN_LEFT)) {
                        b = Ascii.CR;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    this.EV = lEW.IlO(context, str2);
                    this.zPa = true;
                    break;
                case 1:
                    this.EO = lEW.IlO(context, str2);
                    break;
                case 2:
                    if (TextUtils.equals(str2, "match_parent")) {
                        this.MY = -1.0f;
                    } else if (TextUtils.equals(str2, "wrap_content")) {
                        this.MY = -2.0f;
                    } else {
                        this.MY = lEW.IlO(context, str2);
                    }
                    break;
                case 3:
                    this.Cc = lEW.IlO(context, str2);
                    break;
                case 4:
                    this.lEW = lEW.IlO(context, str2);
                    this.oeT = true;
                    break;
                case 5:
                    this.NV = lEW.IlO(context, str2);
                    this.ea = true;
                    break;
                case 6:
                    this.DmF = lEW.IlO(context, str2);
                    this.vAh = true;
                    break;
                case 7:
                    this.tV = lEW.IlO(context, str2);
                    break;
                case 8:
                    this.rp = lEW.IlO(context, str2);
                    this.cL = true;
                    break;
                case 9:
                    if (TextUtils.equals(str2, "match_parent")) {
                        this.IlO = -1.0f;
                    } else if (TextUtils.equals(str2, "wrap_content")) {
                        this.IlO = -2.0f;
                    } else {
                        this.IlO = lEW.IlO(context, str2);
                    }
                    break;
                case 10:
                    this.bWL = lEW.IlO(context, str2);
                    this.es = true;
                    break;
                case 11:
                    this.hp = lEW.IlO(context, str2);
                    this.f5339cl = true;
                    break;
                case 12:
                    this.Bc = lEW.IlO(context, str2);
                    this.AXM = true;
                    break;
                case 13:
                    this.vCE = lEW.IlO(context, str2);
                    this.xF = true;
                    break;
            }
        }

        public String toString() {
            return "LayoutParams{mWidth=" + this.IlO + ", mHeight=" + this.MY + ", mMargin=" + this.Cc + ", mMarginLeft=" + this.vCE + ", mMarginRight=" + this.Bc + ", mMarginTop=" + this.lEW + ", mMarginBottom=" + this.DmF + ", mParams=" + this.kBB + AbstractJsonLexerKt.END_OBJ;
        }

        public ViewGroup.LayoutParams IlO() {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) this.IlO, (int) this.MY);
            marginLayoutParams.leftMargin = (int) (this.xF ? this.vCE : this.Cc);
            marginLayoutParams.rightMargin = (int) (this.AXM ? this.Bc : this.Cc);
            marginLayoutParams.topMargin = (int) (this.oeT ? this.lEW : this.Cc);
            marginLayoutParams.bottomMargin = (int) (this.vAh ? this.DmF : this.Cc);
            return marginLayoutParams;
        }
    }
}

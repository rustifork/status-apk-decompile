package com.bytedance.adsdk.ugeno.DmF.vCE;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import com.bytedance.adsdk.ugeno.MY.EO;
import com.facebook.react.uimanager.ViewProps;
import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends EO<IlO> {
    private int Aw;
    private int BC;
    private float BES;
    private float CQo;
    private float Fv;
    private float IRy;
    protected String IlO;
    private float KS;
    private int La;
    private int NST;

    @Deprecated
    private float Os;

    @Deprecated
    private float QfH;
    private float XvI;

    @Deprecated
    private TextUtils.TruncateAt aP;
    private TextUtils.TruncateAt ao;
    private int eDn;
    protected int eeU;
    private float qyG;
    private int uF;
    private boolean xJ;

    public MY(Context context) {
        super(context);
        this.eeU = ViewCompat.MEASURED_STATE_MASK;
        this.BES = 12.0f;
        this.Aw = Integer.MAX_VALUE;
        this.eDn = GravityCompat.START;
        this.ao = TextUtils.TruncateAt.END;
        this.XvI = -1.0f;
        this.IRy = 400.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.MY.EO
    /* JADX INFO: renamed from: EO, reason: merged with bridge method [inline-methods] */
    public IlO IlO() {
        IlO ilO = new IlO(this.MY);
        ilO.IlO(this);
        return ilO;
    }

    @Override // com.bytedance.adsdk.ugeno.MY.EO
    public void MY() {
        super.MY();
        if (TextUtils.equals("null", this.IlO)) {
            this.IlO = "";
        }
        Bc(this.IlO);
        ((IlO) this.Cc).setTextSize(1, this.BES);
        ((IlO) this.Cc).setTextColor(this.eeU);
        ((IlO) this.Cc).setLines(this.uF);
        ((IlO) this.Cc).setMaxLines(this.Aw);
        ((IlO) this.Cc).setGravity(this.eDn);
        ((IlO) this.Cc).setIncludeFontPadding(false);
        IlO(this.NST);
        if (oc()) {
            IlO(this.ao);
        } else {
            IlO(this.aP);
        }
        if (this.XvI > 0.0f) {
            if (oc()) {
                DmF();
            } else {
                tV();
            }
        }
        ((IlO) this.Cc).setBreakStrategy(0);
        if (oc()) {
            if (this.xJ) {
                if (this.qyG <= 0.0f) {
                    this.qyG = 1.0E-5f;
                }
                ((IlO) this.Cc).setShadowLayer(this.qyG, this.KS, this.CQo, this.BC);
            }
        } else {
            ((IlO) this.Cc).setShadowLayer(this.qyG, this.QfH, this.Os, this.BC);
        }
        if (this.La == 1) {
            ((IlO) this.Cc).setTypeface(Typeface.DEFAULT, this.La);
        } else if (Build.VERSION.SDK_INT >= 28) {
            ((IlO) this.Cc).setTypeface(Typeface.create(Typeface.DEFAULT, (int) this.IRy, this.La == 2));
        } else if (this.IRy >= 500.0f) {
            ((IlO) this.Cc).setTypeface(Typeface.DEFAULT, 1);
        }
        if (lEW.IlO(this.MY, this.BES) > 0.0f) {
            ((IlO) this.Cc).setLetterSpacing(this.Fv / lEW.IlO(this.MY, this.BES));
        }
    }

    private void tV() {
        ((IlO) this.Cc).setLineSpacing(0.0f, this.XvI);
    }

    private void DmF() {
        if (this.XvI <= 3.0f) {
            ((IlO) this.Cc).setLineSpacing(0.0f, this.XvI);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int iRound = Math.round(lEW.IlO(this.MY, (this.XvI - (this.BES * 1.2f)) / 2.0f));
            ((IlO) this.Cc).setPadding(((IlO) this.Cc).getPaddingLeft(), ((IlO) this.Cc).getPaddingTop() + iRound, ((IlO) this.Cc).getPaddingRight(), ((IlO) this.Cc).getPaddingBottom() + iRound);
            ((IlO) this.Cc).setLineHeight(Math.round(lEW.IlO(this.MY, this.XvI)));
        }
    }

    public void Bc(String str) {
        this.IlO = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals("null", str)) {
            this.IlO = "";
        }
        ((IlO) this.Cc).setText(this.IlO);
    }

    public void IlO(int i) {
        this.NST = i;
        if (i == Integer.MAX_VALUE) {
            return;
        }
        ((IlO) this.Cc).setPaintFlags(i);
    }

    public void IlO(TextUtils.TruncateAt truncateAt) {
        if (truncateAt == null) {
            return;
        }
        ((IlO) this.Cc).setEllipsize(truncateAt);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.adsdk.ugeno.MY.EO
    public void IlO(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.IlO(str, str2);
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1621067310:
                if (str.equals("shadowRadius")) {
                    b = 0;
                }
                break;
            case -1589741021:
                if (str.equals(ViewProps.SHADOW_COLOR)) {
                    b = 1;
                }
                break;
            case -1230714651:
                if (str.equals("shadowOffsetX")) {
                    b = 2;
                }
                break;
            case -1230714650:
                if (str.equals("shadowOffsetY")) {
                    b = 3;
                }
                break;
            case -1065511464:
                if (str.equals("textAlign")) {
                    b = 4;
                }
                break;
            case -1063571914:
                if (str.equals("textColor")) {
                    b = 5;
                }
                break;
            case -1048634236:
                if (str.equals("textStyle")) {
                    b = 6;
                }
                break;
            case -1021145689:
                if (str.equals("shadowBlur")) {
                    b = 7;
                }
                break;
            case -1003668786:
                if (str.equals("textSize")) {
                    b = 8;
                }
                break;
            case -879295043:
                if (str.equals("textDecoration")) {
                    b = 9;
                }
                break;
            case -756368940:
                if (str.equals("shadowDx")) {
                    b = 10;
                }
                break;
            case -756368939:
                if (str.equals("shadowDy")) {
                    b = Ascii.VT;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    b = Ascii.FF;
                }
                break;
            case -515807685:
                if (str.equals(ViewProps.LINE_HEIGHT)) {
                    b = Ascii.CR;
                }
                break;
            case 3556653:
                if (str.equals("text")) {
                    b = Ascii.SO;
                }
                break;
            case 102977279:
                if (str.equals("lines")) {
                    b = Ascii.SI;
                }
                break;
            case 188702929:
                if (str.equals("ellipsis")) {
                    b = Ascii.DLE;
                }
                break;
            case 390232059:
                if (str.equals("maxLines")) {
                    b = 17;
                }
                break;
            case 1554823821:
                if (str.equals("ellipsize")) {
                    b = Ascii.DC2;
                }
                break;
            case 2111078717:
                if (str.equals(ViewProps.LETTER_SPACING)) {
                    b = 19;
                }
                break;
        }
        switch (b) {
            case 0:
            case 7:
                this.qyG = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case 1:
                this.BC = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2);
                this.xJ = true;
                break;
            case 2:
                this.KS = lEW.IlO(this.MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case 3:
                this.CQo = lEW.IlO(this.MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case 4:
                this.eDn = EV(str2);
                break;
            case 5:
                this.eeU = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2);
                break;
            case 6:
                this.La = NV(str2);
                break;
            case 8:
                this.BES = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case 9:
                this.NST = rp(str2);
                break;
            case 10:
                this.QfH = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case 11:
                this.Os = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case 12:
                float fIlO = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, -1.0f);
                this.IRy = fIlO;
                if (fIlO < 1.0f || fIlO > 1000.0f) {
                    this.IRy = 400.0f;
                }
                break;
            case 13:
                this.XvI = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 1.0f);
                break;
            case 14:
                this.IlO = str2;
                break;
            case 15:
                this.uF = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0);
                break;
            case 16:
                this.ao = DmF(str2);
                break;
            case 17:
                int iIlO = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, Integer.MAX_VALUE);
                this.Aw = iIlO > 0 ? iIlO : Integer.MAX_VALUE;
                break;
            case 18:
                this.aP = lEW(str2);
                break;
            case 19:
                this.Fv = lEW.IlO(this.MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
        }
    }

    private TextUtils.TruncateAt lEW(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                this.aP = TextUtils.TruncateAt.MIDDLE;
                break;
            case "end":
                this.aP = TextUtils.TruncateAt.END;
                break;
            case "start":
                this.aP = TextUtils.TruncateAt.START;
                break;
            default:
                this.aP = null;
                break;
        }
        return this.aP;
    }

    private TextUtils.TruncateAt DmF(String str) {
        if (TextUtils.equals(str, "none")) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int NV(String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != -1178781136) {
            if (iHashCode != -1039745817) {
                b = (iHashCode == 3029637 && str.equals("bold")) ? (byte) 0 : (byte) -1;
            } else if (str.equals("normal")) {
                b = 2;
            }
        } else if (str.equals("italic")) {
            b = 1;
        }
        if (b != 0) {
            return b != 1 ? 0 : 2;
        }
        return 1;
    }

    private int EV(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                return 17;
            case "center_vertical":
                return 16;
            case "left":
                return 3;
            case "right":
                return 5;
            case "center_horizontal":
                return 1;
            default:
                return 3;
        }
    }

    private int rp(String str) {
        str.hashCode();
        switch (str) {
            case "underline":
                return 8;
            case "strikethrough":
                return 16;
            case "none":
            default:
                return Integer.MAX_VALUE;
        }
    }
}

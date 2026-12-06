package com.bytedance.adsdk.ugeno.DmF.IlO;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Bc.IlO;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import com.bytedance.adsdk.ugeno.Bc.tV;
import com.bytedance.adsdk.ugeno.Cc;
import com.bytedance.adsdk.ugeno.DmF.vCE.MY;
import com.bytedance.adsdk.ugeno.IlO;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends MY {
    private String Aw;
    private String BES;
    private String La;
    private IlO.C0211IlO NST;
    private boolean XvI;
    private int aP;
    private boolean ao;
    private int eDn;
    private String uF;

    public IlO(Context context) {
        super(context);
        this.La = "row";
    }

    @Override // com.bytedance.adsdk.ugeno.DmF.vCE.MY, com.bytedance.adsdk.ugeno.MY.EO
    public void MY() {
        super.MY();
        tV();
        ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) this.Cc).setGravity(17);
    }

    @Override // com.bytedance.adsdk.ugeno.MY.EO
    protected void BS() {
        super.BS();
        if (this.ao) {
            ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) this.Cc).setTextColor(this.aP);
        }
        if (this.XvI) {
            if (this.tf) {
                IlO(this.NST);
            } else {
                tV(this.eDn);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.MY.EO
    protected void ssS() {
        super.ssS();
        if (this.ao) {
            ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) this.Cc).setTextColor(this.eeU);
        }
        if (this.XvI) {
            if (this.tf) {
                IlO(this.tN);
            } else {
                tV(this.DM);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void MY(Drawable drawable) {
        byte b;
        if (drawable == null) {
            return;
        }
        String str = this.La;
        switch (str.hashCode()) {
            case -1781065991:
                b = !str.equals("column_reverse") ? (byte) -1 : (byte) 2;
                break;
            case -1354837162:
                if (str.equals("column")) {
                    b = 1;
                    break;
                }
                break;
            case -207799939:
                if (str.equals("row_reverse")) {
                    b = 0;
                    break;
                }
                break;
            case 113114:
                if (str.equals("row")) {
                    b = 3;
                    break;
                }
                break;
        }
        if (b == 0) {
            ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) this.Cc).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
            return;
        }
        if (b == 1) {
            ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) this.Cc).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        } else if (b == 2) {
            ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) this.Cc).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
        } else {
            ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) this.Cc).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    private void tV() {
        if (TextUtils.isEmpty(this.BES)) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) this.Cc).setCompoundDrawables(null, null, null, null);
        if (this.BES.startsWith("local://")) {
            try {
                MY(lEW.IlO(this.MY, tV.IlO(this.MY, this.BES.replace("local://", ""))));
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        Cc.IlO().MY().IlO(this.DmF, this.BES, new IlO.InterfaceC0215IlO() { // from class: com.bytedance.adsdk.ugeno.DmF.IlO.IlO.1
            @Override // com.bytedance.adsdk.ugeno.IlO.InterfaceC0215IlO
            public void IlO(final Bitmap bitmap) {
                if (bitmap == null) {
                    return;
                }
                lEW.IlO(new Runnable() { // from class: com.bytedance.adsdk.ugeno.DmF.IlO.IlO.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IlO.this.MY(new BitmapDrawable(IlO.this.MY.getResources(), bitmap));
                    }
                });
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.DmF.vCE.MY, com.bytedance.adsdk.ugeno.MY.EO
    public void IlO(String str, String str2) {
        super.IlO(str, str2);
        str.hashCode();
        switch (str) {
            case "direction":
                this.La = str2;
                break;
            case "highlightTextColor":
            case "highlightedTextColor":
                this.aP = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2);
                this.ao = true;
                break;
            case "image":
                this.BES = str2;
                break;
            case "highlightImage":
                this.Aw = str2;
                break;
            case "highlightBackgroundColor":
                if (com.bytedance.adsdk.ugeno.Bc.IlO.EO(str2)) {
                    this.tf = true;
                    this.NST = com.bytedance.adsdk.ugeno.Bc.IlO.MY(str2);
                } else {
                    this.eDn = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2);
                    this.tf = false;
                }
                this.XvI = true;
                break;
            case "highlightBackgroundImage":
                this.uF = str2;
                break;
        }
    }
}

package com.bytedance.adsdk.ugeno.IlO.IlO;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.Log;
import android.view.View;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends IlO {
    private Paint Bc;
    private float Cc;
    private PorterDuffXfermode DmF;
    private String EO;
    private Matrix EV;
    private LinearGradient NV;
    private Paint lEW;
    private float tV;
    private View vCE;

    public EO(com.bytedance.adsdk.ugeno.MY.EO eo, JSONObject jSONObject) {
        super(eo, jSONObject);
        this.vCE = this.MY.EV();
        Paint paint = new Paint();
        this.Bc = paint;
        paint.setAntiAlias(true);
        this.vCE.setLayerType(2, null);
        this.DmF = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.lEW = new Paint();
        this.EV = new Matrix();
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.IlO.IlO
    public void MY() {
        this.EO = this.IlO.optString("direction", "left");
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.IlO.IlO
    public void IlO(Canvas canvas) {
        EO(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.IlO.IlO
    public void MY(Canvas canvas) {
        EO(canvas);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void EO(Canvas canvas) {
        byte b;
        try {
            if (this.MY.uvo() > 0.0f) {
                int iUvo = (int) (this.tV * this.MY.uvo());
                int iUvo2 = (int) (this.Cc * this.MY.uvo());
                this.Bc.setXfermode(this.DmF);
                String str = this.EO;
                switch (str.hashCode()) {
                    case -1383228885:
                        b = !str.equals(ViewProps.BOTTOM) ? (byte) -1 : (byte) 2;
                        break;
                    case 115029:
                        if (str.equals("top")) {
                            b = 3;
                            break;
                        }
                        break;
                    case 3317767:
                        if (str.equals("left")) {
                            b = 1;
                            break;
                        }
                        break;
                    case 108511772:
                        if (str.equals("right")) {
                            b = 0;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                if (b == 0) {
                    float f = iUvo;
                    canvas.drawRect(f, 0.0f, this.tV, this.Cc, this.Bc);
                    this.EV.setTranslate(f, this.Cc);
                    this.NV.setLocalMatrix(this.EV);
                    this.lEW.setShader(this.NV);
                    if (this.MY.uvo() <= 1.0f && this.MY.uvo() > 0.9f) {
                        this.lEW.setAlpha((int) (255.0f - (this.MY.uvo() * 255.0f)));
                    }
                    canvas.drawRect(0.0f, 0.0f, f, this.Cc, this.lEW);
                    return;
                }
                if (b == 1) {
                    float f2 = iUvo;
                    canvas.drawRect(0.0f, 0.0f, this.tV - f2, this.Cc, this.Bc);
                    this.EV.setTranslate(this.tV - f2, 0.0f);
                    this.NV.setLocalMatrix(this.EV);
                    this.lEW.setShader(this.NV);
                    if (this.MY.uvo() <= 1.0f && this.MY.uvo() > 0.9f) {
                        this.lEW.setAlpha((int) (255.0f - (this.MY.uvo() * 255.0f)));
                    }
                    float f3 = this.tV;
                    canvas.drawRect(f3, this.Cc, f3 - f2, 0.0f, this.lEW);
                    return;
                }
                if (b == 2) {
                    float f4 = iUvo2;
                    canvas.drawRect(0.0f, f4, this.tV, this.Cc, this.Bc);
                    this.EV.setTranslate(0.0f, f4);
                    this.NV.setLocalMatrix(this.EV);
                    this.lEW.setShader(this.NV);
                    if (this.MY.uvo() <= 1.0f && this.MY.uvo() > 0.9f) {
                        this.lEW.setAlpha((int) (255.0f - (this.MY.uvo() * 255.0f)));
                    }
                    canvas.drawRect(0.0f, 0.0f, this.tV, f4, this.lEW);
                    return;
                }
                if (b != 3) {
                    return;
                }
                float f5 = iUvo2;
                canvas.drawRect(0.0f, 0.0f, this.tV, this.Cc - f5, this.Bc);
                this.EV.setTranslate(0.0f, this.Cc - f5);
                this.NV.setLocalMatrix(this.EV);
                this.lEW.setShader(this.NV);
                if (this.MY.uvo() <= 1.0f && this.MY.uvo() > 0.9f) {
                    this.lEW.setAlpha((int) (255.0f - (this.MY.uvo() * 255.0f)));
                }
                float f6 = this.tV;
                float f7 = this.Cc;
                canvas.drawRect(f6, f7, 0.0f, f7 - f5, this.lEW);
            }
        } catch (Throwable th) {
            Log.e("BaseEffectWrapper", th.getMessage());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.IlO.IlO
    public void IlO(int i, int i2) {
        this.tV = i;
        this.Cc = i2;
        String str = this.EO;
        str.hashCode();
        switch (str) {
            case "bottom":
                this.NV = new LinearGradient(0.0f, -this.Cc, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "top":
                this.NV = new LinearGradient(0.0f, this.Cc, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "left":
                this.NV = new LinearGradient(this.tV, 0.0f, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "right":
                this.NV = new LinearGradient(-this.tV, 0.0f, 0.0f, this.Cc, 0, -1, Shader.TileMode.CLAMP);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.IlO.IlO
    public List<PropertyValuesHolder> EO() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PropertyValuesHolder.ofFloat("rubIn", 0.0f, 1.0f));
        arrayList.add(PropertyValuesHolder.ofFloat(com.bytedance.adsdk.ugeno.IlO.tV.ALPHA.MY(), 0.0f, 1.0f));
        return arrayList;
    }
}

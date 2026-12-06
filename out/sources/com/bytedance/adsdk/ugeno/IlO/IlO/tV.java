package com.bytedance.adsdk.ugeno.IlO.IlO;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Bc.IlO;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class tV extends IlO {
    private static final float bWL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private static final float f5336cl;
    private static final float ea;
    private static final float zPa;
    private int Bc;
    private Path Cc;
    private float DmF;
    private int EO;
    private int EV;
    private int NV;
    private float cL;
    private Path hp;
    private int lEW;
    private boolean rp;
    private Paint tV;
    private IlO.C0211IlO vCE;

    static {
        float radians = (float) Math.toRadians(30.0d);
        bWL = radians;
        ea = (float) Math.tan(radians);
        zPa = (float) Math.cos(radians);
        f5336cl = (float) Math.sin(radians);
    }

    public tV(com.bytedance.adsdk.ugeno.MY.EO eo, JSONObject jSONObject) {
        super(eo, jSONObject);
        this.rp = true;
        Paint paint = new Paint();
        this.tV = paint;
        paint.setAntiAlias(true);
        this.Cc = new Path();
        this.DmF = this.MY.oeT();
        this.hp = new Path();
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.IlO.IlO
    public void MY() {
        this.EO = (int) lEW.IlO(this.MY.EV().getContext(), this.IlO.optInt("shineWidth", 30));
        String strOptString = this.IlO.optString("backgroundColor", "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))");
        String str = TextUtils.isEmpty(strOptString) ? "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))" : strOptString;
        if (str.startsWith("linear")) {
            this.vCE = com.bytedance.adsdk.ugeno.Bc.IlO.MY(str);
        } else {
            int iIlO = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str);
            this.Bc = iIlO;
            this.lEW = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(iIlO, 32);
            this.rp = false;
        }
        this.cL = zPa * this.EO;
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.IlO.IlO
    public void IlO(Canvas canvas) {
        EO(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.IlO.IlO
    public void MY(Canvas canvas) {
        EO(canvas);
    }

    private void EO(Canvas canvas) {
        LinearGradient linearGradient;
        try {
            if (this.MY.AK() > 0.0f) {
                int i = this.NV;
                float f = ea;
                float fAK = (i + (i * f)) * this.MY.AK();
                this.hp.reset();
                this.hp.moveTo(fAK, 0.0f);
                int i2 = this.EV;
                float f2 = fAK - (i2 * f);
                this.hp.lineTo(f2, i2);
                this.hp.lineTo(f2 + this.EO, this.EV);
                this.hp.lineTo(this.EO + fAK, 0.0f);
                this.hp.close();
                float f3 = this.cL;
                float f4 = zPa * f3;
                float f5 = f3 * f5336cl;
                if (this.rp && this.vCE != null) {
                    linearGradient = new LinearGradient(fAK, 0.0f, fAK + f4, f5, this.vCE.MY, (float[]) null, Shader.TileMode.CLAMP);
                } else {
                    int i3 = this.lEW;
                    linearGradient = new LinearGradient(fAK, 0.0f, fAK + f4, f5, new int[]{i3, this.Bc, i3}, (float[]) null, Shader.TileMode.CLAMP);
                }
                this.tV.setShader(linearGradient);
                Path path = this.Cc;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                canvas.drawPath(this.hp, this.tV);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.IlO.IlO
    public void IlO(int i, int i2) {
        this.NV = i;
        this.EV = i2;
        try {
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            Path path = this.Cc;
            float f = this.DmF;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.IlO.IlO
    public List<PropertyValuesHolder> EO() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(tV(), 0.0f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }
}

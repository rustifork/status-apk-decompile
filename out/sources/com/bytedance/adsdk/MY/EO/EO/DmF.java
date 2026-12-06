package com.bytedance.adsdk.MY.EO.EO;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.LongSparseArray;
import com.bytedance.adsdk.MY.AXM;
import com.bytedance.adsdk.MY.EO.IlO.EV;
import com.bytedance.adsdk.MY.EO.MY;
import com.bytedance.adsdk.MY.EO.MY.zPa;
import com.bytedance.adsdk.MY.IlO.MY.ea;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class DmF extends com.bytedance.adsdk.MY.EO.EO.IlO {
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> AXM;
    private final StringBuilder Bc;
    private final Matrix DmF;
    private final Paint EV;
    private final Paint NV;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Typeface, Typeface> OOq;
    private final List<IlO> bWL;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private final com.bytedance.adsdk.MY.Bc f5327cl;
    private final ea ea;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> es;
    private final LongSparseArray<String> hp;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> kBB;
    private final RectF lEW;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> oeT;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> pP;
    private final Map<com.bytedance.adsdk.MY.EO.tV, List<com.bytedance.adsdk.MY.IlO.IlO.tV>> rp;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> tl;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> vAh;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> xF;
    private final com.bytedance.adsdk.MY.DmF zPa;

    DmF(com.bytedance.adsdk.MY.DmF dmF, Cc cc) {
        super(dmF, cc);
        this.Bc = new StringBuilder(2);
        this.lEW = new RectF();
        this.DmF = new Matrix();
        int i = 1;
        this.NV = new Paint(i) { // from class: com.bytedance.adsdk.MY.EO.EO.DmF.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.EV = new Paint(i) { // from class: com.bytedance.adsdk.MY.EO.EO.DmF.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.rp = new HashMap();
        this.hp = new LongSparseArray<>();
        this.bWL = new ArrayList();
        this.zPa = dmF;
        this.f5327cl = cc.IlO();
        ea eaVarIlO = cc.es().IlO();
        this.ea = eaVarIlO;
        eaVarIlO.IlO(this);
        IlO(eaVarIlO);
        EV evXF = cc.xF();
        if (evXF != null && evXF.IlO != null) {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> IlO2 = evXF.IlO.IlO();
            this.cL = IlO2;
            IlO2.IlO(this);
            IlO(this.cL);
        }
        if (evXF != null && evXF.MY != null) {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> IlO3 = evXF.MY.IlO();
            this.xF = IlO3;
            IlO3.IlO(this);
            IlO(this.xF);
        }
        if (evXF != null && evXF.EO != null) {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO4 = evXF.EO.IlO();
            this.oeT = IlO4;
            IlO4.IlO(this);
            IlO(this.oeT);
        }
        if (evXF == null || evXF.tV == null) {
            return;
        }
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO5 = evXF.tV.IlO();
        this.kBB = IlO5;
        IlO5.IlO(this);
        IlO(this.kBB);
    }

    @Override // com.bytedance.adsdk.MY.EO.EO.IlO, com.bytedance.adsdk.MY.IlO.IlO.Cc
    public void IlO(RectF rectF, Matrix matrix, boolean z) {
        super.IlO(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.f5327cl.tV().width(), this.f5327cl.tV().height());
    }

    @Override // com.bytedance.adsdk.MY.EO.EO.IlO
    public void MY(Canvas canvas, Matrix matrix, int i) {
        super.MY(canvas, matrix, i);
        com.bytedance.adsdk.MY.EO.MY myBc = this.ea.Bc();
        com.bytedance.adsdk.MY.EO.EO eo = this.f5327cl.ea().get(myBc.MY);
        if (eo == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        IlO(myBc, matrix);
        if (this.zPa.pP()) {
            IlO(myBc, matrix, eo, canvas);
        } else {
            IlO(myBc, eo, canvas);
        }
        canvas.restore();
    }

    private void IlO(com.bytedance.adsdk.MY.EO.MY my, Matrix matrix) {
        com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> ilO = this.es;
        if (ilO != null) {
            this.NV.setColor(ilO.Bc().intValue());
        } else {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> ilO2 = this.cL;
            if (ilO2 != null) {
                this.NV.setColor(ilO2.Bc().intValue());
            } else {
                this.NV.setColor(my.lEW);
            }
        }
        com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> ilO3 = this.AXM;
        if (ilO3 != null) {
            this.EV.setColor(ilO3.Bc().intValue());
        } else {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> ilO4 = this.xF;
            if (ilO4 != null) {
                this.EV.setColor(ilO4.Bc().intValue());
            } else {
                this.EV.setColor(my.DmF);
            }
        }
        int iIntValue = ((this.tV.IlO() == null ? 100 : this.tV.IlO().Bc().intValue()) * 255) / 100;
        this.NV.setAlpha(iIntValue);
        this.EV.setAlpha(iIntValue);
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO5 = this.vAh;
        if (ilO5 != null) {
            this.EV.setStrokeWidth(ilO5.Bc().floatValue());
            return;
        }
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO6 = this.oeT;
        if (ilO6 != null) {
            this.EV.setStrokeWidth(ilO6.Bc().floatValue());
        } else {
            this.EV.setStrokeWidth(my.NV * com.bytedance.adsdk.MY.vCE.vCE.IlO());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void IlO(com.bytedance.adsdk.MY.EO.MY my, Matrix matrix, com.bytedance.adsdk.MY.EO.EO eo, Canvas canvas) {
        float fFloatValue;
        float fFloatValue2;
        int i;
        DmF dmF = this;
        com.bytedance.adsdk.MY.EO.MY my2 = my;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO = dmF.tl;
        if (ilO != null) {
            fFloatValue = ilO.Bc().floatValue();
        } else {
            fFloatValue = my2.EO;
        }
        float f = fFloatValue / 100.0f;
        float fIlO = com.bytedance.adsdk.MY.vCE.vCE.IlO(matrix);
        List<String> listIlO = dmF.IlO(my2.IlO);
        int size = listIlO.size();
        float f2 = my2.Cc / 10.0f;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO2 = dmF.pP;
        if (ilO2 != null) {
            fFloatValue2 = ilO2.Bc().floatValue();
        } else {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO3 = dmF.kBB;
            if (ilO3 != null) {
                fFloatValue2 = ilO3.Bc().floatValue();
            }
            float f3 = f2;
            int i2 = -1;
            i = 0;
            while (i < size) {
                List<IlO> listIlO2 = dmF.IlO(listIlO.get(i), my2.hp == null ? 0.0f : my2.hp.x, eo, f, f3, true);
                int i3 = 0;
                while (i3 < listIlO2.size()) {
                    IlO ilO4 = listIlO2.get(i3);
                    i2++;
                    canvas.save();
                    dmF.IlO(canvas, my2, i2, ilO4.MY);
                    float f4 = f;
                    com.bytedance.adsdk.MY.EO.MY my3 = my2;
                    float f5 = f3;
                    dmF.IlO(ilO4.IlO, my3, eo, canvas, fIlO, f4, f5);
                    f = f4;
                    canvas.restore();
                    i3++;
                    dmF = this;
                    f3 = f5;
                    my2 = my;
                }
                i++;
                dmF = this;
                f3 = f3;
                my2 = my;
            }
        }
        f2 += fFloatValue2;
        float f32 = f2;
        int i22 = -1;
        i = 0;
        while (i < size) {
        }
    }

    private void IlO(String str, com.bytedance.adsdk.MY.EO.MY my, com.bytedance.adsdk.MY.EO.EO eo, Canvas canvas, float f, float f2, float f3) {
        for (int i = 0; i < str.length(); i++) {
            com.bytedance.adsdk.MY.EO.tV tVVar = this.f5327cl.bWL().get(com.bytedance.adsdk.MY.EO.tV.IlO(str.charAt(i), eo.IlO(), eo.EO()));
            if (tVVar != null) {
                IlO(tVVar, f2, my, canvas);
                canvas.translate((((float) tVVar.MY()) * f2 * com.bytedance.adsdk.MY.vCE.vCE.IlO()) + f3, 0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void IlO(com.bytedance.adsdk.MY.EO.MY my, com.bytedance.adsdk.MY.EO.EO eo, Canvas canvas) {
        float fFloatValue;
        float fFloatValue2;
        int size;
        int i;
        Typeface typefaceIlO = IlO(eo);
        if (typefaceIlO != null) {
            String strMY = my.IlO;
            AXM axmKBB = this.zPa.kBB();
            if (axmKBB != null) {
                strMY = axmKBB.MY(DmF(), strMY);
            }
            this.NV.setTypeface(typefaceIlO);
            com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO = this.tl;
            if (ilO != null) {
                fFloatValue = ilO.Bc().floatValue();
            } else {
                fFloatValue = my.EO;
            }
            this.NV.setTextSize(com.bytedance.adsdk.MY.vCE.vCE.IlO() * fFloatValue);
            this.EV.setTypeface(this.NV.getTypeface());
            this.EV.setTextSize(this.NV.getTextSize());
            float f = my.Cc / 10.0f;
            com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO2 = this.pP;
            if (ilO2 != null) {
                fFloatValue2 = ilO2.Bc().floatValue();
            } else {
                com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO3 = this.kBB;
                if (ilO3 != null) {
                    fFloatValue2 = ilO3.Bc().floatValue();
                }
                float fIlO = ((f * com.bytedance.adsdk.MY.vCE.vCE.IlO()) * fFloatValue) / 100.0f;
                List<String> listIlO = IlO(strMY);
                size = listIlO.size();
                i = 0;
                int i2 = -1;
                while (i < size) {
                    com.bytedance.adsdk.MY.EO.EO eo2 = eo;
                    List<IlO> listIlO2 = IlO(listIlO.get(i), my.hp == null ? 0.0f : my.hp.x, eo2, 0.0f, fIlO, false);
                    for (int i3 = 0; i3 < listIlO2.size(); i3++) {
                        IlO ilO4 = listIlO2.get(i3);
                        i2++;
                        canvas.save();
                        IlO(canvas, my, i2, ilO4.MY);
                        IlO(ilO4.IlO, my, canvas, fIlO);
                        canvas.restore();
                    }
                    i++;
                    eo = eo2;
                }
            }
            f += fFloatValue2;
            float fIlO2 = ((f * com.bytedance.adsdk.MY.vCE.vCE.IlO()) * fFloatValue) / 100.0f;
            List<String> listIlO3 = IlO(strMY);
            size = listIlO3.size();
            i = 0;
            int i22 = -1;
            while (i < size) {
            }
        }
    }

    private void IlO(Canvas canvas, com.bytedance.adsdk.MY.EO.MY my, int i, float f) {
        PointF pointF = my.rp;
        PointF pointF2 = my.hp;
        float fIlO = com.bytedance.adsdk.MY.vCE.vCE.IlO();
        float f2 = (i * my.vCE * fIlO) + (pointF == null ? 0.0f : (my.vCE * 0.6f * fIlO) + pointF.y);
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = AnonymousClass3.IlO[my.tV.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, f2);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, f2);
        } else {
            if (i2 != 3) {
                return;
            }
            canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f2);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.MY.EO.EO.DmF$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[MY.IlO.values().length];
            IlO = iArr;
            try {
                iArr[MY.IlO.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[MY.IlO.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IlO[MY.IlO.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private Typeface IlO(com.bytedance.adsdk.MY.EO.EO eo) {
        Typeface typefaceBc;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Typeface, Typeface> ilO = this.OOq;
        if (ilO != null && (typefaceBc = ilO.Bc()) != null) {
            return typefaceBc;
        }
        Typeface typefaceIlO = this.zPa.IlO(eo);
        return typefaceIlO != null ? typefaceIlO : eo.tV();
    }

    private List<String> IlO(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private void IlO(String str, com.bytedance.adsdk.MY.EO.MY my, Canvas canvas, float f) {
        int length = 0;
        while (length < str.length()) {
            String strIlO = IlO(str, length);
            length += strIlO.length();
            IlO(strIlO, my, canvas);
            canvas.translate(this.NV.measureText(strIlO) + f, 0.0f);
        }
    }

    private List<IlO> IlO(String str, float f, com.bytedance.adsdk.MY.EO.EO eo, float f2, float f3, boolean z) {
        float fMeasureText;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z) {
                com.bytedance.adsdk.MY.EO.tV tVVar = this.f5327cl.bWL().get(com.bytedance.adsdk.MY.EO.tV.IlO(cCharAt, eo.IlO(), eo.EO()));
                if (tVVar != null) {
                    fMeasureText = ((float) tVVar.MY()) * f2 * com.bytedance.adsdk.MY.vCE.vCE.IlO();
                }
            } else {
                fMeasureText = this.NV.measureText(str.substring(i4, i4 + 1));
            }
            float f7 = fMeasureText + f3;
            if (cCharAt == ' ') {
                z2 = true;
                f6 = f7;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f5 = f7;
            } else {
                f5 += f7;
            }
            f4 += f7;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                IlO ilOMY = MY(i);
                if (i3 == i2) {
                    ilOMY.IlO(str.substring(i2, i4).trim(), (f4 - f7) - ((r9.length() - r7.length()) * f6));
                    i2 = i4;
                    i3 = i2;
                    f4 = f7;
                    f5 = f4;
                } else {
                    ilOMY.IlO(str.substring(i2, i3 - 1).trim(), ((f4 - f5) - ((r7.length() - r13.length()) * f6)) - f6);
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            MY(i).IlO(str.substring(i2), f4);
        }
        return this.bWL.subList(0, i);
    }

    private IlO MY(int i) {
        for (int size = this.bWL.size(); size < i; size++) {
            this.bWL.add(new IlO());
        }
        return this.bWL.get(i - 1);
    }

    private void IlO(com.bytedance.adsdk.MY.EO.tV tVVar, float f, com.bytedance.adsdk.MY.EO.MY my, Canvas canvas) {
        List<com.bytedance.adsdk.MY.IlO.IlO.tV> listIlO = IlO(tVVar);
        for (int i = 0; i < listIlO.size(); i++) {
            Path pathTV = listIlO.get(i).tV();
            pathTV.computeBounds(this.lEW, false);
            this.DmF.reset();
            this.DmF.preTranslate(0.0f, (-my.Bc) * com.bytedance.adsdk.MY.vCE.vCE.IlO());
            this.DmF.preScale(f, f);
            pathTV.transform(this.DmF);
            if (my.EV) {
                IlO(pathTV, this.NV, canvas);
                IlO(pathTV, this.EV, canvas);
            } else {
                IlO(pathTV, this.EV, canvas);
                IlO(pathTV, this.NV, canvas);
            }
        }
    }

    private void IlO(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void IlO(String str, com.bytedance.adsdk.MY.EO.MY my, Canvas canvas) {
        if (my.EV) {
            IlO(str, this.NV, canvas);
            IlO(str, this.EV, canvas);
        } else {
            IlO(str, this.EV, canvas);
            IlO(str, this.NV, canvas);
        }
    }

    private void IlO(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private List<com.bytedance.adsdk.MY.IlO.IlO.tV> IlO(com.bytedance.adsdk.MY.EO.tV tVVar) {
        if (this.rp.containsKey(tVVar)) {
            return this.rp.get(tVVar);
        }
        List<zPa> listIlO = tVVar.IlO();
        int size = listIlO.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new com.bytedance.adsdk.MY.IlO.IlO.tV(this.zPa, this, listIlO.get(i), this.f5327cl));
        }
        this.rp.put(tVVar, arrayList);
        return arrayList;
    }

    private String IlO(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!EO(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.hp.indexOfKey(j) >= 0) {
            return this.hp.get(j);
        }
        this.Bc.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.Bc.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.Bc.toString();
        this.hp.put(j, string);
        return string;
    }

    private boolean EO(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 8 || Character.getType(i) == 19;
    }

    private static class IlO {
        private String IlO;
        private float MY;

        private IlO() {
            this.IlO = "";
            this.MY = 0.0f;
        }

        void IlO(String str, float f) {
            this.IlO = str;
            this.MY = f;
        }
    }
}

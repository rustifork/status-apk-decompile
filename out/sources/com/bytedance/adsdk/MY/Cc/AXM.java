package com.bytedance.adsdk.MY.Cc;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes9.dex */
class AXM {
    private static final Interpolator IlO = new LinearInterpolator();
    private static SparseArray<WeakReference<Interpolator>> MY;

    AXM() {
    }

    private static SparseArray<WeakReference<Interpolator>> IlO() {
        if (MY == null) {
            MY = new SparseArray<>();
        }
        return MY;
    }

    private static WeakReference<Interpolator> IlO(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (AXM.class) {
            weakReference = IlO().get(i);
        }
        return weakReference;
    }

    private static void IlO(int i, WeakReference<Interpolator> weakReference) {
        synchronized (AXM.class) {
            MY.put(i, weakReference);
        }
    }

    static <T> com.bytedance.adsdk.MY.Bc.IlO<T> IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc, float f, HSR<T> hsr, boolean z, boolean z2) throws IOException {
        if (z && z2) {
            return MY(bc, jsonReader, f, hsr);
        }
        if (z) {
            return IlO(bc, jsonReader, f, hsr);
        }
        return IlO(jsonReader, f, hsr);
    }

    private static <T> com.bytedance.adsdk.MY.Bc.IlO<T> IlO(com.bytedance.adsdk.MY.Bc bc, JsonReader jsonReader, float f, HSR<T> hsr) throws IOException {
        Interpolator interpolatorIlO;
        jsonReader.beginObject();
        PointF pointFMY = null;
        T tMY = null;
        T tMY2 = null;
        PointF pointFMY2 = null;
        PointF pointFMY3 = null;
        float fNextDouble = 0.0f;
        boolean z = false;
        PointF pointFMY4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "e":
                    tMY = hsr.MY(jsonReader, f);
                    break;
                case "h":
                    if (jsonReader.nextInt() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                    break;
                case "i":
                    pointFMY4 = xF.MY(jsonReader, 1.0f);
                    break;
                case "o":
                    pointFMY = xF.MY(jsonReader, 1.0f);
                    break;
                case "s":
                    tMY2 = hsr.MY(jsonReader, f);
                    break;
                case "t":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "ti":
                    pointFMY3 = xF.MY(jsonReader, f);
                    break;
                case "to":
                    pointFMY2 = xF.MY(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (!z) {
            if (pointFMY != null && pointFMY4 != null) {
                interpolatorIlO = IlO(pointFMY, pointFMY4);
            }
            com.bytedance.adsdk.MY.Bc.IlO<T> ilO = new com.bytedance.adsdk.MY.Bc.IlO<>(bc, tMY2, tMY, interpolatorIlO, fNextDouble, null);
            ilO.lEW = pointFMY2;
            ilO.DmF = pointFMY3;
            return ilO;
        }
        tMY = tMY2;
        interpolatorIlO = IlO;
        com.bytedance.adsdk.MY.Bc.IlO<T> ilO2 = new com.bytedance.adsdk.MY.Bc.IlO<>(bc, tMY2, tMY, interpolatorIlO, fNextDouble, null);
        ilO2.lEW = pointFMY2;
        ilO2.DmF = pointFMY3;
        return ilO2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:127:0x024a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x025c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static <T> com.bytedance.adsdk.MY.Bc.IlO<T> MY(com.bytedance.adsdk.MY.Bc bc, JsonReader jsonReader, float f, HSR<T> hsr) throws IOException {
        Interpolator interpolatorIlO;
        Interpolator interpolatorIlO2;
        T t;
        Interpolator interpolator;
        Interpolator interpolatorIlO3;
        PointF pointF;
        PointF pointF2;
        com.bytedance.adsdk.MY.Bc.IlO<T> ilO;
        T t2;
        String str;
        float f2;
        float fNextDouble;
        jsonReader.beginObject();
        boolean z = false;
        PointF pointFMY = null;
        PointF pointFMY2 = null;
        PointF pointF3 = null;
        T tMY = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointFMY3 = null;
        PointF pointFMY4 = null;
        float fNextDouble2 = 0.0f;
        T tMY2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b = -1;
            switch (strNextName.hashCode()) {
                case 101:
                    if (strNextName.equals("e")) {
                        b = 0;
                    }
                    break;
                case 104:
                    if (strNextName.equals("h")) {
                        b = 1;
                    }
                    break;
                case 105:
                    if (strNextName.equals("i")) {
                        b = 2;
                    }
                    break;
                case 111:
                    if (strNextName.equals("o")) {
                        b = 3;
                    }
                    break;
                case CUSTOM_ACTION_15_VALUE:
                    if (strNextName.equals("s")) {
                        b = 4;
                    }
                    break;
                case 116:
                    if (strNextName.equals("t")) {
                        b = 5;
                    }
                    break;
                case 3701:
                    if (strNextName.equals("ti")) {
                        b = 6;
                    }
                    break;
                case 3707:
                    if (strNextName.equals("to")) {
                        b = 7;
                    }
                    break;
            }
            String str2 = VastAttributes.VERTICAL_POSITION;
            switch (b) {
                case 0:
                    tMY2 = hsr.MY(jsonReader, f);
                    continue;
                case 1:
                    t2 = tMY;
                    z = jsonReader.nextInt() == 1;
                    break;
                case 2:
                    boolean z2 = z;
                    t2 = tMY;
                    if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        jsonReader.beginObject();
                        float f3 = 0.0f;
                        float fNextDouble3 = 0.0f;
                        float fNextDouble4 = 0.0f;
                        float fNextDouble5 = 0.0f;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            if (strNextName2.equals(VastAttributes.HORIZONTAL_POSITION)) {
                                if (jsonReader.peek() == JsonToken.NUMBER) {
                                    str = str2;
                                    fNextDouble4 = (float) jsonReader.nextDouble();
                                    f3 = fNextDouble4;
                                } else {
                                    str = str2;
                                    jsonReader.beginArray();
                                    float fNextDouble6 = (float) jsonReader.nextDouble();
                                    if (jsonReader.peek() == JsonToken.NUMBER) {
                                        f2 = fNextDouble6;
                                        fNextDouble = (float) jsonReader.nextDouble();
                                    } else {
                                        f2 = fNextDouble6;
                                        fNextDouble = f2;
                                    }
                                    jsonReader.endArray();
                                    f3 = f2;
                                    fNextDouble4 = fNextDouble;
                                }
                                str2 = str;
                            } else if (strNextName2.equals(str2)) {
                                if (jsonReader.peek() == JsonToken.NUMBER) {
                                    fNextDouble5 = (float) jsonReader.nextDouble();
                                    fNextDouble3 = fNextDouble5;
                                } else {
                                    jsonReader.beginArray();
                                    fNextDouble3 = (float) jsonReader.nextDouble();
                                    fNextDouble5 = jsonReader.peek() == JsonToken.NUMBER ? (float) jsonReader.nextDouble() : fNextDouble3;
                                    jsonReader.endArray();
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        PointF pointF7 = new PointF(f3, fNextDouble3);
                        pointF6 = new PointF(fNextDouble4, fNextDouble5);
                        jsonReader.endObject();
                        pointF5 = pointF7;
                    } else {
                        pointFMY2 = xF.MY(jsonReader, f);
                    }
                    z = z2;
                    break;
                case 3:
                    boolean z3 = z;
                    if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        jsonReader.beginObject();
                        float fNextDouble7 = 0.0f;
                        float fNextDouble8 = 0.0f;
                        float fNextDouble9 = 0.0f;
                        float fNextDouble10 = 0.0f;
                        while (jsonReader.hasNext()) {
                            T t3 = tMY;
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.hashCode();
                            if (strNextName3.equals(VastAttributes.HORIZONTAL_POSITION)) {
                                if (jsonReader.peek() == JsonToken.NUMBER) {
                                    fNextDouble9 = (float) jsonReader.nextDouble();
                                    fNextDouble7 = fNextDouble9;
                                } else {
                                    jsonReader.beginArray();
                                    fNextDouble7 = (float) jsonReader.nextDouble();
                                    fNextDouble9 = jsonReader.peek() == JsonToken.NUMBER ? (float) jsonReader.nextDouble() : fNextDouble7;
                                    jsonReader.endArray();
                                }
                            } else if (strNextName3.equals(VastAttributes.VERTICAL_POSITION)) {
                                if (jsonReader.peek() == JsonToken.NUMBER) {
                                    fNextDouble10 = (float) jsonReader.nextDouble();
                                    fNextDouble8 = fNextDouble10;
                                } else {
                                    jsonReader.beginArray();
                                    fNextDouble8 = (float) jsonReader.nextDouble();
                                    fNextDouble10 = jsonReader.peek() == JsonToken.NUMBER ? (float) jsonReader.nextDouble() : fNextDouble8;
                                    jsonReader.endArray();
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                            tMY = t3;
                        }
                        PointF pointF8 = new PointF(fNextDouble7, fNextDouble8);
                        PointF pointF9 = new PointF(fNextDouble9, fNextDouble10);
                        jsonReader.endObject();
                        pointF3 = pointF8;
                        pointF4 = pointF9;
                    } else {
                        pointFMY = xF.MY(jsonReader, f);
                    }
                    z = z3;
                    continue;
                case 4:
                    tMY = hsr.MY(jsonReader, f);
                    continue;
                case 5:
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    continue;
                case 6:
                    pointFMY4 = xF.MY(jsonReader, f);
                    continue;
                case 7:
                    pointFMY3 = xF.MY(jsonReader, f);
                    continue;
                default:
                    jsonReader.skipValue();
                    continue;
            }
            tMY = t2;
        }
        boolean z4 = z;
        T t4 = tMY;
        jsonReader.endObject();
        if (z4) {
            tMY2 = t4;
        } else {
            if (pointFMY != null && pointFMY2 != null) {
                interpolatorIlO3 = IlO(pointFMY, pointFMY2);
                interpolator = interpolatorIlO3;
                t = tMY2;
                interpolatorIlO = null;
                interpolatorIlO2 = null;
                if (interpolatorIlO != null) {
                    pointF = pointFMY3;
                    pointF2 = pointFMY4;
                    ilO = new com.bytedance.adsdk.MY.Bc.IlO<>(bc, t4, t, interpolator, fNextDouble2, null);
                }
                ilO.lEW = pointF;
                ilO.DmF = pointF2;
                return ilO;
            }
            if (pointF3 != null && pointF4 != null && pointF5 != null && pointF6 != null) {
                interpolatorIlO = IlO(pointF3, pointF5);
                interpolatorIlO2 = IlO(pointF4, pointF6);
                t = tMY2;
                interpolator = null;
                if (interpolatorIlO != null && interpolatorIlO2 != null) {
                    pointF2 = pointFMY4;
                    pointF = pointFMY3;
                    ilO = new com.bytedance.adsdk.MY.Bc.IlO<>(bc, t4, t, interpolatorIlO, interpolatorIlO2, fNextDouble2, null);
                } else {
                    pointF = pointFMY3;
                    pointF2 = pointFMY4;
                    ilO = new com.bytedance.adsdk.MY.Bc.IlO<>(bc, t4, t, interpolator, fNextDouble2, null);
                }
                ilO.lEW = pointF;
                ilO.DmF = pointF2;
                return ilO;
            }
        }
        interpolatorIlO3 = IlO;
        interpolator = interpolatorIlO3;
        t = tMY2;
        interpolatorIlO = null;
        interpolatorIlO2 = null;
        if (interpolatorIlO != null) {
        }
        ilO.lEW = pointF;
        ilO.DmF = pointF2;
        return ilO;
    }

    private static Interpolator IlO(PointF pointF, PointF pointF2) {
        Interpolator linearInterpolator;
        pointF.x = com.bytedance.adsdk.MY.vCE.Cc.MY(pointF.x, -1.0f, 1.0f);
        pointF.y = com.bytedance.adsdk.MY.vCE.Cc.MY(pointF.y, -100.0f, 100.0f);
        pointF2.x = com.bytedance.adsdk.MY.vCE.Cc.MY(pointF2.x, -1.0f, 1.0f);
        pointF2.y = com.bytedance.adsdk.MY.vCE.Cc.MY(pointF2.y, -100.0f, 100.0f);
        int iIlO = com.bytedance.adsdk.MY.vCE.vCE.IlO(pointF.x, pointF.y, pointF2.x, pointF2.y);
        WeakReference<Interpolator> weakReferenceIlO = com.bytedance.adsdk.MY.Cc.IlO() ? null : IlO(iIlO);
        Interpolator interpolator = weakReferenceIlO != null ? weakReferenceIlO.get() : null;
        if (weakReferenceIlO != null && interpolator != null) {
            return interpolator;
        }
        try {
            linearInterpolator = com.bytedance.adsdk.MY.cl.IlO(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            if ("The Path cannot loop back on itself.".equals(e.getMessage())) {
                linearInterpolator = com.bytedance.adsdk.MY.cl.IlO(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
            } else {
                linearInterpolator = new LinearInterpolator();
            }
        }
        if (!com.bytedance.adsdk.MY.Cc.IlO()) {
            try {
                IlO(iIlO, (WeakReference<Interpolator>) new WeakReference(linearInterpolator));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return linearInterpolator;
    }

    private static <T> com.bytedance.adsdk.MY.Bc.IlO<T> IlO(JsonReader jsonReader, float f, HSR<T> hsr) throws IOException {
        return new com.bytedance.adsdk.MY.Bc.IlO<>(hsr.MY(jsonReader, f));
    }
}

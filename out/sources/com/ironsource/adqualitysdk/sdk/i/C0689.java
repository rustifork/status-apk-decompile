package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.Settings;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ڽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0689 implements InterfaceC0772 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Context f1825;

    public C0689(Context context) {
        this.f1825 = context;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0772
    public final String getName() {
        return StringFog.decrypt("jqbI/WPAUxKNr/P5e9pTEg==\n", "7MOgnBWpPGA=\n");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(37:6|(1:8)|(1:10)|11|84|(3:13|90|14)(1:18)|(1:20)|(1:22)|(1:24)|25|26|86|27|28|31|(1:33)(4:34|(4:37|(3:93|39|96)(1:95)|94|35)|92|40)|41|(1:44)|45|(1:47)|48|82|49|(1:51)(13:52|(1:58)|(1:60)(1:61)|62|(1:64)(1:65)|88|66|(1:68)|69|(1:71)|72|75|76)|54|(2:56|58)|(0)(0)|62|(0)(0)|88|66|(0)|69|(0)|72|75|76) */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01e3, code lost:
    
        r2 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt("nWU=\n", "5hgDxYljxak=\n");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0153 A[Catch: Exception -> 0x015c, TRY_LEAVE, TryCatch #0 {Exception -> 0x015c, blocks: (B:49:0x013d, B:52:0x0153), top: B:82:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b1 A[Catch: Exception -> 0x01e3, TryCatch #4 {Exception -> 0x01e3, blocks: (B:66:0x0188, B:68:0x01b1, B:69:0x01c1, B:71:0x01ce, B:72:0x01de), top: B:88:0x0188 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ce A[Catch: Exception -> 0x01e3, TryCatch #4 {Exception -> 0x01e3, blocks: (B:66:0x0188, B:68:0x01b1, B:69:0x01c1, B:71:0x01ce, B:72:0x01de), top: B:88:0x0188 }] */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.hardware.Sensor] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.os.HandlerThread] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.os.HandlerThread] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.hardware.SensorManager] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.hardware.SensorManager] */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean] */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0772
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1084 mo10982() throws Throwable {
        int i;
        HandlerThread handlerThread;
        Sensor sensor;
        float size;
        Float fValueOf;
        Float fValueOf2;
        int i2;
        ArrayList arrayList = new ArrayList();
        ?? IsEmpty = (SensorManager) this.f1825.getSystemService(StringFog.decrypt("1Irtu+Yx\n", "p++DyIlDKCc=\n"));
        if (IsEmpty == 0) {
            arrayList.add(60);
            return new C1084(false, arrayList, null, StringFog.decrypt("jkvou13FnmOzT+GtQJembLxY56Fe1rFuuA==\n", "3S6GyDK30wI=\n"));
        }
        Sensor defaultSensor = IsEmpty.getDefaultSensor(1);
        Sensor defaultSensor2 = IsEmpty.getDefaultSensor(4);
        Sensor defaultSensor3 = IsEmpty.getDefaultSensor(6);
        ?? defaultSensor4 = IsEmpty.getDefaultSensor(2);
        if (defaultSensor2 == null) {
            arrayList.add(61);
        }
        if (defaultSensor3 == null) {
            arrayList.add(62);
        }
        CopyOnWriteArrayList<float[]> copyOnWriteArrayList = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        float[] fArr = {Float.NaN};
        CountDownLatch countDownLatch = new CountDownLatch(1);
        HandlerThread handlerThread2 = new HandlerThread(StringFog.decrypt("ZlvvRBjbdXdFUtRAAMF1d3df6lUC12g=\n", "JD6HJW6yGgU=\n"));
        handlerThread2.start();
        Handler handler = new Handler(handlerThread2.getLooper());
        C0711 c0711 = new C0711(copyOnWriteArrayList, copyOnWriteArrayList2, new float[]{Float.NaN}, fArr);
        try {
            if (defaultSensor != null) {
                i = 0;
                try {
                    IsEmpty.registerListener(c0711, defaultSensor, 0, handler);
                } catch (InterruptedException unused) {
                    handlerThread = handlerThread2;
                    sensor = defaultSensor;
                    Thread.currentThread().interrupt();
                    IsEmpty.unregisterListener(c0711);
                    defaultSensor4 = handlerThread;
                    defaultSensor4.quitSafely();
                    double dM10981 = m10981(copyOnWriteArrayList);
                    IsEmpty = copyOnWriteArrayList.isEmpty();
                    if (IsEmpty == 0) {
                    }
                    if (copyOnWriteArrayList.isEmpty()) {
                        arrayList.add(60);
                    }
                    if (size > 0.9f) {
                    }
                    double dM109812 = m10981(copyOnWriteArrayList2);
                    i2 = Settings.System.getInt(this.f1825.getContentResolver(), StringFog.decrypt("Iwus+b0kbSgiAbn0rCRXOSM=\n", "UGjenNhKMko=\n"), -1);
                    if (i2 < 0) {
                    }
                    fValueOf = null;
                    if (fValueOf != null) {
                    }
                    if (defaultSensor3 != null) {
                    }
                    if (Float.isNaN(fArr[0])) {
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(StringFog.decrypt("3b5Op+Dd2ubRuFmn/u7J+9W8Q6Hp\n", "vN0twoy4qIk=\n"), dM10981);
                    jSONObject.put(StringFog.decrypt("lbDHzpOgIpSXn9TTiaIjh5c=\n", "8sm1oeDDTeQ=\n"), dM109812);
                    jSONObject.put(StringFog.decrypt("O9SBDKVatXku36ECnFyu\n", "QbHzY+g1wRA=\n"), size);
                    if (fValueOf != null) {
                    }
                    jSONObject.put(StringFog.decrypt("4YrZnEO0b7H8mc8=\n", "ieuqzDHRHMI=\n"), z);
                    if (fValueOf2 != null) {
                    }
                    String strDecrypt = jSONObject.toString();
                    return new C1084(arrayList.isEmpty(), arrayList, strDecrypt, null);
                } catch (Throwable th) {
                    th = th;
                    defaultSensor4 = handlerThread2;
                    IsEmpty.unregisterListener(c0711);
                    defaultSensor4.quitSafely();
                    throw th;
                }
            } else {
                i = 0;
            }
            if (defaultSensor2 != null) {
                IsEmpty.registerListener(c0711, defaultSensor2, i, handler);
            }
            if (defaultSensor3 != null) {
                IsEmpty.registerListener(c0711, defaultSensor3, i, handler);
            }
            if (defaultSensor4 != 0) {
                IsEmpty.registerListener(c0711, defaultSensor4, i, handler);
            }
            handlerThread = handlerThread2;
            sensor = defaultSensor;
            try {
                handler.postDelayed(new RunnableC0700(countDownLatch), 500L);
                countDownLatch.await(600L, TimeUnit.MILLISECONDS);
                IsEmpty.unregisterListener(c0711);
                defaultSensor4 = handlerThread;
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
                IsEmpty.unregisterListener(c0711);
                defaultSensor4 = handlerThread;
            }
            defaultSensor4.quitSafely();
            double dM109813 = m10981(copyOnWriteArrayList);
            IsEmpty = copyOnWriteArrayList.isEmpty();
            if (IsEmpty == 0) {
                size = 0.0f;
            } else {
                int i3 = 0;
                for (float[] fArr2 : copyOnWriteArrayList) {
                    if (Math.abs(fArr2[2]) + Math.abs(fArr2[1]) + Math.abs(fArr2[0]) < 0.05f) {
                        i3++;
                    }
                }
                size = i3 / copyOnWriteArrayList.size();
            }
            if (copyOnWriteArrayList.isEmpty() && sensor != null) {
                arrayList.add(60);
            }
            if (size > 0.9f) {
                arrayList.add(63);
            }
            double dM1098122 = m10981(copyOnWriteArrayList2);
            try {
                i2 = Settings.System.getInt(this.f1825.getContentResolver(), StringFog.decrypt("Iwus+b0kbSgiAbn0rCRXOSM=\n", "UGjenNhKMko=\n"), -1);
            } catch (Exception unused3) {
            }
            if (i2 < 0) {
                fValueOf = Float.valueOf(i2 / 255.0f);
                if (fValueOf != null && fValueOf.floatValue() == 0.0f) {
                    arrayList.add(64);
                }
                boolean z = defaultSensor3 != null;
                fValueOf2 = Float.isNaN(fArr[0]) ? null : Float.valueOf(fArr[0]);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(StringFog.decrypt("3b5Op+Dd2ubRuFmn/u7J+9W8Q6Hp\n", "vN0twoy4qIk=\n"), dM109813);
                jSONObject2.put(StringFog.decrypt("lbDHzpOgIpSXn9TTiaIjh5c=\n", "8sm1oeDDTeQ=\n"), dM1098122);
                jSONObject2.put(StringFog.decrypt("O9SBDKVatXku36ECnFyu\n", "QbHzY+g1wRA=\n"), size);
                if (fValueOf != null) {
                    jSONObject2.put(StringFog.decrypt("yhr8n0jx9oDbGw==\n", "qGiV+CCFmOU=\n"), fValueOf.floatValue());
                }
                jSONObject2.put(StringFog.decrypt("4YrZnEO0b7H8mc8=\n", "ieuqzDHRHMI=\n"), z);
                if (fValueOf2 != null) {
                    jSONObject2.put(StringFog.decrypt("EQLjKTRw6O86CuErNVf1/hkN4zM5\n", "fGOER1EEgYw=\n"), fValueOf2.floatValue());
                }
                String strDecrypt2 = jSONObject2.toString();
                return new C1084(arrayList.isEmpty(), arrayList, strDecrypt2, null);
            }
            fValueOf = null;
            if (fValueOf != null) {
                arrayList.add(64);
            }
            if (defaultSensor3 != null) {
            }
            if (Float.isNaN(fArr[0])) {
            }
            JSONObject jSONObject22 = new JSONObject();
            jSONObject22.put(StringFog.decrypt("3b5Op+Dd2ubRuFmn/u7J+9W8Q6Hp\n", "vN0twoy4qIk=\n"), dM109813);
            jSONObject22.put(StringFog.decrypt("lbDHzpOgIpSXn9TTiaIjh5c=\n", "8sm1oeDDTeQ=\n"), dM1098122);
            jSONObject22.put(StringFog.decrypt("O9SBDKVatXku36ECnFyu\n", "QbHzY+g1wRA=\n"), size);
            if (fValueOf != null) {
            }
            jSONObject22.put(StringFog.decrypt("4YrZnEO0b7H8mc8=\n", "ieuqzDHRHMI=\n"), z);
            if (fValueOf2 != null) {
            }
            String strDecrypt22 = jSONObject22.toString();
            return new C1084(arrayList.isEmpty(), arrayList, strDecrypt22, null);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static double m10981(CopyOnWriteArrayList copyOnWriteArrayList) {
        if (copyOnWriteArrayList.size() < 2) {
            return 0.0d;
        }
        double size = 0.0d;
        for (int i = 0; i <= 2; i++) {
            Iterator it = copyOnWriteArrayList.iterator();
            double d = 0.0d;
            while (it.hasNext()) {
                d += (double) ((float[]) it.next())[i];
            }
            double size2 = d / ((double) copyOnWriteArrayList.size());
            Iterator it2 = copyOnWriteArrayList.iterator();
            double d2 = 0.0d;
            while (it2.hasNext()) {
                double d3 = ((double) ((float[]) it2.next())[i]) - size2;
                d2 += d3 * d3;
            }
            size += d2 / ((double) copyOnWriteArrayList.size());
        }
        return size / 3.0d;
    }
}

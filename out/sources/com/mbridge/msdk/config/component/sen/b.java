package com.mbridge.msdk.config.component.sen;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.facebook.react.uimanager.ViewProps;
import com.mbridge.msdk.foundation.controller.c;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: NativeSensorEventPublisher.java */
/* JADX INFO: loaded from: classes13.dex */
public class b {
    private final ArrayList<com.mbridge.msdk.config.component.sen.a> b = new ArrayList<>();
    private final SensorEventListener c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SensorManager f7127a = (SensorManager) c.n().d().getSystemService("sensor");

    /* JADX INFO: compiled from: NativeSensorEventPublisher.java */
    class a implements SensorEventListener {
        a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            String lowerCase = sensorEvent.sensor.getName().toLowerCase();
            float[] fArr = sensorEvent.values;
            HashMap map = new HashMap();
            map.put(com.mbridge.msdk.config.component.common.util.c.c("type"), "accelerometer");
            map.put(com.mbridge.msdk.config.component.common.util.c.c(VastAttributes.HORIZONTAL_POSITION), String.valueOf(fArr[0]));
            map.put(com.mbridge.msdk.config.component.common.util.c.c(VastAttributes.VERTICAL_POSITION), String.valueOf(fArr[1]));
            map.put(com.mbridge.msdk.config.component.common.util.c.c("z"), String.valueOf(fArr[2]));
            float[] fArr2 = new float[3];
            float[] fArr3 = new float[3];
            float[] fArr4 = new float[3];
            float[] fArr5 = new float[9];
            float[] fArr6 = new float[9];
            if (sensorEvent.sensor.getType() == 1) {
                float[] fArr7 = sensorEvent.values;
                System.arraycopy(fArr7, 0, fArr2, 0, fArr7.length);
            } else if (sensorEvent.sensor.getType() == 2) {
                float[] fArr8 = sensorEvent.values;
                System.arraycopy(fArr8, 0, fArr3, 0, fArr8.length);
            }
            if (lowerCase.contains("accelerometer")) {
                if (SensorManager.getRotationMatrix(fArr5, fArr6, fArr2, fArr3)) {
                    SensorManager.getOrientation(fArr5, fArr4);
                    Math.toDegrees(fArr4[0]);
                    float degrees = (float) Math.toDegrees(fArr4[1]);
                    float degrees2 = (float) Math.toDegrees(fArr4[2]);
                    float f = fArr[0];
                    float f2 = fArr[1];
                    float f3 = fArr[2];
                    double dSqrt = Math.sqrt((f * f) + (f2 * f2) + (f3 * f3));
                    map.put(com.mbridge.msdk.config.component.common.util.c.c("tileX"), String.valueOf(degrees));
                    map.put(com.mbridge.msdk.config.component.common.util.c.c("tileY"), String.valueOf(degrees2));
                    map.put(com.mbridge.msdk.config.component.common.util.c.c("magnitude"), String.valueOf(dSqrt));
                }
                map.put(com.mbridge.msdk.config.component.common.util.c.c("type"), "accelerometer");
                b.this.a((HashMap<String, Object>) map);
                return;
            }
            if (lowerCase.contains("magnetic")) {
                map.put(com.mbridge.msdk.config.component.common.util.c.c("type"), "magnetic");
                b.this.a((HashMap<String, Object>) map);
            } else if (lowerCase.contains("gyroscope")) {
                map.put(com.mbridge.msdk.config.component.common.util.c.c("type"), "gyroscope");
                b.this.a((HashMap<String, Object>) map);
            } else if (lowerCase.contains(ViewProps.ROTATION)) {
                float f4 = fArr[3];
                map.put(com.mbridge.msdk.config.component.common.util.c.c("type"), ViewProps.ROTATION);
                map.put(com.mbridge.msdk.config.component.common.util.c.c("cos"), String.valueOf(f4));
                b.this.a((HashMap<String, Object>) map);
            }
        }
    }

    public void b(com.mbridge.msdk.config.component.sen.a aVar) {
        if (aVar != null) {
            this.b.remove(aVar);
        }
    }

    public void a(com.mbridge.msdk.config.component.sen.a aVar) {
        if (this.b.contains(aVar)) {
            return;
        }
        this.b.add(aVar);
    }

    public void a() {
        SensorManager sensorManager = this.f7127a;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.c);
        }
        this.b.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(HashMap<String, Object> map) {
        com.mbridge.msdk.config.component.base.b bVar = new com.mbridge.msdk.config.component.base.b();
        bVar.b("917002");
        bVar.a(map);
        Iterator<com.mbridge.msdk.config.component.sen.a> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
    }

    private void a(String str, String str2) {
        com.mbridge.msdk.config.component.base.b bVar = new com.mbridge.msdk.config.component.base.b();
        bVar.b("917002");
        HashMap map = new HashMap();
        map.put(com.mbridge.msdk.config.component.common.util.c.c("type"), str);
        map.put(com.mbridge.msdk.config.component.common.util.c.c("code"), a(str));
        map.put(com.mbridge.msdk.config.component.common.util.c.c("reason"), str2);
        bVar.a(map);
        Iterator<com.mbridge.msdk.config.component.sen.a> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
    }

    private String a(String str) {
        if (str.contains("accelerometer")) {
            return "200001";
        }
        if (str.contains("magnetic")) {
            return "200002";
        }
        if (str.contains("gyroscope")) {
            return "200003";
        }
        if (str.contains(ViewProps.ROTATION)) {
            return "200004";
        }
        return "";
    }

    public void a(int i, String str, int i2) {
        try {
            Sensor defaultSensor = this.f7127a.getDefaultSensor(i);
            if (defaultSensor != null) {
                this.f7127a.registerListener(this.c, defaultSensor, i2);
            } else {
                a(str, str + " is not available");
            }
        } catch (Exception e) {
            a(str, e.getMessage());
        }
    }
}

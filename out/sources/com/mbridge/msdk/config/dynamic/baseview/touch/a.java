package com.mbridge.msdk.config.dynamic.baseview.touch;

import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import io.bidmachine.iab.vast.tags.VastAttributes;
import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: TouchEventData.java */
/* JADX INFO: loaded from: classes13.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f7195a;
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;
    private long g;
    private long h;
    private float i;
    private float j;
    private float k;
    private int l;
    private int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f7196n;
    private View o;
    private final List<C1390a> p = new ArrayList();
    private int q = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.config.dynamic.baseview.touch.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TouchEventData.java */
    public static class C1390a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f7197a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public final float f;
        public final int g;

        public C1390a(int i, float f, float f2, float f3, float f4, float f5, int i2) {
            this.f7197a = i;
            this.b = f;
            this.c = f2;
            this.d = f3;
            this.e = f4;
            this.f = f5;
            this.g = i2;
        }
    }

    private float a(MotionEvent motionEvent) {
        return Build.VERSION.SDK_INT >= 29 ? motionEvent.getRawX(motionEvent.getActionIndex()) : motionEvent.getRawX();
    }

    private float b(MotionEvent motionEvent) {
        return Build.VERSION.SDK_INT >= 29 ? motionEvent.getRawY(motionEvent.getActionIndex()) : motionEvent.getRawY();
    }

    private void g(MotionEvent motionEvent) {
        this.p.clear();
        if (Build.VERSION.SDK_INT < 29) {
            this.q = 1;
            this.p.add(new C1390a(motionEvent.getPointerId(0), motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getPressure(), motionEvent.getSize(), motionEvent.getOrientation(), motionEvent.getToolType(motionEvent.getActionIndex())));
        } else {
            this.q = motionEvent.getPointerCount();
            for (int i = 0; i < this.q; i++) {
                this.p.add(new C1390a(motionEvent.getPointerId(i), motionEvent.getRawX(i), motionEvent.getRawY(i), motionEvent.getPressure(i), motionEvent.getSize(i), motionEvent.getOrientation(i), motionEvent.getToolType(i)));
            }
        }
    }

    private void h(MotionEvent motionEvent) {
        this.i = motionEvent.getPressure();
        this.j = motionEvent.getSize();
        this.k = motionEvent.getOrientation();
        this.l = motionEvent.getToolType(motionEvent.getActionIndex());
    }

    public void c(MotionEvent motionEvent) {
        g(motionEvent);
    }

    public void d(MotionEvent motionEvent) {
        this.f7195a = a(motionEvent);
        this.b = b(motionEvent);
        this.g = System.currentTimeMillis();
        h(motionEvent);
        g(motionEvent);
    }

    public void e(MotionEvent motionEvent) {
        this.c = a(motionEvent);
        this.d = b(motionEvent);
        h(motionEvent);
        g(motionEvent);
    }

    public void f(MotionEvent motionEvent) {
        this.e = a(motionEvent);
        this.f = b(motionEvent);
        this.h = System.currentTimeMillis();
        h(motionEvent);
        g(motionEvent);
    }

    public void c(View view) {
        this.o = view;
        this.m = view.getWidth();
        this.f7196n = view.getHeight();
    }

    private void b(HashMap<String, Object> map) {
        ArrayList arrayList = new ArrayList();
        for (C1390a c1390a : this.p) {
            HashMap map2 = new HashMap();
            map2.put(VastAttributes.HORIZONTAL_POSITION, String.valueOf(c1390a.b));
            map2.put(VastAttributes.VERTICAL_POSITION, String.valueOf(c1390a.c));
            map2.put("pressure", String.valueOf(c1390a.d));
            map2.put(ContentDisposition.Parameters.Size, String.valueOf(c1390a.e));
            map2.put("id", Integer.valueOf(c1390a.f7197a));
            arrayList.add(map2);
        }
        map.put("points", arrayList);
    }

    private void c(HashMap<String, Object> map) {
        map.put("down_x", Float.valueOf(this.f7195a));
        map.put("down_y", Float.valueOf(this.b));
        map.put("down_time", Long.valueOf(this.g));
        map.put("up_x", Float.valueOf(this.e));
        map.put("up_y", Float.valueOf(this.f));
        map.put("up_time", Long.valueOf(this.h));
    }

    public HashMap<String, Object> a() {
        HashMap<String, Object> map = new HashMap<>();
        a(map);
        b(map);
        d(map);
        c(map);
        return map;
    }

    private void d(HashMap<String, Object> map) {
        View view = this.o;
        if (view != null) {
            map.put("class_name", view.getClass().getSimpleName());
            String strB = b(this.o);
            map.put("resource_id", strB);
            String strA = a(this.o);
            map.put("content_desc", strA);
            map.put("view_format", String.format("%s#%s(%s)", this.o.getClass().getSimpleName(), strB, strA));
        }
    }

    public void c() {
        this.f = 0.0f;
        this.e = 0.0f;
        this.d = 0.0f;
        this.c = 0.0f;
        this.b = 0.0f;
        this.f7195a = 0.0f;
        this.h = 0L;
        this.g = 0L;
        this.k = 0.0f;
        this.j = 0.0f;
        this.i = 0.0f;
        this.l = 0;
        this.f7196n = 0;
        this.m = 0;
        this.o = null;
        this.q = 0;
        this.p.clear();
    }

    private void a(HashMap<String, Object> map) {
        map.put("event_name", "touch");
        map.put("event_time", String.valueOf(System.currentTimeMillis()));
        map.put("down_time", String.valueOf(this.g));
    }

    private String b(View view) {
        if (view.getId() != -1) {
            try {
                return view.getResources().getResourceEntryName(view.getId());
            } catch (Exception unused) {
                return String.valueOf(view.getId());
            }
        }
        return "";
    }

    private String a(View view) {
        CharSequence contentDescription = view.getContentDescription();
        return contentDescription != null ? contentDescription.toString() : "";
    }

    public C1390a b() {
        if (this.p.isEmpty()) {
            return null;
        }
        return this.p.get(0);
    }
}

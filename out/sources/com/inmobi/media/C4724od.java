package com.inmobi.media;

import android.view.MotionEvent;
import com.canhub.cropper.CropImageOptionsKt;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.inmobi.media.od, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4724od {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ej f6617a;
    public final String b;
    public float c;
    public float d;
    public float e;
    public float f;
    public int g;
    public int h;
    public float i;
    public JSONArray j;
    public MotionEvent k;
    public int l;

    public C4724od(Ej mListener) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.f6617a = mListener;
        this.b = "od";
        this.l = Integer.MAX_VALUE;
        this.g = -1;
        this.h = -1;
    }

    public final void a(MotionEvent event) {
        float y;
        float x;
        float f;
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            String TAG = this.b;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            String str = "ACTION_DOWN \n" + event;
            this.g = event.getPointerId(event.getActionIndex());
            this.j = new JSONArray();
            JSONArray jSONArray = new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(AbstractC4487g4.c(event.getX())), Integer.valueOf(AbstractC4487g4.c(event.getY()))}));
            JSONArray jSONArray2 = this.j;
            if (jSONArray2 != null) {
                jSONArray2.put(jSONArray);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            String TAG2 = this.b;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            String str2 = "ACTION_UP \nAngle " + this.i + " \n" + event;
            this.g = -1;
            JSONArray jSONArray3 = this.j;
            if (jSONArray3 == null || jSONArray3.length() <= 5) {
                return;
            }
            this.f6617a.a(this);
            this.j = new JSONArray();
            return;
        }
        float y2 = 0.0f;
        if (actionMasked == 2) {
            JSONArray jSONArray4 = this.j;
            int i = this.g;
            if (i == -1 || this.h == -1) {
                if (i == -1 || jSONArray4 == null || jSONArray4.length() <= 0 || jSONArray4.length() >= 50) {
                    return;
                }
                try {
                    int iC = AbstractC4487g4.c(event.getX());
                    int iC2 = AbstractC4487g4.c(event.getY());
                    JSONArray jSONArray5 = jSONArray4.getJSONArray(jSONArray4.length() - 1);
                    JSONArray jSONArray6 = new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(iC), Integer.valueOf(iC2)}));
                    float f2 = jSONArray5.getInt(0) - jSONArray6.getInt(0);
                    float f3 = jSONArray5.getInt(1) - jSONArray6.getInt(1);
                    if (((int) Math.sqrt((f3 * f3) + (f2 * f2))) > 100) {
                        jSONArray4.put(jSONArray6);
                        return;
                    }
                    return;
                } catch (JSONException unused) {
                    return;
                }
            }
            int iFindPointerIndex = event.findPointerIndex(i);
            int iFindPointerIndex2 = event.findPointerIndex(this.h);
            if (iFindPointerIndex >= 0) {
                x = event.getX(iFindPointerIndex);
                y = event.getY(iFindPointerIndex);
            } else {
                Lazy lazy = Ba.f5784a;
                Ba.a(new C4570j3(new IllegalArgumentException("Index for mPtrID1=" + this.g + " is " + iFindPointerIndex + " | Pointer count=" + event.getPointerCount())));
                y = 0.0f;
                x = 0.0f;
            }
            if (iFindPointerIndex2 >= 0) {
                float x2 = event.getX(iFindPointerIndex2);
                y2 = event.getY(iFindPointerIndex2);
                f = x2;
            } else {
                Lazy lazy2 = Ba.f5784a;
                Ba.a(new C4570j3(new IllegalArgumentException("Index for mPtrID1=" + this.h + " is " + iFindPointerIndex2 + " | Pointer count=" + event.getPointerCount())));
                f = 0.0f;
            }
            float degrees = ((float) Math.toDegrees(((float) Math.atan2(this.d - this.f, this.c - this.e)) - ((float) Math.atan2(y2 - y, f - x)))) % CropImageOptionsKt.DEGREES_360;
            if (degrees < -180.0f) {
                degrees += 360.0f;
            }
            if (degrees > 180.0f) {
                degrees -= 360.0f;
            }
            this.i = Math.abs(degrees);
            return;
        }
        if (actionMasked == 3) {
            String TAG3 = this.b;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            String str3 = "ACTION_CANCEL \nAngle " + this.i + " \n" + event;
            this.g = -1;
            this.h = -1;
            return;
        }
        if (actionMasked != 5) {
            if (actionMasked != 6) {
                return;
            }
            String TAG4 = this.b;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            String str4 = "ACTION_POINTER_UP \nAngle " + this.i + " \n" + event;
            this.h = -1;
            if (this.i > 30.0f) {
                MotionEvent motionEvent = this.k;
                if (motionEvent != null) {
                    this.f6617a.b(this, motionEvent, event);
                }
                this.i = 0.0f;
            }
            float x3 = event.getX() - event.getX(1);
            float y3 = event.getY() - event.getY(1);
            if (Math.abs(((int) Math.sqrt((y3 * y3) + (x3 * x3))) - this.l) > 500) {
                MotionEvent motionEvent2 = this.k;
                if (motionEvent2 != null) {
                    this.f6617a.a(this, motionEvent2, event);
                }
                this.l = Integer.MAX_VALUE;
                return;
            }
            return;
        }
        String TAG5 = this.b;
        Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
        String str5 = "ACTION_POINTER_DOWN \n" + event;
        this.h = event.getPointerId(event.getActionIndex());
        this.k = MotionEvent.obtain(event);
        int iFindPointerIndex3 = event.findPointerIndex(this.g);
        int iFindPointerIndex4 = event.findPointerIndex(this.h);
        if (iFindPointerIndex3 >= 0) {
            this.e = event.getX(iFindPointerIndex3);
            this.f = event.getY(iFindPointerIndex3);
        } else {
            Lazy lazy3 = Ba.f5784a;
            Ba.a(new C4570j3(new IllegalArgumentException("Index for mPtrID1=" + this.g + " is " + iFindPointerIndex3 + " | Pointer count=" + event.getPointerCount())));
        }
        if (iFindPointerIndex4 >= 0) {
            this.c = event.getX(iFindPointerIndex4);
            this.d = event.getY(iFindPointerIndex4);
        } else {
            Lazy lazy4 = Ba.f5784a;
            Ba.a(new C4570j3(new IllegalArgumentException("Index for mPtrID2=" + this.h + " is " + iFindPointerIndex4 + " | Pointer count=" + event.getPointerCount())));
        }
        float f4 = this.e - this.c;
        float f5 = this.f - this.d;
        this.l = (int) Math.sqrt((f5 * f5) + (f4 * f4));
    }
}

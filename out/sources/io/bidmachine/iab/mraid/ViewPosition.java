package io.bidmachine.iab.mraid;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public enum ViewPosition {
    TopLeft(51),
    TopCenter(49),
    TopRight(53),
    Center(17),
    BottomLeft(83),
    BottomCenter(81),
    BottomRight(85);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10644a;

    ViewPosition(final int gravity) {
        this.f10644a = gravity;
    }

    public static ViewPosition fromJsString(String jsValue) {
        return fromJsString(jsValue, TopRight);
    }

    public int getGravity() {
        return this.f10644a;
    }

    public static ViewPosition fromJsString(String jsValue, ViewPosition def) {
        if (!TextUtils.isEmpty(jsValue)) {
            jsValue.hashCode();
            jsValue.hashCode();
            switch (jsValue) {
                case "center":
                    return Center;
                case "top-right":
                    return TopRight;
                case "top-left":
                    return TopLeft;
                case "bottom-left":
                    return BottomLeft;
                case "bottom-right":
                    return BottomRight;
                case "bottom-center":
                    return BottomCenter;
                case "top-center":
                    return TopCenter;
            }
        }
        return def;
    }
}

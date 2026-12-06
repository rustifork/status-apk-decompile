package com.amazon.a.a.l;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: compiled from: ActivityResult.java */
/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f4312a;
    private final int b;
    private final int c;
    private final Intent d;

    public a(Activity activity, int i, int i2, Intent intent) {
        this.f4312a = activity;
        this.b = i;
        this.c = i2;
        this.d = intent;
    }

    public Activity a() {
        return this.f4312a;
    }

    public int b() {
        return this.b;
    }

    public Intent c() {
        return this.d;
    }

    public int d() {
        return this.c;
    }

    public String toString() {
        return "ActivtyResult: [ requestCode: " + this.b + ", resultCode: " + this.c + ", activity: " + this.f4312a + ", intent: " + this.d + "]";
    }
}

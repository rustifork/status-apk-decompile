package com.airbnb.lottie.utils;

/* JADX INFO: loaded from: classes7.dex */
public class MeanCalculator {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f4257n;
    private float sum;

    public void add(float f) {
        float f2 = this.sum + f;
        this.sum = f2;
        int i = this.f4257n + 1;
        this.f4257n = i;
        if (i == Integer.MAX_VALUE) {
            this.sum = f2 / 2.0f;
            this.f4257n = i / 2;
        }
    }

    public float getMean() {
        int i = this.f4257n;
        if (i == 0) {
            return 0.0f;
        }
        return this.sum / i;
    }
}

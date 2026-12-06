package com.mbridge.msdk.config.component.load.downloader.core;

import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: DownloadFutureTask.java */
/* JADX INFO: loaded from: classes13.dex */
public class c extends FutureTask<h> implements Comparable<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f7075a;

    c(h hVar) {
        super(hVar, null);
        this.f7075a = hVar;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(c cVar) {
        h hVar = this.f7075a;
        int i = hVar.f7088a;
        h hVar2 = cVar.f7075a;
        int i2 = hVar2.f7088a;
        return i == i2 ? hVar.b - hVar2.b : i2 - i;
    }
}

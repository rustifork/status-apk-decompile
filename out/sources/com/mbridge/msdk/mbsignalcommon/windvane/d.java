package com.mbridge.msdk.mbsignalcommon.windvane;

import io.bidmachine.util.MimeTypes;

/* JADX INFO: compiled from: MimeTypeEnum.java */
/* JADX INFO: loaded from: classes13.dex */
public enum d {
    JS("js", "application/x-javascript"),
    CSS("css", "text/css"),
    JPG("jpg", "image/jpeg"),
    JPEG("jpep", "image/jpeg"),
    PNG("png", "image/png"),
    WEBP("webp", "image/webp"),
    GIF("gif", MimeTypes.IMAGE_GIF),
    HTM("htm", "text/html"),
    HTML("html", "text/html");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7769a;
    private String b;

    d(String str, String str2) {
        this.f7769a = str;
        this.b = str2;
    }

    public String g() {
        return this.b;
    }

    public String h() {
        return this.f7769a;
    }
}

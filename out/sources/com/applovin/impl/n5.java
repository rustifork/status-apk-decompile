package com.applovin.impl;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.impl.d0;
import com.applovin.impl.e0;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.x3;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinSdkUtils;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes9.dex */
public abstract class n5 extends k5 implements x3.a {
    protected final com.applovin.impl.sdk.ad.b g;
    private AppLovinAdLoadListener h;
    protected final String i;
    private final com.applovin.impl.sdk.n j;
    private final Collection k;
    private boolean l;
    protected ExecutorService m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected ExecutorService f4905n;
    protected List o;
    private d0 p;

    class a implements e0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e0.a f4906a;

        a(e0.a aVar) {
            this.f4906a = aVar;
        }

        @Override // com.applovin.impl.e0.a
        public void a(Uri uri) {
            if (uri != null) {
                com.applovin.impl.sdk.p pVar = n5.this.c;
                if (com.applovin.impl.sdk.p.a()) {
                    n5 n5Var = n5.this;
                    n5Var.c.a(n5Var.b, "Finish caching video for ad #" + n5.this.g.getAdIdNumber() + ". Updating ad with cachedVideoURL = " + uri);
                }
                this.f4906a.a(uri);
                return;
            }
            com.applovin.impl.sdk.p pVar2 = n5.this.c;
            if (com.applovin.impl.sdk.p.a()) {
                n5 n5Var2 = n5.this;
                n5Var2.c.b(n5Var2.b, "Failed to cache video");
            }
            n5.this.a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_VIDEO_RESOURCES);
            Bundle bundle = new Bundle();
            bundle.putLong("ad_id", n5.this.g.getAdIdNumber());
            n5.this.f4823a.u().a(bundle, "video_caching_failed");
        }
    }

    class b implements d0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f4907a;

        b(c cVar) {
            this.f4907a = cVar;
        }

        @Override // com.applovin.impl.d0.c
        public void a(String str, boolean z) {
            if (z) {
                n5.this.a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_HTML_RESOURCES);
                return;
            }
            c cVar = this.f4907a;
            if (cVar != null) {
                cVar.a(str);
            }
        }
    }

    public interface c {
        void a(String str);
    }

    n5(String str, com.applovin.impl.sdk.ad.b bVar, com.applovin.impl.sdk.l lVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super(str, lVar);
        this.i = UUID.randomUUID().toString();
        if (bVar == null) {
            throw new IllegalArgumentException("No ad specified.");
        }
        this.g = bVar;
        this.h = appLovinAdLoadListener;
        this.j = lVar.I();
        this.k = g();
        if (((Boolean) lVar.a(z4.J0)).booleanValue()) {
            if (lVar.s0().e()) {
                this.m = lVar.s0().a();
                this.f4905n = lVar.s0().d();
            } else {
                String mediationServeId = StringUtils.isValidString(bVar.getMediationServeId()) ? bVar.getMediationServeId() : UUID.randomUUID().toString();
                this.m = lVar.s0().a("com.applovin.sdk.caching." + mediationServeId, ((Integer) lVar.a(z4.L0)).intValue());
                this.f4905n = lVar.s0().a("com.applovin.sdk.caching.html." + mediationServeId, ((Integer) lVar.a(z4.M0)).intValue());
            }
        }
    }

    private Collection g() {
        HashSet hashSet = new HashSet();
        for (char c2 : ((String) this.f4823a.a(z4.E0)).toCharArray()) {
            hashSet.add(Character.valueOf(c2));
        }
        hashSet.add('\"');
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        AppLovinAdLoadListener appLovinAdLoadListener = this.h;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(this.g);
            this.h = null;
        }
    }

    @Override // com.applovin.impl.x3.a
    public void a(a3 a3Var) {
        if (a3Var.T().equalsIgnoreCase(this.g.getMediationServeId())) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.b, "Updating flag for timeout...");
            }
            f();
        }
        this.f4823a.b0().b(this);
    }

    Uri b(String str) {
        return b(str, this.g.S(), true);
    }

    protected String c(String str, List list, boolean z) {
        try {
            InputStream inputStreamA = this.j.a(str, list, z, h2.a((AppLovinAdImpl) this.g));
            if (inputStreamA == null) {
                if (inputStreamA != null) {
                    inputStreamA.close();
                }
                return null;
            }
            try {
                String strA = this.j.a(inputStreamA);
                inputStreamA.close();
                return strA;
            } finally {
            }
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Unknown failure to read input stream.", th);
            }
            this.c.a(this.b, th);
            this.f4823a.E().a(this.b, "readInputStreamAsString", th);
            return null;
        }
    }

    void e() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Rendered new ad:" + this.g);
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.n5$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.h();
            }
        });
    }

    protected void f() {
        this.l = true;
        List list = this.o;
        if (list != null && !list.isEmpty()) {
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                ((c0) it.next()).a(true);
            }
        }
        if (this.f4823a.s0().e()) {
            d0 d0Var = this.p;
            if (d0Var != null) {
                d0Var.c();
                return;
            }
            return;
        }
        ExecutorService executorService = this.m;
        if (executorService != null) {
            executorService.shutdown();
            this.m = null;
        }
        ExecutorService executorService2 = this.f4905n;
        if (executorService2 != null) {
            executorService2.shutdown();
            this.f4905n = null;
        }
    }

    protected void i() {
        this.f4823a.b0().b(this);
        if (!this.f4823a.s0().e()) {
            ExecutorService executorService = this.m;
            if (executorService != null) {
                executorService.shutdown();
                this.m = null;
            }
            ExecutorService executorService2 = this.f4905n;
            if (executorService2 != null) {
                executorService2.shutdown();
                this.f4905n = null;
            }
        }
        MaxAdFormat maxAdFormatD = this.g.getAdZone().d();
        if (((Boolean) this.f4823a.a(z4.Z0)).booleanValue() && maxAdFormatD != null && maxAdFormatD.isFullscreenAd()) {
            this.f4823a.i().b(this.g);
        }
        this.f4823a.f0().a(this.i);
    }

    protected boolean j() {
        return this.l;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.g.V0()) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Subscribing to timeout events...");
            }
            this.f4823a.b0().a(this);
        }
    }

    Uri b(String str, List list, boolean z) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Caching video " + str + "...");
        }
        int iA = this.f4823a.I().a(str, this.g);
        Map mapA = h2.a((AppLovinAdImpl) this.g);
        String strA = this.j.a(a(), str, this.g.getCachePrefix(), list, z, iA, this.i, mapA);
        if (!StringUtils.isValidString(strA)) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.b, "Failed to cache video: " + str);
            }
            a(str, "cacheVideo", mapA);
            a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_VIDEO_RESOURCES);
            return null;
        }
        File fileA = this.j.a(strA, a());
        if (fileA == null) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.b, "Unable to retrieve File from cached video filename = " + strA);
            }
            a(strA, "retrieveVideoFile", mapA);
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileA);
        if (uriFromFile != null) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Finish caching video for ad #" + this.g.getAdIdNumber() + ". Updating ad with cachedVideoFilename = " + strA);
            }
            return uriFromFile;
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.c.b(this.b, "Unable to create URI from cached video file = " + fileA);
        }
        a(strA, "extractUriFromVideoFile", mapA);
        return null;
    }

    protected List a(List list) {
        this.o = list;
        return this.f4823a.s0().a(list, this.m);
    }

    protected e0 a(String str, e0.a aVar) {
        return a(str, this.g.S(), true, aVar);
    }

    protected e0 a(String str, List list, boolean z, e0.a aVar) {
        if (TextUtils.isEmpty(str)) {
            if (!com.applovin.impl.sdk.p.a()) {
                return null;
            }
            this.c.a(this.b, "No video to cache, skipping...");
            return null;
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Caching video " + str + "...");
        }
        return new e0(str, this.g, list, z, this.i, this.f4823a, new a(aVar));
    }

    protected d0 a(String str, List list, c cVar) {
        d0 d0Var = new d0(str, this.g, list, this.f4905n, this.i, this.f4823a, new b(cVar));
        this.p = d0Var;
        return d0Var;
    }

    Uri a(String str, List list, boolean z) {
        try {
            int iA = this.f4823a.I().a(str, this.g);
            Map mapA = h2.a((AppLovinAdImpl) this.g);
            String strA = this.j.a(a(), str, this.g.getCachePrefix(), list, z, iA, this.i, mapA);
            if (StringUtils.isValidString(strA)) {
                File fileA = this.j.a(strA, a());
                if (fileA != null) {
                    Uri uriFromFile = Uri.fromFile(fileA);
                    if (uriFromFile != null) {
                        return uriFromFile;
                    }
                    if (com.applovin.impl.sdk.p.a()) {
                        this.c.b(this.b, "Unable to extract Uri from image file");
                    }
                    a(strA, "extractUriFromImageFile", mapA);
                    return null;
                }
                if (com.applovin.impl.sdk.p.a()) {
                    this.c.b(this.b, "Unable to retrieve File from cached image filename = " + strA);
                }
                a(strA, "retrieveImageFile", mapA);
                return null;
            }
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.b, "Failed to cache image: " + str);
            }
            a(str, "cacheImageResource", mapA);
            return null;
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Failed to cache image at url = " + str, th);
            }
            Map mapA2 = h2.a((AppLovinAdImpl) this.g);
            CollectionUtils.putStringIfValid("url", str, mapA2);
            this.f4823a.E().a(this.b, "cacheImageResource", th, mapA2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0039, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    String a(String str, List list, com.applovin.impl.sdk.ad.b bVar) {
        if (!TextUtils.isEmpty(str)) {
            if (!((Boolean) this.f4823a.a(z4.F0)).booleanValue()) {
                if (com.applovin.impl.sdk.p.a()) {
                    this.c.a(this.b, "Resource caching is disabled, skipping cache...");
                    return str;
                }
            } else {
                StringBuilder sb = new StringBuilder(str);
                List listQ = bVar.Q();
                List listH = bVar.H();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    int iIndexOf = 0;
                    int i = 0;
                    while (iIndexOf < sb.length()) {
                        if (!j()) {
                            iIndexOf = sb.indexOf(str2, i);
                            if (iIndexOf == -1) {
                                break;
                            }
                            int length = sb.length();
                            int i2 = iIndexOf;
                            while (!this.k.contains(Character.valueOf(sb.charAt(i2))) && i2 < length) {
                                i2++;
                            }
                            if (i2 > iIndexOf && i2 != length) {
                                String strSubstring = sb.substring(str2.length() + iIndexOf, i2);
                                String str3 = str2 + strSubstring;
                                if (StringUtils.isValidString(strSubstring) && !listH.contains(str3)) {
                                    Uri uriA = a(str2, strSubstring);
                                    if (uriA != null) {
                                        sb.replace(iIndexOf, i2, uriA.toString());
                                        bVar.a(uriA.toString(), str3);
                                    } else {
                                        if (listQ.contains(str3)) {
                                            a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_HTML_RESOURCES);
                                            this.l = true;
                                        }
                                        if (com.applovin.impl.sdk.p.a()) {
                                            this.c.b(this.b, "Failed to cache HTML Resource: " + str3);
                                        }
                                        a(str3, "cacheHtmlResource", h2.a((AppLovinAdImpl) bVar));
                                    }
                                } else if (com.applovin.impl.sdk.p.a()) {
                                    this.c.a(this.b, "Skip caching of optional or non-resource: " + strSubstring);
                                }
                                i = i2;
                            } else if (com.applovin.impl.sdk.p.a()) {
                                this.c.b(this.b, "Unable to cache resource; ad HTML is invalid.");
                            }
                        }
                    }
                }
                return sb.toString();
            }
        }
        return str;
    }

    private Uri a(String str, String str2) {
        File fileA = this.j.a(q7.a(Uri.parse(str2), this.g.getCachePrefix(), this.f4823a), com.applovin.impl.sdk.l.p());
        if (fileA == null) {
            return null;
        }
        String str3 = str + str2;
        if (this.j.a(fileA, str3, Arrays.asList(str), this.f4823a.I().a(str3, this.g), this.i, h2.a((AppLovinAdImpl) this.g))) {
            return Uri.parse("file://" + fileA.getAbsolutePath());
        }
        return null;
    }

    void a(int i) {
        if (this.h != null) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Calling back ad load failed with error code: " + i);
            }
            this.h.failedToReceiveAd(i);
            this.h = null;
        }
        f();
    }

    protected void a(String str, String str2, Map map) {
        HashMap map2 = new HashMap(map);
        CollectionUtils.putStringIfValid("url", str, map2);
        this.f4823a.E().a(f2.T0, str2, map2);
    }
}

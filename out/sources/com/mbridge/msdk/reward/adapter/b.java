package com.mbridge.msdk.reward.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager;
import com.mbridge.msdk.foundation.download.download.ResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.c1;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.foundation.tools.z;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.video.bt.module.MBridgeBTLayout;
import com.mbridge.msdk.video.bt.module.MBridgeBTRootLayout;
import com.mbridge.msdk.videocommon.a;
import io.bidmachine.util.file.FileUtils;
import io.ktor.sse.ServerSentEventKt;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
/* JADX INFO: loaded from: classes14.dex */
public final class b {
    private static ConcurrentHashMap<String, f> g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f7826a;
    private boolean b;
    private final String c;
    private final String d;
    private final String e;
    private volatile List<WindVaneWebView> f;

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CopyOnWriteArrayList f7827a;
        final /* synthetic */ Context b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ n h;

        a(CopyOnWriteArrayList copyOnWriteArrayList, Context context, String str, int i, String str2, String str3, String str4, n nVar) {
            this.f7827a = copyOnWriteArrayList;
            this.b = context;
            this.c = str;
            this.d = i;
            this.e = str2;
            this.f = str3;
            this.g = str4;
            this.h = nVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:115:0x02e8  */
        /* JADX WARN: Removed duplicated region for block: B:197:0x02b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:205:0x0282 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0198  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x01fa  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x0260  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            String str;
            Iterator it;
            CharSequence charSequence;
            String str2;
            CampaignEx.c cVar;
            String str3;
            String str4;
            String iconUrl;
            String imageUrl;
            List<String> list;
            CampaignEx campaignEx;
            int i;
            n nVar;
            CopyOnWriteArrayList copyOnWriteArrayList;
            String str5 = "_";
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.f7827a;
            if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.size() <= 0) {
                return;
            }
            try {
                ResDownloadCheckManager.getInstance().setCampaignList(this.f7827a);
                com.mbridge.msdk.videocommon.download.b.getInstance().createUnitCache(this.b, this.c, this.f7827a, this.d, new k(b.this.f7826a, this.e, this.c, this.f, this.g));
                com.mbridge.msdk.videocommon.download.b.getInstance().load(this.c);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                }
            }
            Iterator it2 = this.f7827a.iterator();
            while (it2.hasNext()) {
                CampaignEx campaignEx2 = (CampaignEx) it2.next();
                if (campaignEx2 != null) {
                    try {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 106;
                        Bundle bundle = new Bundle();
                        bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
                        bundle.putString(MBridgeConstans.PLACEMENT_ID, this.e);
                        bundle.putString("request_id", this.f);
                        bundle.putString("key", this.c + str5 + this.f + str5 + campaignEx2.getSecondRequestIndex());
                        messageObtain.setData(bundle);
                        b.this.f7826a.sendMessage(messageObtain);
                    } catch (Exception unused) {
                    }
                    CampaignEx.c rewardTemplateMode = campaignEx2.getRewardTemplateMode();
                    if (rewardTemplateMode != null) {
                        String strJ = rewardTemplateMode.j();
                        int iK = rewardTemplateMode.k();
                        if (campaignEx2.isDynamicView() && v0.c(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW, strJ)) {
                            b.this.a(1, campaignEx2, iK + "", strJ);
                        } else {
                            if (!TextUtils.isEmpty(strJ) && !strJ.contains(CampaignEx.KEY_IS_CMPT_ENTRY)) {
                                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = b.this.a(campaignEx2, 2);
                                if (strJ.contains(".zip")) {
                                    try {
                                        H5DownLoadManager h5DownLoadManager = H5DownLoadManager.getInstance();
                                        try {
                                            Context context = this.b;
                                            String str6 = this.e;
                                            try {
                                                String str7 = this.c;
                                                try {
                                                    String str8 = this.f;
                                                    m mVar = b.this.f7826a;
                                                    charSequence = ".zip";
                                                    try {
                                                        nVar = this.h;
                                                        copyOnWriteArrayList = this.f7827a;
                                                        cVar = rewardTemplateMode;
                                                        str3 = MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW;
                                                        str2 = "";
                                                        str = str5;
                                                        it = it2;
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        cVar = rewardTemplateMode;
                                                        str3 = MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW;
                                                        str2 = "";
                                                        str = str5;
                                                        it = it2;
                                                    }
                                                    try {
                                                        h5DownLoadManager.downloadH5Res(cVarA, strJ, new l(context, str6, str7, str8, campaignEx2, 859, mVar, nVar, copyOnWriteArrayList));
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        if (MBridgeConstans.DEBUG) {
                                                            q0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                                                        }
                                                    }
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    cVar = rewardTemplateMode;
                                                    str3 = MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW;
                                                    str2 = "";
                                                    str = str5;
                                                    it = it2;
                                                    charSequence = ".zip";
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                str = str5;
                                                it = it2;
                                                charSequence = ".zip";
                                                str2 = "";
                                                cVar = rewardTemplateMode;
                                                str3 = MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW;
                                                if (MBridgeConstans.DEBUG) {
                                                }
                                                str4 = campaignEx2.getendcard_url();
                                                boolean zIsDynamicView = campaignEx2.isDynamicView();
                                                boolean zL = v0.l(str4);
                                                if (!TextUtils.isEmpty(str4)) {
                                                }
                                                if (!TextUtils.isEmpty(campaignEx2.getEndScreenUrl())) {
                                                }
                                                iconUrl = campaignEx2.getIconUrl();
                                                if (!TextUtils.isEmpty(iconUrl)) {
                                                }
                                                imageUrl = campaignEx2.getImageUrl();
                                                if (!TextUtils.isEmpty(imageUrl)) {
                                                }
                                                if (cVar != null) {
                                                }
                                                it2 = it;
                                                str5 = str;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            str = str5;
                                            it = it2;
                                            str2 = "";
                                            charSequence = ".zip";
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        str = str5;
                                        it = it2;
                                        charSequence = ".zip";
                                        str2 = "";
                                    }
                                } else {
                                    str = str5;
                                    it = it2;
                                    charSequence = ".zip";
                                    str2 = "";
                                    cVar = rewardTemplateMode;
                                    str3 = MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW;
                                    q0.a("RewardCampaignsResourceManager", "开始下载 html 类型的 template");
                                    try {
                                        H5DownLoadManager.getInstance().downloadH5Res(cVarA, strJ, new i(859, this.e, this.c, this.f, campaignEx2, this.h, b.this.f7826a, this.f7827a));
                                    } catch (Exception e8) {
                                        if (MBridgeConstans.DEBUG) {
                                            q0.b("RewardCampaignsResourceManager", e8.getLocalizedMessage());
                                        }
                                    }
                                }
                            }
                            str4 = campaignEx2.getendcard_url();
                            boolean zIsDynamicView2 = campaignEx2.isDynamicView();
                            boolean zL2 = v0.l(str4);
                            if (!TextUtils.isEmpty(str4)) {
                                if (!zIsDynamicView2 || zL2) {
                                    b.this.a(this.b, this.e, this.c, this.f, campaignEx2, str4, this.h, (CopyOnWriteArrayList<CampaignEx>) this.f7827a);
                                } else if (v0.c(str3, str4)) {
                                    try {
                                        i = Integer.parseInt(c1.a(str4, "ecid"));
                                    } catch (Throwable th) {
                                        q0.b("RewardCampaignsResourceManager", th.getMessage());
                                        i = 404;
                                    }
                                    b.this.a(2, campaignEx2, i + str2, str4);
                                }
                            }
                            if (!TextUtils.isEmpty(campaignEx2.getEndScreenUrl()) && !campaignEx2.isDynamicView()) {
                                H5DownLoadManager.getInstance().download(b.this.a(campaignEx2, 6), campaignEx2.getEndScreenUrl());
                            }
                            iconUrl = campaignEx2.getIconUrl();
                            if (!TextUtils.isEmpty(iconUrl)) {
                                try {
                                    com.mbridge.msdk.foundation.same.image.b bVarA = com.mbridge.msdk.foundation.same.image.b.a(this.b);
                                    try {
                                        j jVar = new j(b.this.f7826a, 0, this.e, this.c, this.f, campaignEx2);
                                        campaignEx2 = campaignEx2;
                                        bVarA.a(iconUrl, jVar);
                                    } catch (Exception e9) {
                                        e = e9;
                                        campaignEx2 = campaignEx2;
                                        if (MBridgeConstans.DEBUG) {
                                            q0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                                        }
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                }
                            }
                            imageUrl = campaignEx2.getImageUrl();
                            if (!TextUtils.isEmpty(imageUrl)) {
                                try {
                                    CampaignEx campaignEx3 = campaignEx2;
                                    try {
                                        campaignEx2 = campaignEx3;
                                        com.mbridge.msdk.foundation.same.image.b.a(this.b).a(imageUrl, new j(b.this.f7826a, 0, this.e, this.c, this.f, campaignEx3));
                                    } catch (Exception e11) {
                                        e = e11;
                                        campaignEx2 = campaignEx3;
                                        if (MBridgeConstans.DEBUG) {
                                            q0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                                        }
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                }
                            }
                            if (cVar != null) {
                                String strH = cVar.h();
                                if (!TextUtils.isEmpty(strH) && !campaignEx2.isDynamicView()) {
                                    int i2 = campaignEx2.getAabEntity() != null ? campaignEx2.getAabEntity().h3c : 0;
                                    com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c(true);
                                    cVar2.f(i2);
                                    if (strH.contains(charSequence)) {
                                        q0.a("RewardCampaignsResourceManager", "开始下载 zip 类型的 pause");
                                        try {
                                            H5DownLoadManager.getInstance().downloadH5Res(cVar2, strH, new l(this.b, this.e, this.c, this.f, campaignEx2, 313, b.this.f7826a, this.h, this.f7827a));
                                        } catch (Exception e13) {
                                            if (MBridgeConstans.DEBUG) {
                                                q0.b("RewardCampaignsResourceManager", e13.getLocalizedMessage());
                                            }
                                        }
                                    } else {
                                        try {
                                            H5DownLoadManager.getInstance().downloadH5Res(cVar2, strH, new i(313, this.e, this.c, this.f, campaignEx2, this.h, b.this.f7826a, this.f7827a));
                                        } catch (Exception e14) {
                                            if (MBridgeConstans.DEBUG) {
                                                q0.b("RewardCampaignsResourceManager", e14.getLocalizedMessage());
                                            }
                                        }
                                    }
                                }
                                List<CampaignEx.c.a> listD = cVar.d();
                                if (listD != null && listD.size() > 0) {
                                    for (CampaignEx.c.a aVar : listD) {
                                        if (aVar != null && (list = aVar.f7409a) != null && list.size() > 0) {
                                            for (String str9 : aVar.f7409a) {
                                                if (!TextUtils.isEmpty(str9)) {
                                                    try {
                                                        campaignEx = campaignEx2;
                                                    } catch (Exception e15) {
                                                        e = e15;
                                                    }
                                                    try {
                                                        campaignEx2 = campaignEx;
                                                        com.mbridge.msdk.foundation.same.image.b.a(this.b).a(str9, new j(b.this.f7826a, 1, this.e, this.c, this.f, campaignEx));
                                                    } catch (Exception e16) {
                                                        e = e16;
                                                        campaignEx2 = campaignEx;
                                                        if (MBridgeConstans.DEBUG) {
                                                            q0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            it2 = it;
                            str5 = str;
                        }
                        str = str5;
                        it = it2;
                        charSequence = ".zip";
                        str2 = "";
                        cVar = rewardTemplateMode;
                        str3 = MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW;
                        str4 = campaignEx2.getendcard_url();
                        boolean zIsDynamicView22 = campaignEx2.isDynamicView();
                        boolean zL22 = v0.l(str4);
                        if (!TextUtils.isEmpty(str4)) {
                        }
                        if (!TextUtils.isEmpty(campaignEx2.getEndScreenUrl())) {
                            H5DownLoadManager.getInstance().download(b.this.a(campaignEx2, 6), campaignEx2.getEndScreenUrl());
                        }
                        iconUrl = campaignEx2.getIconUrl();
                        if (!TextUtils.isEmpty(iconUrl)) {
                        }
                        imageUrl = campaignEx2.getImageUrl();
                        if (!TextUtils.isEmpty(imageUrl)) {
                        }
                        if (cVar != null) {
                        }
                        it2 = it;
                        str5 = str;
                    } else {
                        str = str5;
                        it = it2;
                        charSequence = ".zip";
                        str2 = "";
                        cVar = rewardTemplateMode;
                        str3 = MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW;
                        str4 = campaignEx2.getendcard_url();
                        boolean zIsDynamicView222 = campaignEx2.isDynamicView();
                        boolean zL222 = v0.l(str4);
                        if (!TextUtils.isEmpty(str4)) {
                        }
                        if (!TextUtils.isEmpty(campaignEx2.getEndScreenUrl())) {
                        }
                        iconUrl = campaignEx2.getIconUrl();
                        if (!TextUtils.isEmpty(iconUrl)) {
                        }
                        imageUrl = campaignEx2.getImageUrl();
                        if (!TextUtils.isEmpty(imageUrl)) {
                        }
                        if (cVar != null) {
                        }
                        it2 = it;
                        str5 = str;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    class c implements H5DownLoadManager.ZipDownloadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f7829a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ CampaignEx d;
        final /* synthetic */ n e;
        final /* synthetic */ Context f;

        c(String str, String str2, String str3, CampaignEx campaignEx, n nVar, Context context) {
            this.f7829a = str;
            this.b = str2;
            this.c = str3;
            this.d = campaignEx;
            this.e = nVar;
            this.f = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x0199  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onFailed(String str, String str2) {
            String str3;
            String str4;
            String str5;
            String str6;
            boolean z;
            Exception exc;
            String str7;
            char c;
            try {
                ResDownloadCheckManager.getInstance().setZipDownloadDone(str2, false);
                Message messageObtain = Message.obtain();
                messageObtain.what = 205;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f7829a);
                try {
                    bundle.putString(MBridgeConstans.PLACEMENT_ID, this.b);
                    bundle.putString("request_id", this.c);
                    bundle.putString("url", str2);
                    bundle.putString("key", this.f7829a + "_" + this.c + "_" + this.d.getSecondRequestIndex());
                    bundle.putString("message", str);
                    messageObtain.setData(bundle);
                    b.this.f7826a.sendMessage(messageObtain);
                    if (this.e != null) {
                        try {
                            c = 28037;
                        } catch (Exception e) {
                            e = e;
                            c = 28037;
                        }
                        try {
                            this.e.a(str2, this.c, b.b(880005, new MBridgeIds(this.b, this.f7829a, this.c), "", null, null));
                        } catch (Exception e2) {
                            e = e2;
                            try {
                                q0.b("RewardCampaignsResourceManager", e.getMessage());
                            } catch (Exception e3) {
                                str3 = "RewardCampaignsResourceManager";
                                str4 = "";
                                str5 = "message";
                                z = false;
                                exc = e3;
                                str6 = "_";
                                ResDownloadCheckManager.getInstance().setZipDownloadDone(str2, z);
                                Message messageObtain2 = Message.obtain();
                                messageObtain2.what = 105;
                                Bundle bundle2 = new Bundle();
                                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f7829a);
                                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.b);
                                bundle2.putString("request_id", this.c);
                                bundle2.putString("key", this.f7829a + str6 + this.c + str6 + this.d.getSecondRequestIndex());
                                bundle2.putString("url", str2);
                                bundle2.putString(str5, exc.getMessage());
                                messageObtain2.setData(bundle2);
                                b.this.f7826a.sendMessage(messageObtain2);
                                if (this.e != null) {
                                }
                                q0.b(str7, exc.getLocalizedMessage());
                            }
                        }
                    } else {
                        c = 28037;
                    }
                    try {
                        try {
                            try {
                                str4 = "";
                                str5 = "message";
                                str6 = "_";
                                str3 = "RewardCampaignsResourceManager";
                                z = false;
                            } catch (Exception e4) {
                                e = e4;
                                str3 = "RewardCampaignsResourceManager";
                                str4 = "";
                                str5 = "message";
                                str6 = "_";
                                z = false;
                            }
                            try {
                                b.this.a(this.f, 3, this.d, str2, str, this.f7829a, "");
                            } catch (Exception e5) {
                                e = e5;
                                exc = e;
                                ResDownloadCheckManager.getInstance().setZipDownloadDone(str2, z);
                                Message messageObtain22 = Message.obtain();
                                messageObtain22.what = 105;
                                Bundle bundle22 = new Bundle();
                                bundle22.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f7829a);
                                bundle22.putString(MBridgeConstans.PLACEMENT_ID, this.b);
                                bundle22.putString("request_id", this.c);
                                bundle22.putString("key", this.f7829a + str6 + this.c + str6 + this.d.getSecondRequestIndex());
                                bundle22.putString("url", str2);
                                bundle22.putString(str5, exc.getMessage());
                                messageObtain22.setData(bundle22);
                                b.this.f7826a.sendMessage(messageObtain22);
                                if (this.e != null) {
                                }
                                q0.b(str7, exc.getLocalizedMessage());
                            }
                        } catch (Exception e6) {
                            e = e6;
                            str3 = "RewardCampaignsResourceManager";
                            str4 = "";
                            str5 = "message";
                            z = false;
                            str6 = "_";
                        }
                    } catch (Exception e7) {
                        e = e7;
                        str3 = "RewardCampaignsResourceManager";
                        str4 = "";
                        str5 = "message";
                        z = false;
                        str6 = "_";
                        exc = e;
                        ResDownloadCheckManager.getInstance().setZipDownloadDone(str2, z);
                        Message messageObtain222 = Message.obtain();
                        messageObtain222.what = 105;
                        Bundle bundle222 = new Bundle();
                        bundle222.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f7829a);
                        bundle222.putString(MBridgeConstans.PLACEMENT_ID, this.b);
                        bundle222.putString("request_id", this.c);
                        bundle222.putString("key", this.f7829a + str6 + this.c + str6 + this.d.getSecondRequestIndex());
                        bundle222.putString("url", str2);
                        bundle222.putString(str5, exc.getMessage());
                        messageObtain222.setData(bundle222);
                        b.this.f7826a.sendMessage(messageObtain222);
                        if (this.e != null) {
                            try {
                                this.e.a(str2, this.c, b.b(880005, new MBridgeIds(this.b, this.f7829a, this.c), str4, exc, null));
                                str7 = str3;
                            } catch (Exception e8) {
                                str7 = str3;
                                q0.b(str7, e8.getMessage());
                                q0.b(str7, exc.getLocalizedMessage());
                            }
                        } else {
                            str7 = str3;
                        }
                        q0.b(str7, exc.getLocalizedMessage());
                    }
                } catch (Exception e9) {
                    e = e9;
                    str3 = "RewardCampaignsResourceManager";
                }
            } catch (Exception e10) {
                e = e10;
                str3 = "RewardCampaignsResourceManager";
                str4 = "";
                str5 = "message";
                str6 = "_";
                z = false;
            }
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z) {
            try {
                q0.a("RewardCampaignsResourceManager", "zip btl template download success");
                ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
                Message messageObtain = Message.obtain();
                messageObtain.what = 105;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f7829a);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.b);
                bundle.putString("request_id", this.c);
                bundle.putString("key", this.f7829a + "_" + this.c + "_" + this.d.getSecondRequestIndex());
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                b.this.f7826a.sendMessage(messageObtain);
                n nVar = this.e;
                if (nVar != null) {
                    nVar.a(this.b, this.f7829a, this.c, str);
                }
                if (z) {
                    return;
                }
                b.this.a(this.f, 1, this.d, str, "", this.f7829a, str2);
            } catch (Exception e) {
                ResDownloadCheckManager.getInstance().setZipDownloadDone(str, false);
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 205;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f7829a);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.b);
                bundle2.putString("request_id", this.c);
                bundle2.putString("key", this.f7829a + "_" + this.c + "_" + this.d.getSecondRequestIndex());
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                b.this.f7826a.sendMessage(messageObtain2);
                if (this.e != null) {
                    try {
                        this.e.a(str, this.c, b.b(880005, new MBridgeIds(this.b, this.f7829a, this.c), "", e, null));
                    } catch (Exception e2) {
                        q0.b("RewardCampaignsResourceManager", e2.getMessage());
                    }
                }
                b.this.a(this.f, 3, this.d, str, e.getLocalizedMessage(), this.f7829a, str2);
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                }
            }
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f7830a;
        final /* synthetic */ Context b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;

        d(CampaignEx campaignEx, Context context, int i, String str, String str2, String str3, String str4) {
            this.f7830a = campaignEx;
            this.b = context;
            this.c = i;
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.g = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7830a == null || this.b == null) {
                return;
            }
            try {
                com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                nVar.j("m_download_end");
                Context context = this.b;
                if (context != null) {
                    nVar.c(m0.s(context.getApplicationContext()));
                }
                nVar.d(this.c);
                CampaignEx campaignEx = this.f7830a;
                if (campaignEx != null) {
                    nVar.b(campaignEx.getId());
                    nVar.n(this.f7830a.getRequestId());
                    nVar.k(this.f7830a.getCurrentLocalRid());
                    nVar.o(this.f7830a.getRequestIdNotice());
                }
                nVar.b("url", this.d);
                nVar.t(this.d);
                nVar.m(this.e);
                nVar.u(this.f);
                if (!TextUtils.isEmpty(this.g)) {
                    nVar.q(this.g);
                }
                nVar.e(1);
                nVar.b("scenes", "1");
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a(nVar, this.f7830a);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                }
            }
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f7831a;
        final /* synthetic */ WindVaneWebView b;
        final /* synthetic */ CampaignEx c;
        final /* synthetic */ CopyOnWriteArrayList d;
        final /* synthetic */ String e;
        final /* synthetic */ com.mbridge.msdk.videocommon.setting.c f;
        final /* synthetic */ String g;

        e(boolean z, WindVaneWebView windVaneWebView, CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, String str, com.mbridge.msdk.videocommon.setting.c cVar, String str2) {
            this.f7831a = z;
            this.b = windVaneWebView;
            this.c = campaignEx;
            this.d = copyOnWriteArrayList;
            this.e = str;
            this.f = cVar;
            this.g = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.f7831a, this.b, this.c.getRewardTemplateMode().j(), 0, this.c, (CopyOnWriteArrayList<CampaignEx>) this.d, H5DownLoadManager.getInstance().getH5ResAddress(this.c.getRewardTemplateMode().j()), this.e, this.f, this.g, b.this.b);
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f7832a;
        boolean b;
        int c;
        int d;
        String e;
        String f;
        int g;
        CopyOnWriteArrayList<CampaignEx> h;
        CopyOnWriteArrayList<CampaignEx> i;

        public f(boolean z, boolean z2, int i, int i2, String str, String str2, int i3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f7832a = z;
            this.b = z2;
            this.c = i;
            this.d = i2;
            this.e = str;
            this.f = str2;
            this.g = i3;
            this.h = copyOnWriteArrayList;
            this.i = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public interface h {
        void a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList);

        void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.foundation.error.b bVar);
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    private static final class i implements H5DownLoadManager.IH5SourceDownloadListener {
        private int b;
        private final String c;
        private final String d;
        private final String e;
        private CampaignEx f;
        private n g;
        private Handler h;
        private CopyOnWriteArrayList<CampaignEx> i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7835a = false;
        private final long j = System.currentTimeMillis();

        /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f7836a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;

            a(int i, long j, String str, String str2, String str3) {
                this.f7836a = i;
                this.b = j;
                this.c = str;
                this.d = str2;
                this.e = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (i.this.f == null) {
                    return;
                }
                try {
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n("m_download_end", this.f7836a, this.b + "", this.c, i.this.f.getId(), i.this.d, this.d, "2");
                    nVar.n(i.this.f.getRequestId());
                    nVar.k(i.this.f.getCurrentLocalRid());
                    nVar.o(i.this.f.getRequestIdNotice());
                    nVar.b(i.this.f.getId());
                    nVar.a(i.this.f.getAdSpaceT());
                    nVar.b("scenes", "1");
                    nVar.b("url", this.c);
                    if (i.this.f.getAdType() == 287) {
                        nVar.a(ExifInterface.GPS_MEASUREMENT_3D);
                    } else if (i.this.f.getAdType() == 94) {
                        nVar.a("1");
                    }
                    if (!TextUtils.isEmpty(this.e)) {
                        nVar.q(this.e);
                    }
                    b.b(nVar, i.this.f);
                    com.mbridge.msdk.foundation.same.report.g.a(nVar, i.this.d, i.this.f);
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                    }
                }
            }
        }

        public i(int i, String str, String str2, String str3, CampaignEx campaignEx, n nVar, Handler handler, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.b = i;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = campaignEx;
            this.g = nVar;
            this.h = handler;
            this.i = copyOnWriteArrayList;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, false);
            int i = this.b;
            if (i == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 201;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle.putString("request_id", this.e);
                bundle.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle.putString("url", str);
                bundle.putString("message", str2);
                messageObtain.setData(bundle);
                this.h.sendMessage(messageObtain);
                return;
            }
            if (i == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle2.putString("request_id", this.e);
                bundle2.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle2.putString("url", str);
                bundle2.putString("message", str2);
                messageObtain2.setData(bundle2);
                this.h.sendMessage(messageObtain2);
                if (this.f7835a) {
                    a(3, System.currentTimeMillis() - this.j, str, "url download failed", "");
                }
            } else if (i == 859) {
                Message messageObtain3 = Message.obtain();
                messageObtain3.what = 205;
                Bundle bundle3 = new Bundle();
                bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.d);
                bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle3.putString("request_id", this.e);
                bundle3.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle3.putString("message", str2);
                messageObtain3.setData(bundle3);
                this.h.sendMessage(messageObtain3);
                if (this.g != null) {
                    try {
                        this.g.a(str, this.e, b.b(880006, new MBridgeIds(this.c, this.d, this.e), str2, null, null));
                    } catch (Exception e) {
                        q0.b("RewardCampaignsResourceManager", e.getMessage());
                    }
                }
            }
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
            int i = this.b;
            if (i == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle.putString("request_id", this.e);
                bundle.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                this.h.sendMessage(messageObtain);
                return;
            }
            if (i == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle2.putString("request_id", this.e);
                bundle2.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                this.h.sendMessage(messageObtain2);
                if (this.f7835a) {
                    a(1, System.currentTimeMillis() - this.j, str, "", str2);
                }
            } else if (i == 859) {
                Message messageObtain3 = Message.obtain();
                messageObtain3.what = 105;
                Bundle bundle3 = new Bundle();
                bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.d);
                bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle3.putString("request_id", this.e);
                bundle3.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                messageObtain3.setData(bundle3);
                this.h.sendMessage(messageObtain3);
                n nVar = this.g;
                if (nVar != null) {
                    nVar.a(this.c, this.d, this.e, str);
                }
            }
        }

        public void a(boolean z) {
            this.f7835a = z;
        }

        private void a(int i, long j, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a(i, j, str, str2, str3));
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    private static final class j implements com.mbridge.msdk.foundation.same.image.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f7837a;
        private int b;
        private String c;
        private String d;
        private String e;
        private CampaignEx f;

        /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f7838a;

            a(String str) {
                this.f7838a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (j.this.f != null) {
                    try {
                        com.mbridge.msdk.foundation.db.n nVarA = com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.n().d()));
                        q0.a("RewardCampaignsResourceManager", "campaign is null");
                        com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                        nVar.j("2000044");
                        nVar.c(m0.s(com.mbridge.msdk.foundation.controller.c.n().d()));
                        nVar.b(j.this.f.getId());
                        nVar.i(j.this.f.getImageUrl());
                        nVar.n(j.this.f.getRequestId());
                        nVar.k(j.this.f.getCurrentLocalRid());
                        nVar.o(j.this.f.getRequestIdNotice());
                        nVar.u(j.this.c);
                        nVar.m(this.f7838a);
                        nVar.b("scenes", "1");
                        nVarA.a(nVar);
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            q0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                        }
                    }
                }
            }
        }

        public j(Handler handler, int i, String str, String str2, String str3, CampaignEx campaignEx) {
            this.f7837a = handler;
            this.b = i;
            this.d = str;
            this.c = str2;
            this.e = str3;
            this.f = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            Message messageObtain = Message.obtain();
            messageObtain.what = this.b == 0 ? 202 : 204;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
            bundle.putString("request_id", this.e);
            bundle.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
            messageObtain.setData(bundle);
            this.f7837a.sendMessage(messageObtain);
            a aVar = new a(str);
            if (com.mbridge.msdk.foundation.controller.d.a().e()) {
                com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
            } else {
                aVar.run();
            }
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            ResDownloadCheckManager.getInstance().setImageDownloadDone(str, true);
            Message messageObtain = Message.obtain();
            messageObtain.what = this.b == 0 ? 102 : 104;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
            bundle.putString("request_id", this.e);
            bundle.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
            messageObtain.setData(bundle);
            this.f7837a.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    private static final class l implements H5DownLoadManager.ZipDownloadListener {
        private Context b;
        private String c;
        private String d;
        private String e;
        private CampaignEx f;
        private int g;
        private Handler h;
        private n i;
        private CopyOnWriteArrayList<CampaignEx> j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7840a = false;
        private long k = System.currentTimeMillis();

        /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f7841a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;

            a(int i, String str, String str2, String str3) {
                this.f7841a = i;
                this.b = str;
                this.c = str2;
                this.d = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (l.this.f == null || l.this.b == null) {
                    return;
                }
                try {
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                    nVar.j("m_download_end");
                    if (l.this.b != null) {
                        nVar.c(m0.s(l.this.b.getApplicationContext()));
                    }
                    nVar.d(this.f7841a);
                    if (l.this.f != null) {
                        nVar.b(l.this.f.getId());
                        nVar.n(l.this.f.getRequestId());
                        nVar.k(l.this.f.getCurrentLocalRid());
                        nVar.o(l.this.f.getRequestIdNotice());
                    }
                    nVar.t(this.b);
                    nVar.m(this.c);
                    nVar.u(l.this.c);
                    if (!TextUtils.isEmpty(this.d)) {
                        nVar.q(this.d);
                    }
                    nVar.e(2);
                    nVar.b("scenes", "1");
                    nVar.b("url", this.b);
                    b.b(nVar, l.this.f);
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a(nVar, l.this.f);
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$l$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
        class RunnableC1439b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f7842a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;

            RunnableC1439b(int i, long j, String str, String str2, String str3) {
                this.f7842a = i;
                this.b = j;
                this.c = str;
                this.d = str2;
                this.e = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (l.this.f == null) {
                    return;
                }
                try {
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n("m_download_end", this.f7842a, this.b + "", this.c, l.this.f.getId(), l.this.c, this.d, "1");
                    nVar.n(l.this.f.getRequestId());
                    nVar.k(l.this.f.getCurrentLocalRid());
                    nVar.o(l.this.f.getRequestIdNotice());
                    nVar.b(l.this.f.getId());
                    nVar.a(l.this.f.getAdSpaceT());
                    nVar.q(this.e);
                    nVar.b("scenes", "1");
                    if (l.this.f.getAdType() == 287) {
                        nVar.a(ExifInterface.GPS_MEASUREMENT_3D);
                    } else if (l.this.f.getAdType() == 94) {
                        nVar.a("1");
                    }
                    nVar.b("url", this.c);
                    nVar.e(3);
                    b.b(nVar, l.this.f);
                    com.mbridge.msdk.foundation.same.report.g.a(nVar, l.this.c, l.this.f);
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                    }
                }
            }
        }

        public l(Context context, String str, String str2, String str3, CampaignEx campaignEx, int i, Handler handler, n nVar, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.b = context;
            this.d = str;
            this.c = str2;
            this.e = str3;
            this.f = campaignEx;
            this.g = i;
            this.h = handler;
            this.i = nVar;
            this.j = copyOnWriteArrayList;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str2, false);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
            int i = this.g;
            if (i == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle.putString("request_id", this.e);
                bundle.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle.putString("url", str2);
                bundle.putString("message", str);
                messageObtain.setData(bundle);
                this.h.sendMessage(messageObtain);
                return;
            }
            if (i == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle2.putString("request_id", this.e);
                bundle2.putString("url", str2);
                bundle2.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle2.putString("message", str);
                messageObtain2.setData(bundle2);
                this.h.sendMessage(messageObtain2);
                if (this.f7840a) {
                    a(3, jCurrentTimeMillis, str2, "zip download failed", "");
                }
            } else if (i == 859) {
                Message messageObtain3 = Message.obtain();
                messageObtain3.what = 203;
                Bundle bundle3 = new Bundle();
                bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
                bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle3.putString("request_id", this.e);
                bundle3.putString("url", str2);
                bundle3.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle3.putString("message", str);
                messageObtain3.setData(bundle3);
                this.h.sendMessage(messageObtain3);
                if (this.i != null) {
                    try {
                        this.i.a(str2, this.e, b.b(880006, new MBridgeIds(this.d, this.c, this.e), "", null, null));
                    } catch (Exception e) {
                        q0.b("RewardCampaignsResourceManager", e.getMessage());
                    }
                }
                a(3, str2, str, "");
            }
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
            int i = this.g;
            if (i == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle.putString("request_id", this.e);
                bundle.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                this.h.sendMessage(messageObtain);
                return;
            }
            if (i == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle2.putString("request_id", this.e);
                bundle2.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                this.h.sendMessage(messageObtain2);
                if (this.f7840a) {
                    a(1, jCurrentTimeMillis, str, "", str2);
                    return;
                }
                return;
            }
            if (i != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 103;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.d);
            bundle3.putString("request_id", this.e);
            bundle3.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
            messageObtain3.setData(bundle3);
            this.h.sendMessage(messageObtain3);
            n nVar = this.i;
            if (nVar != null) {
                nVar.a(this.d, this.c, this.e, str);
            }
            if (z) {
                return;
            }
            a(1, str, "", str2);
        }

        public void a(boolean z) {
            this.f7840a = z;
        }

        private void a(int i, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a(i, str, str2, str3));
        }

        private void a(int i, long j, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new RunnableC1439b(i, j, str, str2, str3));
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    private static final class m extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f7843a;
        private ConcurrentHashMap<String, h> b;
        private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> c;

        public m(Looper looper) {
            super(looper);
            this.b = new ConcurrentHashMap<>();
            this.c = new ConcurrentHashMap<>();
        }

        public void a(String str, h hVar) {
            this.b.put(str, hVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:74:0x017e, code lost:
        
            if (r18.getRsIgnoreCheckRule().contains(0) != false) goto L263;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v10 */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r10v17 */
        /* JADX WARN: Type inference failed for: r10v18 */
        /* JADX WARN: Type inference failed for: r10v19 */
        /* JADX WARN: Type inference failed for: r10v20 */
        /* JADX WARN: Type inference failed for: r10v21 */
        /* JADX WARN: Type inference failed for: r10v22, types: [com.mbridge.msdk.videocommon.download.b] */
        /* JADX WARN: Type inference failed for: r10v23 */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v33 */
        /* JADX WARN: Type inference failed for: r10v34 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r10v8, types: [com.mbridge.msdk.videocommon.download.b] */
        /* JADX WARN: Type inference failed for: r10v9 */
        /* JADX WARN: Type inference failed for: r11v10 */
        /* JADX WARN: Type inference failed for: r11v11 */
        /* JADX WARN: Type inference failed for: r11v12, types: [com.mbridge.msdk.foundation.entity.CampaignEx] */
        /* JADX WARN: Type inference failed for: r11v13 */
        /* JADX WARN: Type inference failed for: r11v14 */
        /* JADX WARN: Type inference failed for: r11v16 */
        /* JADX WARN: Type inference failed for: r11v17 */
        /* JADX WARN: Type inference failed for: r11v18 */
        /* JADX WARN: Type inference failed for: r11v19 */
        /* JADX WARN: Type inference failed for: r11v20 */
        /* JADX WARN: Type inference failed for: r11v21 */
        /* JADX WARN: Type inference failed for: r11v22 */
        /* JADX WARN: Type inference failed for: r11v23 */
        /* JADX WARN: Type inference failed for: r11v24 */
        /* JADX WARN: Type inference failed for: r11v25 */
        /* JADX WARN: Type inference failed for: r11v26 */
        /* JADX WARN: Type inference failed for: r11v27 */
        /* JADX WARN: Type inference failed for: r11v29 */
        /* JADX WARN: Type inference failed for: r11v30 */
        /* JADX WARN: Type inference failed for: r11v31 */
        /* JADX WARN: Type inference failed for: r11v32 */
        /* JADX WARN: Type inference failed for: r11v33 */
        /* JADX WARN: Type inference failed for: r11v34 */
        /* JADX WARN: Type inference failed for: r11v35 */
        /* JADX WARN: Type inference failed for: r11v36 */
        /* JADX WARN: Type inference failed for: r11v37 */
        /* JADX WARN: Type inference failed for: r11v38 */
        /* JADX WARN: Type inference failed for: r11v39 */
        /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r13v10 */
        /* JADX WARN: Type inference failed for: r13v11 */
        /* JADX WARN: Type inference failed for: r13v12 */
        /* JADX WARN: Type inference failed for: r13v13 */
        /* JADX WARN: Type inference failed for: r13v14, types: [boolean] */
        /* JADX WARN: Type inference failed for: r13v16 */
        /* JADX WARN: Type inference failed for: r13v17 */
        /* JADX WARN: Type inference failed for: r13v18 */
        /* JADX WARN: Type inference failed for: r13v19 */
        /* JADX WARN: Type inference failed for: r13v2, types: [int] */
        /* JADX WARN: Type inference failed for: r13v20 */
        /* JADX WARN: Type inference failed for: r13v21 */
        /* JADX WARN: Type inference failed for: r13v22 */
        /* JADX WARN: Type inference failed for: r13v23 */
        /* JADX WARN: Type inference failed for: r13v24 */
        /* JADX WARN: Type inference failed for: r13v25 */
        /* JADX WARN: Type inference failed for: r13v26 */
        /* JADX WARN: Type inference failed for: r13v27 */
        /* JADX WARN: Type inference failed for: r13v28 */
        /* JADX WARN: Type inference failed for: r13v29 */
        /* JADX WARN: Type inference failed for: r13v3 */
        /* JADX WARN: Type inference failed for: r13v30 */
        /* JADX WARN: Type inference failed for: r13v31 */
        /* JADX WARN: Type inference failed for: r13v32 */
        /* JADX WARN: Type inference failed for: r13v4 */
        /* JADX WARN: Type inference failed for: r13v5 */
        /* JADX WARN: Type inference failed for: r13v6 */
        /* JADX WARN: Type inference failed for: r13v7 */
        /* JADX WARN: Type inference failed for: r13v8 */
        /* JADX WARN: Type inference failed for: r13v9, types: [boolean] */
        /* JADX WARN: Type inference failed for: r2v10 */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v15 */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v30 */
        /* JADX WARN: Type inference failed for: r2v31 */
        /* JADX WARN: Type inference failed for: r2v32 */
        /* JADX WARN: Type inference failed for: r2v33 */
        /* JADX WARN: Type inference failed for: r2v4, types: [int] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v7 */
        /* JADX WARN: Type inference failed for: r2v8 */
        /* JADX WARN: Type inference failed for: r2v9 */
        /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v10 */
        /* JADX WARN: Type inference failed for: r3v11 */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v16 */
        /* JADX WARN: Type inference failed for: r3v17 */
        /* JADX WARN: Type inference failed for: r3v18 */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v20 */
        /* JADX WARN: Type inference failed for: r3v21 */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v6 */
        /* JADX WARN: Type inference failed for: r3v7 */
        /* JADX WARN: Type inference failed for: r3v8 */
        /* JADX WARN: Type inference failed for: r3v9 */
        /* JADX WARN: Type inference failed for: r8v2, types: [com.mbridge.msdk.reward.adapter.b$h] */
        /* JADX WARN: Type inference failed for: r9v15 */
        /* JADX WARN: Type inference failed for: r9v16 */
        /* JADX WARN: Type inference failed for: r9v17 */
        /* JADX WARN: Type inference failed for: r9v18 */
        /* JADX WARN: Type inference failed for: r9v19 */
        /* JADX WARN: Type inference failed for: r9v28 */
        /* JADX WARN: Type inference failed for: r9v29, types: [java.lang.String] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:248:0x0479 -> B:249:0x047a). Please report as a decompilation issue!!! */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void handleMessage(Message message) {
            boolean z;
            boolean zA;
            ?? r10;
            ?? r2;
            ?? r11;
            ?? r9;
            String string;
            int i;
            Object obj;
            Bundle data = message.getData();
            ?? string2 = data.getString(MBridgeConstans.PLACEMENT_ID);
            String string3 = data.getString(MBridgeConstans.PROPERTIES_UNIT_ID);
            String string4 = data.getString("request_id");
            String string5 = data.getString("key");
            f fVar = (f) b.g.get(string5);
            h hVar = this.b.get(string5);
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.c.get(string5);
            int i2 = message.what;
            switch (i2) {
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                case 105:
                case 106:
                    break;
                default:
                    switch (i2) {
                        case 200:
                        case 201:
                        case 203:
                        case 205:
                            if (fVar != null && hVar != 0) {
                                String string6 = data.getString("message");
                                if (string6 == null) {
                                    string6 = "";
                                }
                                ?? C = b.c(message.what);
                                ?? r112 = "resource download failed " + b.d(message.what) + ServerSentEventKt.SPACE + string6;
                                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = fVar.h;
                                CampaignEx campaignEx = (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.size() <= 0) ? null : fVar.h.get(0);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    r10 = r112;
                                    r2 = C == true ? 1 : 0;
                                    string2 = string2;
                                    C = C;
                                }
                                if (fVar.f7832a && fVar.i != null) {
                                    try {
                                    } catch (Exception e2) {
                                        e = e2;
                                        r9 = r112;
                                        r2 = C;
                                    }
                                    if (fVar.c != 1) {
                                        try {
                                            string = data.getString("url");
                                            i = message.what;
                                        } catch (Exception e3) {
                                            e = e3;
                                            r9 = r112;
                                            r2 = C;
                                            C = C;
                                        }
                                        try {
                                            if (i == 200) {
                                                if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                                    q0.c("RewardCampaignsResourceManager", "Is TPL but  video download fail but hit ignoreCheckRule");
                                                } else {
                                                    for (int i3 = 0; i3 < fVar.i.size(); i3++) {
                                                        if (fVar.i.get(i3).getVideoUrlEncode().equals(string)) {
                                                            fVar.i.remove(i3);
                                                        }
                                                    }
                                                    b.g.remove(string5);
                                                    b.g.put(string5, fVar);
                                                }
                                            } else if (i == 201) {
                                                if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                    q0.c("RewardCampaignsResourceManager", "Is TPL but download endcard fail but hit ignoreCheckRule");
                                                } else {
                                                    for (int i4 = 0; i4 < fVar.i.size(); i4++) {
                                                        CampaignEx campaignEx2 = fVar.i.get(i4);
                                                        if (campaignEx2.getRewardTemplateMode() != null && campaignEx2.getRewardTemplateMode().h().equals(string)) {
                                                            fVar.i.remove(i4);
                                                        }
                                                        if (!TextUtils.isEmpty(campaignEx2.getendcard_url()) && campaignEx2.getendcard_url().equals(string)) {
                                                            fVar.i.remove(i4);
                                                        }
                                                    }
                                                    b.g.remove(string5);
                                                    b.g.put(string5, fVar);
                                                }
                                            } else if (i == 203) {
                                                if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
                                                    q0.c("RewardCampaignsResourceManager", "Is TPL but download template fail but hit ignoreCheckRule");
                                                } else {
                                                    for (int i5 = 0; i5 < fVar.i.size(); i5++) {
                                                        CampaignEx campaignEx3 = fVar.i.get(i5);
                                                        if (campaignEx3.getRewardTemplateMode() != null && campaignEx3.getRewardTemplateMode().j().equals(string)) {
                                                            fVar.i.remove(i5);
                                                        }
                                                    }
                                                    b.g.remove(string5);
                                                    b.g.put(string5, fVar);
                                                }
                                            } else if (i == 205) {
                                                if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(3)) {
                                                    q0.c("RewardCampaignsResourceManager", "Is TPL but download BTL Template fail but hit ignoreCheckRule");
                                                } else {
                                                    fVar.i.clear();
                                                    b.g.remove(string5);
                                                    b.g.put(string5, fVar);
                                                }
                                            }
                                            ?? bVar = com.mbridge.msdk.videocommon.download.b.getInstance();
                                            String str = fVar.e;
                                            r2 = C;
                                            try {
                                                C = fVar.b;
                                                r9 = r112;
                                                r112 = 94;
                                                try {
                                                    if (bVar.a(94, str, C, fVar.d, fVar.f7832a, fVar.c, copyOnWriteArrayList)) {
                                                        try {
                                                            hVar.a(string2, string3, string4, fVar.h);
                                                            this.b.remove(string5);
                                                            b.g.remove(string5);
                                                            this.c.remove(string5);
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            r10 = r9;
                                                            r2 = r2;
                                                            string2 = string2;
                                                            C = C;
                                                            r11 = 0;
                                                            MBridgeIds mBridgeIds = new MBridgeIds(string2, string3, string4);
                                                            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList3 = fVar.h;
                                                            hVar.a(copyOnWriteArrayList3, b.b(r2, mBridgeIds, r10, e, r11));
                                                            string2 = copyOnWriteArrayList3;
                                                            r112 = r11;
                                                            C = C;
                                                            return;
                                                        }
                                                    } else {
                                                        string2 = string2;
                                                        C = C;
                                                        if (fVar.i.size() == 0) {
                                                            r11 = 0;
                                                            try {
                                                                hVar.a(fVar.h, b.b(r2 == true ? 1 : 0, new MBridgeIds(string2, string3, string4), r9, null, null));
                                                                this.b.remove(string5);
                                                                b.g.remove(string5);
                                                                this.c.remove(string5);
                                                            } catch (Exception e5) {
                                                                e = e5;
                                                            }
                                                        }
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    r11 = 0;
                                                }
                                            } catch (Exception e7) {
                                                e = e7;
                                                r9 = r112;
                                                r2 = r2;
                                                C = C;
                                                r11 = 0;
                                            }
                                        } catch (Exception e8) {
                                            e = e8;
                                            r10 = r112;
                                            r2 = C;
                                            r11 = 0;
                                            MBridgeIds mBridgeIds2 = new MBridgeIds(string2, string3, string4);
                                            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList32 = fVar.h;
                                            hVar.a(copyOnWriteArrayList32, b.b(r2, mBridgeIds2, r10, e, r11));
                                            string2 = copyOnWriteArrayList32;
                                            r112 = r11;
                                            C = C;
                                        }
                                        r10 = r9;
                                        MBridgeIds mBridgeIds22 = new MBridgeIds(string2, string3, string4);
                                        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList322 = fVar.h;
                                        hVar.a(copyOnWriteArrayList322, b.b(r2, mBridgeIds22, r10, e, r11));
                                        string2 = copyOnWriteArrayList322;
                                        r112 = r11;
                                        C = C;
                                        break;
                                    } else {
                                        if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                                            int i6 = message.what;
                                            if (i6 == 200) {
                                                string2 = string2;
                                                r112 = r112;
                                                C = C;
                                                break;
                                            } else if (i6 != 201) {
                                                if (i6 != 203) {
                                                    if (i6 == 205) {
                                                        if (campaignEx.getRsIgnoreCheckRule().contains(3)) {
                                                            string2 = string2;
                                                            r112 = r112;
                                                            C = C;
                                                        } else {
                                                            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList4 = fVar.h;
                                                            if (copyOnWriteArrayList4 != null && copyOnWriteArrayList4.size() > 0) {
                                                                CampaignEx campaignEx4 = fVar.h.get(0);
                                                                if (campaignEx4.getCMPTEntryUrl().equals(campaignEx4.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                                    string2 = string2;
                                                                    r112 = r112;
                                                                    C = C;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (campaignEx.getRsIgnoreCheckRule().contains(1)) {
                                                    string2 = string2;
                                                    r112 = r112;
                                                    C = C;
                                                }
                                            } else if (campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                string2 = string2;
                                                r112 = r112;
                                                C = C;
                                            }
                                            MBridgeIds mBridgeIds222 = new MBridgeIds(string2, string3, string4);
                                            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList3222 = fVar.h;
                                            hVar.a(copyOnWriteArrayList3222, b.b(r2, mBridgeIds222, r10, e, r11));
                                            string2 = copyOnWriteArrayList3222;
                                            r112 = r11;
                                            C = C;
                                        }
                                        try {
                                            obj = null;
                                        } catch (Exception e9) {
                                            e = e9;
                                            obj = null;
                                        }
                                        try {
                                            hVar.a(fVar.h, b.b(C, new MBridgeIds(string2, string3, string4), r112, null, null));
                                            this.b.remove(string5);
                                            b.g.remove(string5);
                                            this.c.remove(string5);
                                        } catch (Exception e10) {
                                            e = e10;
                                            r10 = r112;
                                            r2 = C;
                                            r11 = obj;
                                            MBridgeIds mBridgeIds2222 = new MBridgeIds(string2, string3, string4);
                                            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList32222 = fVar.h;
                                            hVar.a(copyOnWriteArrayList32222, b.b(r2, mBridgeIds2222, r10, e, r11));
                                            string2 = copyOnWriteArrayList32222;
                                            r112 = r11;
                                            C = C;
                                            return;
                                        }
                                    }
                                } else {
                                    r2 = C;
                                    r11 = 0;
                                    r11 = 0;
                                    C = r112;
                                    try {
                                        ?? bVar2 = com.mbridge.msdk.videocommon.download.b.getInstance();
                                        String str2 = fVar.e;
                                        try {
                                            C = fVar.b;
                                            try {
                                                r112 = 94;
                                                r112 = 94;
                                                r112 = 94;
                                                r112 = 94;
                                            } catch (Exception e11) {
                                                e = e11;
                                                r10 = C;
                                                r2 = r2;
                                                string2 = string2;
                                                C = C;
                                            }
                                            try {
                                                if (bVar2.a(94, str2, C, fVar.d, fVar.f7832a, fVar.c, copyOnWriteArrayList)) {
                                                    hVar.a(string2, string3, string4, fVar.h);
                                                    r10 = C;
                                                    r11 = 0;
                                                } else {
                                                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                                                        int i7 = message.what;
                                                        if (i7 != 200) {
                                                            if (i7 != 201) {
                                                                if (i7 != 203) {
                                                                    if (i7 == 205 && campaignEx.getRsIgnoreCheckRule().contains(3)) {
                                                                        string2 = string2;
                                                                        C = C;
                                                                    }
                                                                } else if (campaignEx.getRsIgnoreCheckRule().contains(1)) {
                                                                    string2 = string2;
                                                                    C = C;
                                                                }
                                                            } else if (campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                                string2 = string2;
                                                                C = C;
                                                            }
                                                        } else if (campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                                            string2 = string2;
                                                            C = C;
                                                        }
                                                    }
                                                    r10 = C;
                                                    r11 = 0;
                                                    r11 = 0;
                                                    try {
                                                        hVar.a(fVar.h, b.b(r2 == true ? 1 : 0, new MBridgeIds(string2, string3, string4), r10, null, null));
                                                        r10 = r10;
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                    }
                                                }
                                                this.b.remove(string5);
                                                b.g.remove(string5);
                                                this.c.remove(string5);
                                            } catch (Exception e13) {
                                                e = e13;
                                                r10 = C;
                                                r2 = r2;
                                                string2 = string2;
                                                C = C;
                                                r11 = 0;
                                            }
                                        } catch (Exception e14) {
                                            e = e14;
                                            r10 = C;
                                        }
                                    } catch (Exception e15) {
                                        e = e15;
                                        r10 = C;
                                    }
                                }
                                break;
                            }
                            break;
                    }
                    return;
            }
            if (fVar == null || hVar == 0) {
                return;
            }
            try {
                z = false;
            } catch (Exception e16) {
                e = e16;
                z = false;
            }
            try {
                zA = com.mbridge.msdk.videocommon.download.b.getInstance().a(94, fVar.e, fVar.b, fVar.d, fVar.f7832a, fVar.c, copyOnWriteArrayList);
            } catch (Exception e17) {
                e = e17;
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                }
                zA = z;
            }
            if (zA) {
                hVar.a(string2, string3, string4, fVar.h);
                this.b.remove(string5);
                b.g.remove(string5);
                this.c.remove(string5);
            }
        }

        public void a(Context context) {
            this.f7843a = context;
        }

        public void a(String str, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.c.put(str, copyOnWriteArrayList);
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public interface n {
        void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar);

        void a(String str, String str2, String str3, String str4);
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    public interface o {
        void a(String str, String str2, String str3, a.C1490a c1490a, com.mbridge.msdk.foundation.error.b bVar);

        void a(String str, String str2, String str3, String str4, String str5, a.C1490a c1490a);
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    private static class p extends com.mbridge.msdk.mbsignalcommon.listener.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f7844a;
        private Runnable b;
        private final boolean c;
        private final boolean d;
        private String e;
        private final o f;
        private final WindVaneWebView g;
        private final String h;
        private final String i;
        private final String j;
        private final a.C1490a k;
        private final CampaignEx l;
        private CopyOnWriteArrayList<CampaignEx> m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f7845n;
        private boolean o;
        private boolean p;
        private final Runnable q;
        private final Runnable r;

        /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f7846a;
            final /* synthetic */ a.C1490a b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ String f;

            a(o oVar, a.C1490a c1490a, String str, String str2, String str3, String str4) {
                this.f7846a = oVar;
                this.b = c1490a;
                this.c = str;
                this.d = str2;
                this.e = str3;
                this.f = str4;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindVaneWebView windVaneWebViewB;
                a.C1490a c1490a;
                if (this.f7846a != null && (c1490a = this.b) != null) {
                    c1490a.a(true);
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.c + "_" + this.d + "_" + this.e, true);
                    this.f7846a.a(this.c + "_" + this.e, this.f, this.c, this.d, this.e, this.b);
                }
                a.C1490a c1490a2 = this.b;
                if (c1490a2 == null || (windVaneWebViewB = c1490a2.b()) == null) {
                    return;
                }
                try {
                    windVaneWebViewB.release();
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("WindVaneWebView", e.getMessage());
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$p$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
        class RunnableC1440b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f7847a;
            final /* synthetic */ a.C1490a b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ String f;

            RunnableC1440b(o oVar, a.C1490a c1490a, String str, String str2, String str3, String str4) {
                this.f7847a = oVar;
                this.b = c1490a;
                this.c = str;
                this.d = str2;
                this.e = str3;
                this.f = str4;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindVaneWebView windVaneWebViewB;
                a.C1490a c1490a;
                if (this.f7847a != null && (c1490a = this.b) != null) {
                    c1490a.a(true);
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.c + "_" + this.d + "_" + this.e, true);
                    this.f7847a.a(this.c + "_" + this.e, this.f, this.c, this.d, this.e, this.b);
                }
                a.C1490a c1490a2 = this.b;
                if (c1490a2 == null || (windVaneWebViewB = c1490a2.b()) == null) {
                    return;
                }
                try {
                    windVaneWebViewB.release();
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("WindVaneWebView", e.getMessage());
                    }
                }
            }
        }

        public p(Handler handler, Runnable runnable, boolean z, boolean z2, String str, o oVar, WindVaneWebView windVaneWebView, String str2, String str3, String str4, a.C1490a c1490a, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, long j) {
            this.f7844a = handler;
            this.b = runnable;
            this.c = z;
            this.d = z2;
            this.e = str;
            this.f = oVar;
            this.g = windVaneWebView;
            this.h = str2;
            this.i = str4;
            this.j = str3;
            this.k = c1490a;
            this.l = campaignEx;
            this.m = copyOnWriteArrayList;
            this.f7845n = j;
            a aVar = new a(oVar, c1490a, str4, str, str2, str3);
            this.r = aVar;
            this.q = new RunnableC1440b(oVar, c1490a, str4, str, str2, str3);
            if (handler != null) {
                handler.postDelayed(aVar, 5000L);
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i) {
            Handler handler;
            Runnable runnable;
            Runnable runnable2;
            super.a(webView, i);
            Handler handler2 = this.f7844a;
            if (handler2 != null && (runnable2 = this.q) != null) {
                handler2.removeCallbacks(runnable2);
            }
            Handler handler3 = this.f7844a;
            if (handler3 != null && (runnable = this.r) != null) {
                handler3.removeCallbacks(runnable);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 2);
                eVar.a("result", Integer.valueOf(i));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.l, eVar);
            } catch (Throwable th) {
                q0.b("WindVaneWebView", th.getMessage());
            }
            if (this.p) {
                return;
            }
            String str = this.i + "_" + this.h;
            if (i == 1) {
                Runnable runnable3 = this.b;
                if (runnable3 != null && (handler = this.f7844a) != null) {
                    handler.removeCallbacks(runnable3);
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.i + "_" + this.e + "_" + this.h, true);
                a.C1490a c1490a = this.k;
                if (c1490a != null) {
                    c1490a.a(true);
                }
                if (this.c) {
                    if (this.d) {
                        com.mbridge.msdk.videocommon.a.a(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.l.getRequestIdNotice(), this.k);
                    } else {
                        com.mbridge.msdk.videocommon.a.b(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.l.getRequestIdNotice(), this.k);
                    }
                } else if (this.d) {
                    com.mbridge.msdk.videocommon.a.a(94, this.l.getRequestIdNotice(), this.k);
                } else {
                    com.mbridge.msdk.videocommon.a.b(94, this.l.getRequestIdNotice(), this.k);
                }
                o oVar = this.f;
                if (oVar != null) {
                    oVar.a(str, this.j, this.i, this.e, this.h, this.k);
                }
            } else if (this.f != null) {
                this.f.a(str, this.e, this.h, this.k, b.b(880009, new MBridgeIds(this.j, this.i, this.e), "readyState:" + i, null, this.l));
            }
            this.p = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onPageFinished(WebView webView, String str) {
            Runnable runnable;
            Handler handler;
            Runnable runnable2;
            super.onPageFinished(webView, str);
            Handler handler2 = this.f7844a;
            if (handler2 != null && (runnable2 = this.r) != null) {
                handler2.removeCallbacks(runnable2);
            }
            if (this.o) {
                return;
            }
            if (str.contains("wfr=1")) {
                Handler handler3 = this.f7844a;
                if (handler3 != null && (runnable = this.q) != null) {
                    handler3.postDelayed(runnable, 5000L);
                }
            } else {
                String str2 = this.i + "_" + this.h;
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.i + "_" + this.e + "_" + this.h, true);
                Runnable runnable3 = this.b;
                if (runnable3 != null && (handler = this.f7844a) != null) {
                    handler.removeCallbacks(runnable3);
                }
                a.C1490a c1490a = this.k;
                if (c1490a != null) {
                    c1490a.a(true);
                }
                if (this.c) {
                    if (this.l.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.l.getRequestIdNotice(), this.k);
                    } else {
                        com.mbridge.msdk.videocommon.a.b(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.l.getRequestIdNotice(), this.k);
                    }
                } else if (this.l.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(94, this.l.getRequestIdNotice(), this.k);
                } else {
                    com.mbridge.msdk.videocommon.a.b(94, this.l.getRequestIdNotice(), this.k);
                }
                o oVar = this.f;
                if (oVar != null) {
                    oVar.a(str2, this.j, this.i, this.e, this.h, this.k);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
            this.o = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.i + "_" + this.e + "_" + this.h, false);
            Handler handler = this.f7844a;
            if (handler != null) {
                if (this.q != null) {
                    handler.removeCallbacks(this.r);
                }
                Runnable runnable = this.q;
                if (runnable != null) {
                    this.f7844a.removeCallbacks(runnable);
                }
            }
            try {
                String str3 = this.i + "_" + this.h;
                a.C1490a c1490a = this.k;
                if (c1490a != null) {
                    c1490a.a(false);
                }
                if (this.f != null) {
                    this.f.a(str3, this.e, str2, this.k, b.b(880009, new MBridgeIds(this.j, this.i, this.e), i + "#" + str, null, this.l));
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("WindVaneWebView", e.getLocalizedMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.i + "_" + this.e + "_" + this.h, false);
            Handler handler = this.f7844a;
            if (handler != null) {
                if (this.q != null) {
                    handler.removeCallbacks(this.r);
                }
                Runnable runnable = this.q;
                if (runnable != null) {
                    this.f7844a.removeCallbacks(runnable);
                }
            }
            try {
                String str = this.i + "_" + this.h;
                a.C1490a c1490a = this.k;
                if (c1490a != null) {
                    c1490a.a(false);
                }
                if (this.f != null) {
                    this.f.a(str, this.e, this.h, this.k, b.b(880009, new MBridgeIds(this.j, this.i, this.e), "onReceivedSslError:" + (sslError == null ? "" : Integer.valueOf(sslError.getPrimaryError())), null, this.l));
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("WindVaneWebView", e.getLocalizedMessage());
                }
            }
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    private static class q extends com.mbridge.msdk.mbsignalcommon.listener.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7848a;
        private final boolean b;
        private final WindVaneWebView c;
        private final String d;
        private final String e;
        private final a.C1490a f;
        private final CampaignEx g;
        private boolean h;
        private String i;
        private boolean j;
        private boolean k;

        public q(String str, boolean z, WindVaneWebView windVaneWebView, String str2, String str3, a.C1490a c1490a, CampaignEx campaignEx, boolean z2, String str4) {
            this.b = z;
            this.c = windVaneWebView;
            this.d = str2;
            this.e = str3;
            this.f = c1490a;
            this.g = campaignEx;
            this.f7848a = str;
            this.h = z2;
            this.i = str4;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 2);
                eVar.a("result", Integer.valueOf(i));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.g, eVar);
            } catch (Throwable th) {
                q0.b("WindVaneWebView", th.getMessage());
            }
            if (this.k) {
                return;
            }
            if (this.c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.f7848a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", i);
                    jSONObject2.put("error", "");
                    jSONObject.put("data", jSONObject2);
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("WindVaneWebView", e.getLocalizedMessage());
                    }
                }
            }
            String str = this.e + "_" + this.g.getId() + "_" + this.g.getRequestId() + "_" + this.d;
            if (i == 1) {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.e + "_" + this.i + "_" + this.d, true);
                a.C1490a c1490a = this.f;
                if (c1490a != null) {
                    c1490a.a(true);
                }
                if (this.b) {
                    if (this.g.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(str, this.f, false, this.h);
                    } else {
                        com.mbridge.msdk.videocommon.a.a(str, this.f, false, this.h);
                    }
                } else if (this.g.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(str, this.f, false, this.h);
                } else {
                    com.mbridge.msdk.videocommon.a.a(str, this.f, false, this.h);
                }
            } else {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.e + "_" + this.i + "_" + this.d, false);
                a.C1490a c1490a2 = this.f;
                if (c1490a2 != null) {
                    c1490a2.a(false);
                }
            }
            this.k = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onPageFinished(WebView webView, String str) {
            if (this.j) {
                return;
            }
            if (!str.contains("wfr=1")) {
                if (this.c != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", this.f7848a);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "");
                        jSONObject.put("data", jSONObject2);
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.c, "componentReact", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            q0.b("WindVaneWebView", e.getLocalizedMessage());
                        }
                    }
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.e + "_" + this.i + "_" + this.d, true);
                a.C1490a c1490a = this.f;
                if (c1490a != null) {
                    c1490a.a(true);
                }
                String str2 = this.e + "_" + this.g.getId() + "_" + this.g.getRequestId() + "_" + this.d;
                if (this.b) {
                    if (this.g.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.g.getRequestIdNotice(), this.f);
                    } else {
                        com.mbridge.msdk.videocommon.a.a(str2, this.f, false, this.h);
                    }
                } else if (this.g.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(94, this.g.getRequestIdNotice(), this.f);
                } else {
                    com.mbridge.msdk.videocommon.a.a(str2, this.f, false, this.h);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
            this.j = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.e + "_" + this.i + "_" + this.d, false);
            a.C1490a c1490a = this.f;
            if (c1490a != null) {
                c1490a.a(false);
            }
            if (this.c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.f7848a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", 2);
                    jSONObject2.put("error", str);
                    jSONObject.put("data", jSONObject2);
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("WindVaneWebView", e.getLocalizedMessage());
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    private static final class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f7849a = new b(null);
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c(int i2) {
        if (i2 == 200) {
            return 880004;
        }
        if (i2 == 201) {
            return 880007;
        }
        if (i2 != 203) {
            return i2 != 205 ? 880024 : 880005;
        }
        return 880006;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static synchronized String d(int i2) {
        return i2 != 200 ? i2 != 201 ? i2 != 203 ? i2 != 205 ? "unknown" : "tpl" : FileUtils.TEMP_PREFIX : "zip/html" : "video";
    }

    public void c() {
    }

    private b() {
        this.c = CampaignEx.JSON_KEY_LOCAL_REQUEST_ID;
        this.d = "down_type";
        this.e = "h3c";
        this.f = new ArrayList(6);
        HandlerThread handlerThread = new HandlerThread("mb-reward-load-thread");
        g = new ConcurrentHashMap<>();
        handlerThread.start();
        this.f7826a = new m(handlerThread.getLooper());
    }

    public static b b() {
        return r.f7849a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(com.mbridge.msdk.foundation.entity.n nVar, CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.videocommon.setting.c cVarC = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.n().b(), campaignEx.getCampaignUnitId());
            if (cVarC != null) {
                nVar.s(cVarC.x());
            }
            com.mbridge.msdk.videocommon.setting.a aVarC = com.mbridge.msdk.videocommon.setting.b.b().c();
            if (aVarC != null) {
                nVar.r(aVarC.f());
            }
        } catch (Exception e2) {
            q0.b("RewardCampaignsResourceManager", e2.getMessage());
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    private static final class k implements com.mbridge.msdk.videocommon.listener.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f7839a;
        private final String b;
        private final String c;
        private final String d;
        private final String e;

        public k(Handler handler, String str, String str2, String str3, String str4) {
            this.f7839a = handler;
            this.c = str;
            this.b = str2;
            this.d = str3;
            this.e = str4;
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str) {
            ResDownloadCheckManager.getInstance().setVideoDownloadDone(str, true);
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
            bundle.putString("request_id", this.d);
            bundle.putString("key", this.e);
            bundle.putString("url", str);
            messageObtain.setData(bundle);
            this.f7839a.sendMessage(messageObtain);
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str, String str2) {
            ResDownloadCheckManager.getInstance().setVideoDownloadDone(str2, false);
            Message messageObtain = Message.obtain();
            messageObtain.what = 200;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
            bundle.putString("request_id", this.d);
            bundle.putString("url", str2);
            bundle.putString("key", this.e);
            bundle.putString("message", str);
            messageObtain.setData(bundle);
            this.f7839a.sendMessage(messageObtain);
        }
    }

    public synchronized void a(Context context, boolean z, int i2, boolean z2, int i3, String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, h hVar, n nVar) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        String str4 = str2 + "_" + str3 + "_" + copyOnWriteArrayList2.get(0).getSecondRequestIndex();
        g.put(str4, new f(z, z2, i2, copyOnWriteArrayList2.size(), str2, str3, i3, copyOnWriteArrayList2));
        this.f7826a.a(str4, hVar);
        this.f7826a.a(context);
        this.f7826a.a(str4, copyOnWriteArrayList2);
        this.f7826a.post(new a(copyOnWriteArrayList2, context, str2, i3, str, str3, str4, nVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.mbridge.msdk.foundation.error.b b(int i2, MBridgeIds mBridgeIds, String str, Throwable th, CampaignEx campaignEx) {
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(i2);
        bVar.a(mBridgeIds);
        bVar.a(th);
        bVar.c(str);
        bVar.a(campaignEx);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, CampaignEx campaignEx, String str, String str2) {
        z.a(i2, str, str2, new C1438b(i2, campaignEx), campaignEx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, String str2, String str3, CampaignEx campaignEx, String str4, n nVar, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        if (TextUtils.isEmpty(str4) || campaignEx.isMraid()) {
            return;
        }
        com.mbridge.msdk.foundation.same.report.metrics.c cVarA = a(campaignEx, 3);
        if (str4.contains(".zip") && str4.contains(ResourceManager.KEY_MD5FILENAME)) {
            boolean zIsEmpty = TextUtils.isEmpty(H5DownLoadManager.getInstance().getH5ResAddress(str4));
            try {
                l lVar = new l(context, str, str2, str3, campaignEx, 497, this.f7826a, nVar, copyOnWriteArrayList);
                lVar.a(zIsEmpty);
                H5DownLoadManager.getInstance().downloadH5Res(cVarA, str4, lVar);
                return;
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                    return;
                }
                return;
            }
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(HTMLResourceManager.getInstance().getHtmlContentFromUrl(str4));
        try {
            i iVar = new i(497, str, str2, str3, campaignEx, nVar, this.f7826a, copyOnWriteArrayList);
            iVar.a(zIsEmpty2);
            H5DownLoadManager.getInstance().downloadH5Res(cVarA, str4, iVar);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
            }
        }
    }

    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    private static class g extends com.mbridge.msdk.mbsignalcommon.listener.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f7833a;
        private final Runnable b;
        private final boolean c;
        private final boolean d;
        private int e;
        private String f;
        private String g;
        private String h;
        private String i;
        private a.C1490a j;
        private CampaignEx k;
        private CopyOnWriteArrayList<CampaignEx> l;
        private com.mbridge.msdk.videocommon.setting.c m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final o f7834n;
        private boolean o;
        private boolean p;
        private boolean q;
        private int r = 0;
        private boolean s;
        private long t;

        public g(boolean z, Handler handler, Runnable runnable, boolean z2, boolean z3, int i, String str, String str2, String str3, String str4, a.C1490a c1490a, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.videocommon.setting.c cVar, o oVar, boolean z4, long j) {
            this.f7833a = handler;
            this.b = runnable;
            this.c = z2;
            this.d = z3;
            this.e = i;
            this.f = str;
            this.h = str2;
            this.g = str3;
            this.i = str4;
            this.j = c1490a;
            this.k = campaignEx;
            this.l = copyOnWriteArrayList;
            this.m = cVar;
            this.f7834n = oVar;
            this.o = z4;
            this.s = z;
            this.t = j;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i) {
            Runnable runnable;
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 1);
                eVar.a("result", Integer.valueOf(i));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.k, eVar);
            } catch (Throwable th) {
                q0.b("RVWindVaneWebView", th.getMessage());
            }
            if (this.q) {
                return;
            }
            String str = this.g + "_" + this.f;
            if (i == 1) {
                if (this.o) {
                    com.mbridge.msdk.videocommon.a.d(this.g + "_" + this.i);
                } else {
                    com.mbridge.msdk.videocommon.a.c(this.g + "_" + this.i);
                }
                com.mbridge.msdk.videocommon.a.a(this.g + "_" + this.i + "_" + this.f, this.j, true, this.o);
                Handler handler = this.f7833a;
                if (handler != null && (runnable = this.b) != null) {
                    handler.removeCallbacks(runnable);
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.g + "_" + this.i + "_" + this.f, true);
                a.C1490a c1490a = this.j;
                if (c1490a != null) {
                    c1490a.a(true);
                }
                o oVar = this.f7834n;
                if (oVar != null) {
                    oVar.a(str, this.h, this.g, this.i, this.f, this.j);
                }
            } else {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.g + "_" + this.i + "_" + this.f, false);
                a.C1490a c1490a2 = this.j;
                if (c1490a2 != null) {
                    c1490a2.a(false);
                }
                if (this.f7834n != null) {
                    this.f7834n.a(str, this.i, this.f, this.j, b.b(880008, new MBridgeIds(this.h, this.g, this.i), "readyState:" + i, null, this.k));
                }
            }
            this.q = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onPageFinished(WebView webView, String str) {
            Runnable runnable;
            super.onPageFinished(webView, str);
            if (this.p) {
                return;
            }
            String str2 = this.g + "_" + this.f;
            if (!str.contains("wfr=1")) {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.g + "_" + this.i + "_" + this.f, true);
                Handler handler = this.f7833a;
                if (handler != null && (runnable = this.b) != null) {
                    handler.removeCallbacks(runnable);
                }
                a.C1490a c1490a = this.j;
                if (c1490a != null) {
                    c1490a.a(true);
                }
                o oVar = this.f7834n;
                if (oVar != null) {
                    oVar.a(str2, this.h, this.g, this.i, this.f, this.j);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
            this.p = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.g + "_" + this.i + "_" + this.f, false);
            if (this.f7834n != null) {
                String str3 = this.g + "_" + this.f;
                a.C1490a c1490a = this.j;
                if (c1490a != null) {
                    c1490a.a(false);
                }
                this.f7834n.a(str3, this.i, this.f, this.j, b.b(880008, new MBridgeIds(this.h, this.g, this.i), "onReceivedError： " + i + "  " + str, null, this.k));
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onRenderProcessGone(WebView webView) {
            if (webView != null) {
                try {
                    com.mbridge.msdk.video.bt.component.d.c().c(this.g, this.i);
                } catch (Throwable th) {
                    q0.b("RVWindVaneWebView", th.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a
        public void a(WebView webView, String str, String str2, int i, int i2) {
            boolean z = true;
            if (i == 1) {
                try {
                    com.mbridge.msdk.reward.controller.a aVar = new com.mbridge.msdk.reward.controller.a();
                    aVar.e(false);
                    if (i2 != 2) {
                        z = false;
                    }
                    aVar.d(z);
                    aVar.c(str, str2);
                    aVar.a(new com.mbridge.msdk.video.bt.module.orglistener.a(null));
                    aVar.a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, i2, str2, true, 1));
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RVWindVaneWebView", e.getMessage());
                    }
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a
        public void a(Object obj, String str) {
            if (obj != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    String strOptString = new JSONObject(str).optString("id");
                    com.mbridge.msdk.video.bt.component.d.c().b(obj, strOptString);
                    String strF = com.mbridge.msdk.video.bt.component.d.c().f(strOptString);
                    CampaignEx campaignExC = com.mbridge.msdk.video.bt.component.d.c().c(strOptString);
                    com.mbridge.msdk.videocommon.setting.c cVarD = com.mbridge.msdk.video.bt.component.d.c().d(strOptString);
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(campaignExC);
                    WindVaneWebView windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).b;
                    if (windVaneWebView != null) {
                        b.b().a(this.s, windVaneWebView, campaignExC, (CopyOnWriteArrayList<CampaignEx>) copyOnWriteArrayList, cVarD, strF, strOptString, this.r == 0 ? 3 : 6);
                        this.r++;
                    }
                } catch (Throwable th) {
                    q0.b("RVWindVaneWebView", th.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RewardCampaignsResourceManager.java */
    class C1438b implements z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7828a;
        final /* synthetic */ CampaignEx b;

        C1438b(int i, CampaignEx campaignEx) {
            this.f7828a = i;
            this.b = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.tools.z.c
        public void a(String str, String str2, String str3, String str4, boolean z) {
            if (z) {
                return;
            }
            try {
                com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                int i = this.f7828a;
                if (i == 0) {
                    nVar.e(1);
                    nVar.d(1);
                    nVar.j("m_download_end");
                } else if (i == 1) {
                    nVar.e(2);
                    nVar.d(1);
                    nVar.j("m_download_end");
                } else if (i == 2) {
                    nVar.e(3);
                    nVar.d(1);
                    nVar.j("m_download_end");
                    nVar.b(this.b.isMraid() ? com.mbridge.msdk.foundation.entity.n.N : com.mbridge.msdk.foundation.entity.n.O);
                    nVar.f("1");
                }
                nVar.o(this.b.getRequestIdNotice());
                nVar.b("url", str);
                nVar.b("scenes", "1");
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a(nVar, this.b);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardCampaignsResourceManager", e.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.foundation.tools.z.c
        public void a(String str, DownloadError downloadError) {
            String message = "";
            if (downloadError != null) {
                try {
                    if (downloadError.getException() != null) {
                        message = downloadError.getException().getMessage();
                    }
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        e.printStackTrace();
                        return;
                    }
                    return;
                }
            }
            com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
            int i = this.f7828a;
            if (i == 0) {
                nVar.e(1);
                nVar.d(3);
                nVar.j("m_download_end");
            } else if (i == 1) {
                nVar.e(2);
                nVar.d(3);
                nVar.j("m_download_end");
            } else if (i == 2) {
                nVar.e(3);
                nVar.d(3);
                nVar.j("m_download_end");
                nVar.b(this.b.isMraid() ? com.mbridge.msdk.foundation.entity.n.N : com.mbridge.msdk.foundation.entity.n.O);
                nVar.f("1");
            }
            b.b(nVar, this.b);
            nVar.o(this.b.getRequestIdNotice());
            nVar.m(message);
            nVar.b("scenes", "1");
            nVar.b("url", str);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(nVar, this.b);
        }
    }

    public synchronized void a(Context context, CampaignEx campaignEx, String str, String str2, String str3, n nVar) {
        this.f7826a.a(context);
        if (campaignEx != null) {
            String cMPTEntryUrl = campaignEx.getCMPTEntryUrl();
            if (campaignEx.isDynamicView()) {
                if (v0.c(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW, cMPTEntryUrl)) {
                    a(0, campaignEx, campaignEx.getMof_tplid() + "", cMPTEntryUrl);
                }
                ResDownloadCheckManager.getInstance().setZipDownloadDone(cMPTEntryUrl, true);
                Message messageObtain = Message.obtain();
                messageObtain.what = 105;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString("request_id", str3);
                bundle.putString("key", str2 + "_" + str3 + "_" + campaignEx.getSecondRequestIndex());
                bundle.putString("url", cMPTEntryUrl);
                messageObtain.setData(bundle);
                this.f7826a.sendMessage(messageObtain);
                if (nVar != null) {
                    nVar.a(str, str2, str3, cMPTEntryUrl);
                }
                return;
            }
        }
        if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarB = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(campaignEx.getCurrentLocalRid());
                if (cVarB == null) {
                    cVarB = new com.mbridge.msdk.foundation.same.report.metrics.c();
                }
                com.mbridge.msdk.foundation.same.report.metrics.c cVar = cVarB;
                cVar.a(campaignEx);
                cVar.e(1);
                cVar.f(a(campaignEx));
                H5DownLoadManager.getInstance().downloadH5Res(cVar, campaignEx.getCMPTEntryUrl(), new c(str2, str, str3, campaignEx, nVar, context));
            } catch (Exception e2) {
                q0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, int i2, CampaignEx campaignEx, String str, String str2, String str3, String str4) {
        com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new d(campaignEx, context, i2, str, str2, str3, str4));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0191 A[Catch: all -> 0x01be, TryCatch #7 {, blocks: (B:4:0x0009, B:5:0x0024, B:9:0x0033, B:56:0x018d, B:58:0x0191, B:60:0x019c, B:16:0x0040, B:22:0x0077, B:25:0x007d, B:27:0x0083, B:30:0x008e, B:32:0x00bc, B:34:0x00c3, B:29:0x0089, B:41:0x00e5, B:46:0x0136), top: B:77:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019c A[Catch: all -> 0x01be, TRY_LEAVE, TryCatch #7 {, blocks: (B:4:0x0009, B:5:0x0024, B:9:0x0033, B:56:0x018d, B:58:0x0191, B:60:0x019c, B:16:0x0040, B:22:0x0077, B:25:0x007d, B:27:0x0083, B:30:0x008e, B:32:0x00bc, B:34:0x00c3, B:29:0x0089, B:41:0x00e5, B:46:0x0136), top: B:77:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void a(boolean z, Handler handler, boolean z2, boolean z3, WindVaneWebView windVaneWebView, String str, int i2, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str2, String str3, String str4, String str5, String str6, com.mbridge.msdk.videocommon.setting.c cVar, o oVar) {
        String str7;
        String str8;
        a.C1490a c1490a;
        WindVaneWebView windVaneWebView2;
        com.mbridge.msdk.video.signal.impl.k kVar;
        com.mbridge.msdk.video.signal.impl.k kVar2;
        String str9 = str4;
        synchronized (this) {
            String str10 = str9 + "_" + str;
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
            } catch (Exception e2) {
                e = e2;
                str7 = str5;
                str8 = str10;
            }
            if (v0.i(str)) {
                if (oVar != null) {
                    try {
                        oVar.a(str10, str3, str9, str5, str, null);
                    } catch (Exception e3) {
                        e = e3;
                        str8 = str10;
                    }
                }
                return;
            }
            str8 = str10;
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 2);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000154", campaignEx, eVar);
                c1490a = new a.C1490a();
            } catch (Exception e4) {
                e = e4;
            }
            try {
                try {
                    windVaneWebView2 = new WindVaneWebView(com.mbridge.msdk.foundation.controller.c.n().d());
                    if (campaignEx != null) {
                        windVaneWebView2.setLocalRequestId(campaignEx.getCurrentLocalRid());
                    }
                    windVaneWebView2.setTempTypeForMetrics(2);
                    try {
                        c1490a.a(windVaneWebView2);
                        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                            kVar = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx, copyOnWriteArrayList);
                        } else {
                            kVar = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx);
                        }
                        kVar2 = kVar;
                        kVar2.g(i2);
                        kVar2.setUnitId(str9);
                        kVar2.setRewardUnitSetting(cVar);
                        kVar2.d(z);
                        str7 = str5;
                    } catch (Exception e5) {
                        e = e5;
                        str7 = str5;
                    }
                } catch (Exception e6) {
                    e = e6;
                }
                try {
                    windVaneWebView2.setWebViewListener(new p(handler, null, z2, z3, str7, oVar, windVaneWebView, str, str3, str9, c1490a, campaignEx, copyOnWriteArrayList, jCurrentTimeMillis));
                    windVaneWebView2.setObject(kVar2);
                    windVaneWebView2.loadUrl(str2);
                    windVaneWebView2.setRid(str7);
                } catch (Exception e7) {
                    e = e7;
                    str9 = str9;
                    if (MBridgeConstans.DEBUG) {
                    }
                    if (oVar != null) {
                    }
                }
            } catch (Exception unused) {
                if (oVar != null) {
                    c1490a.a(true);
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(str9 + "_" + str5 + "_" + str, true);
                    oVar.a(str9 + "_" + str, str3, str9, str5, str, c1490a);
                    return;
                }
                return;
            } catch (Throwable unused2) {
                if (oVar != null) {
                    c1490a.a(true);
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(str9 + "_" + str5 + "_" + str, true);
                    oVar.a(str9 + "_" + str, str3, str9, str5, str, c1490a);
                    return;
                }
                return;
            }
            str7 = str5;
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
            }
            if (oVar != null) {
                oVar.a(str8, str7, str, null, b(880009, new MBridgeIds(str3, str9, str7), "", e, campaignEx));
            }
        }
    }

    public synchronized void a(boolean z, Handler handler, boolean z2, boolean z3, String str, String str2, String str3, String str4, String str5, int i2, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str6, String str7, com.mbridge.msdk.videocommon.setting.c cVar, o oVar, boolean z4) {
        String str8;
        a.C1490a c1490a;
        WindVaneWebView windVaneWebView;
        String strB;
        String strB2;
        com.mbridge.msdk.video.signal.impl.k kVar;
        com.mbridge.msdk.video.signal.impl.k kVar2;
        String str9 = str4;
        synchronized (this) {
            this.b = z4;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str10 = str9 + "_" + str5;
            this.b = z4;
            if (v0.i(str5)) {
                if (oVar != null) {
                    oVar.a(str10, str3, str9, str, str5, null);
                }
                return;
            }
            try {
                q0.a("RewardCampaignsResourceManager", "开始预加载大模板资源");
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 1);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000154", campaignEx, eVar);
                c1490a = new a.C1490a();
                windVaneWebView = new WindVaneWebView(com.mbridge.msdk.foundation.controller.c.n().d());
                if (campaignEx != null) {
                    windVaneWebView.setLocalRequestId(campaignEx.getCurrentLocalRid());
                }
                windVaneWebView.setTempTypeForMetrics(1);
                c1490a.a(windVaneWebView);
                strB = com.mbridge.msdk.video.bt.component.d.c().b();
                strB2 = com.mbridge.msdk.video.bt.component.d.c().b();
                c1490a.a(strB2);
                if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB = com.mbridge.msdk.videocommon.download.b.getInstance().b(str9);
                    if (copyOnWriteArrayListB != null && copyOnWriteArrayListB.size() > 0) {
                        for (int i3 = 0; i3 < copyOnWriteArrayList.size(); i3++) {
                            CampaignEx campaignEx2 = copyOnWriteArrayList.get(i3);
                            for (CampaignEx campaignEx3 : copyOnWriteArrayListB) {
                                if (campaignEx3.getId().equals(campaignEx2.getId()) && campaignEx3.getRequestId().equals(campaignEx2.getRequestId())) {
                                    campaignEx2.setReady(true);
                                    copyOnWriteArrayList.set(i3, campaignEx2);
                                }
                            }
                        }
                    }
                    kVar = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx, copyOnWriteArrayList);
                } else {
                    kVar = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx);
                }
                kVar.g(i2);
                kVar.setUnitId(str7);
                kVar.c(strB2);
                kVar.d(strB);
                kVar.c(true);
                kVar.setRewardUnitSetting(cVar);
                kVar.d(z);
                kVar2 = kVar;
                try {
                    str9 = str4;
                    str8 = str;
                } catch (Exception e2) {
                    e = e2;
                    str9 = str4;
                    str8 = str;
                }
            } catch (Exception e3) {
                e = e3;
                str8 = str;
            }
            try {
                windVaneWebView.setWebViewListener(new g(z, handler, null, z2, z3, i2, str5, str3, str4, str, c1490a, campaignEx, copyOnWriteArrayList, cVar, oVar, z4, jCurrentTimeMillis));
                windVaneWebView.setObject(kVar2);
                windVaneWebView.loadUrl(str6);
                windVaneWebView.setRid(str8);
                MBridgeBTRootLayout mBridgeBTRootLayout = new MBridgeBTRootLayout(com.mbridge.msdk.foundation.controller.c.n().d());
                mBridgeBTRootLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                mBridgeBTRootLayout.setInstanceId(strB);
                mBridgeBTRootLayout.setUnitId(str9);
                MBridgeBTLayout mBridgeBTLayout = new MBridgeBTLayout(com.mbridge.msdk.foundation.controller.c.n().d());
                mBridgeBTLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                mBridgeBTLayout.setInstanceId(strB2);
                mBridgeBTLayout.setUnitId(str9);
                mBridgeBTLayout.setWebView(windVaneWebView);
                AbstractMap abstractMapB = com.mbridge.msdk.video.bt.component.d.c().b(str9, str8);
                abstractMapB.put(strB2, mBridgeBTLayout);
                abstractMapB.put(strB, mBridgeBTRootLayout);
                mBridgeBTRootLayout.addView(mBridgeBTLayout, new FrameLayout.LayoutParams(-1, -1));
            } catch (Exception e4) {
                e = e4;
                if (oVar != null) {
                    oVar.a(str10, str8, str5, null, b(880008, new MBridgeIds(str3, str9, str8), "", e, campaignEx));
                }
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, WindVaneWebView windVaneWebView, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.videocommon.setting.c cVar, String str, String str2, int i2) {
        if (windVaneWebView != null) {
            if (campaignEx != null && cVar != null && campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(campaignEx.getRewardTemplateMode().j())) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", str2);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "data is null");
                        jSONObject.put("data", jSONObject2);
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        return;
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            q0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                            return;
                        }
                        return;
                    }
                }
                if (!TextUtils.isEmpty(campaignEx.getRewardTemplateMode().j()) && campaignEx.getRewardTemplateMode().j().contains(CampaignEx.KEY_IS_CMPT_ENTRY)) {
                    q0.a("RewardCampaignsResourceManager", "getTeamplateUrl contains cmpt=1");
                    return;
                } else {
                    new Handler(Looper.getMainLooper()).postDelayed(new e(z, windVaneWebView, campaignEx, copyOnWriteArrayList, str, cVar, str2), i2 * 1000);
                    return;
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("id", str2);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("result", 2);
                jSONObject4.put("error", "data is null");
                jSONObject3.put("data", jSONObject4);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, WindVaneWebView windVaneWebView, String str, int i2, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str2, String str3, com.mbridge.msdk.videocommon.setting.c cVar, String str4, boolean z2) {
        com.mbridge.msdk.video.signal.impl.k kVar;
        String requestId;
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("type", 2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000154", campaignEx, eVar);
            a.C1490a c1490a = new a.C1490a();
            WindVaneWebView windVaneWebView2 = new WindVaneWebView(com.mbridge.msdk.foundation.controller.c.n().d());
            if (campaignEx != null) {
                windVaneWebView2.setLocalRequestId(campaignEx.getCurrentLocalRid());
            }
            windVaneWebView2.setTempTypeForMetrics(2);
            c1490a.a(windVaneWebView2);
            String requestId2 = "";
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB = com.mbridge.msdk.videocommon.download.b.getInstance().b(str3);
                if (copyOnWriteArrayListB != null && copyOnWriteArrayListB.size() > 0) {
                    for (int i3 = 0; i3 < copyOnWriteArrayList.size(); i3++) {
                        CampaignEx campaignEx2 = copyOnWriteArrayList.get(i3);
                        for (CampaignEx campaignEx3 : copyOnWriteArrayListB) {
                            if (campaignEx3.getId().equals(campaignEx2.getId()) && campaignEx3.getRequestId().equals(campaignEx2.getRequestId())) {
                                campaignEx2.setReady(true);
                                copyOnWriteArrayList.set(i3, campaignEx2);
                            }
                        }
                    }
                }
                com.mbridge.msdk.video.signal.impl.k kVar2 = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx, copyOnWriteArrayList);
                requestId = copyOnWriteArrayList.get(0).getRequestId();
                kVar = kVar2;
            } else {
                com.mbridge.msdk.video.signal.impl.k kVar3 = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx);
                if (campaignEx != null) {
                    requestId2 = campaignEx.getRequestId();
                }
                kVar = kVar3;
                requestId = requestId2;
            }
            kVar.g(i2);
            kVar.setUnitId(str3);
            kVar.c(str4);
            kVar.setRewardUnitSetting(cVar);
            kVar.d(z);
            windVaneWebView2.setWebViewListener(new q(str4, false, windVaneWebView, str, str3, c1490a, campaignEx, z2, requestId));
            windVaneWebView2.setObject(kVar);
            windVaneWebView2.loadUrl(str2);
            windVaneWebView2.setRid(requestId);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
            }
        }
    }

    private int a(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 0;
        }
        try {
            if (campaignEx.getAabEntity() != null) {
                return campaignEx.getAabEntity().h3c;
            }
            return 0;
        } catch (Throwable th) {
            q0.b("RewardCampaignsResourceManager", th.getMessage());
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.report.metrics.c a(CampaignEx campaignEx, int i2) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVarB = campaignEx != null ? com.mbridge.msdk.foundation.same.report.metrics.d.b().b(campaignEx.getCurrentLocalRid()) : null;
        if (cVarB == null) {
            cVarB = new com.mbridge.msdk.foundation.same.report.metrics.c();
        }
        cVarB.a(campaignEx);
        cVarB.f(a(campaignEx));
        cVarB.e(i2);
        return cVarB;
    }
}

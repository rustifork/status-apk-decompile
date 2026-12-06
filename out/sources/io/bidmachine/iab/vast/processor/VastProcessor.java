package io.bidmachine.iab.vast.processor;

import android.text.TextUtils;
import android.util.Pair;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.iab.vast.VastLog;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.iab.vast.VastSpecError;
import io.bidmachine.iab.vast.tags.AdContentTag;
import io.bidmachine.iab.vast.tags.AdTag;
import io.bidmachine.iab.vast.tags.AdVerificationsExtensionTag;
import io.bidmachine.iab.vast.tags.AppodealExtensionTag;
import io.bidmachine.iab.vast.tags.CompanionAdsCreativeTag;
import io.bidmachine.iab.vast.tags.CompanionTag;
import io.bidmachine.iab.vast.tags.CreativeContentTag;
import io.bidmachine.iab.vast.tags.CreativeTag;
import io.bidmachine.iab.vast.tags.ExtensionTag;
import io.bidmachine.iab.vast.tags.InLineAdTag;
import io.bidmachine.iab.vast.tags.LinearCreativeTag;
import io.bidmachine.iab.vast.tags.MediaFileTag;
import io.bidmachine.iab.vast.tags.VastParser;
import io.bidmachine.iab.vast.tags.VastTag;
import io.bidmachine.iab.vast.tags.VideoClicksTag;
import io.bidmachine.iab.vast.tags.WrapperAdTag;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import javax.net.ssl.SSLException;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public class VastProcessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final VastRequest f10748a;
    private final VastMediaPicker b;
    final int c;
    final Stack d;
    private int e;

    public VastProcessor(VastRequest vastRequest, VastMediaPicker<MediaFileTag> mediaPicker) {
        this(vastRequest, mediaPicker, 5);
    }

    private VastProcessorResult a(AdContentTag adContentTag, VastTag vastTag, a aVar) {
        VastProcessorResult vastProcessorResult = new VastProcessorResult();
        int i = 0;
        while (true) {
            if (i < vastTag.getAdTagList().size()) {
                AdTag adTag = vastTag.getAdTagList().get(i);
                if (adTag != null && adTag.getAdContentTag() != null) {
                    AdContentTag adContentTag2 = adTag.getAdContentTag();
                    if (!(adContentTag2 instanceof InLineAdTag)) {
                        if ((adContentTag2 instanceof WrapperAdTag) && aVar.c()) {
                            VastProcessorResult vastProcessorResultA = a((WrapperAdTag) adContentTag2);
                            if (!vastProcessorResultA.hasVastAd()) {
                                a(vastProcessorResultA.a());
                                if (adContentTag == null) {
                                    vastProcessorResult.a(VastSpecError.WRAPPER_RESPONSE_NO_AD);
                                } else if (vastProcessorResultA.b()) {
                                    VastSpecError vastSpecError = vastProcessorResultA.getVastSpecError();
                                    if (vastSpecError == null) {
                                        vastSpecError = VastSpecError.UNKNOWN;
                                    }
                                    vastProcessorResult.a(adContentTag, vastSpecError);
                                } else {
                                    vastProcessorResult.a(adContentTag, VastSpecError.WRAPPER_RESPONSE_NO_AD);
                                }
                                if (i == 0 && !aVar.b()) {
                                    break;
                                }
                            } else {
                                return vastProcessorResultA;
                            }
                        }
                    } else {
                        VastProcessorResult vastProcessorResultB = b((InLineAdTag) adContentTag2);
                        if (vastProcessorResultB.hasVastAd()) {
                            return vastProcessorResultB;
                        }
                        a(vastProcessorResultB.a());
                        if (adContentTag == null) {
                            vastProcessorResult.a(vastProcessorResultB.getVastSpecError());
                        } else if (vastProcessorResultB.b()) {
                            VastSpecError vastSpecError2 = vastProcessorResultB.getVastSpecError();
                            if (vastSpecError2 == null) {
                                vastSpecError2 = VastSpecError.UNKNOWN;
                            }
                            vastProcessorResult.a(adContentTag, vastSpecError2);
                        }
                    }
                    b(adContentTag2);
                }
                i++;
            } else if (vastProcessorResult.getVastSpecError() == null && adContentTag != null) {
                vastProcessorResult.a(adContentTag, VastSpecError.WRAPPER_RESPONSE_NO_AD);
            }
        }
        return vastProcessorResult;
    }

    private VastProcessorResult b(InLineAdTag inLineAdTag) {
        this.d.push(inLineAdTag);
        VastProcessorResult vastProcessorResult = new VastProcessorResult();
        Pair pairA = a(inLineAdTag);
        if (pairA == null) {
            vastProcessorResult.a(inLineAdTag, VastSpecError.XML_VALIDATE);
            return vastProcessorResult;
        }
        if (pairA.first == null && pairA.second == null) {
            vastProcessorResult.a(inLineAdTag, VastSpecError.BAD_FILE);
            return vastProcessorResult;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<String> arrayList3 = new ArrayList<>();
        EnumMap enumMap = new EnumMap(TrackingEvent.class);
        ArrayList arrayList4 = new ArrayList();
        AppodealExtensionTag appodealExtensionTag = null;
        if (!this.d.empty()) {
            for (AdContentTag adContentTag : this.d) {
                if (adContentTag != null) {
                    if (adContentTag.getImpressionUrlList() != null) {
                        arrayList.addAll(adContentTag.getImpressionUrlList());
                    }
                    List<CreativeTag> creativeTagList = adContentTag.getCreativeTagList();
                    if (creativeTagList != null) {
                        for (CreativeTag creativeTag : creativeTagList) {
                            if (creativeTag != null) {
                                CreativeContentTag creativeContentTag = creativeTag.getCreativeContentTag();
                                if (creativeContentTag instanceof LinearCreativeTag) {
                                    LinearCreativeTag linearCreativeTag = (LinearCreativeTag) creativeContentTag;
                                    VideoClicksTag videoClicksTag = linearCreativeTag.getVideoClicksTag();
                                    if (videoClicksTag != null && videoClicksTag.getClickTrackingUrlList() != null) {
                                        arrayList2.addAll(videoClicksTag.getClickTrackingUrlList());
                                    }
                                    a(enumMap, linearCreativeTag.getTrackingEventListMap());
                                } else if (creativeContentTag instanceof CompanionAdsCreativeTag) {
                                    a(arrayList3, (CompanionAdsCreativeTag) creativeContentTag);
                                }
                            }
                        }
                    }
                    List<ExtensionTag> extensionTagList = adContentTag.getExtensionTagList();
                    if (extensionTagList != null) {
                        for (ExtensionTag extensionTag : extensionTagList) {
                            if (extensionTag instanceof AppodealExtensionTag) {
                                if (appodealExtensionTag == null) {
                                    appodealExtensionTag = (AppodealExtensionTag) extensionTag;
                                }
                            } else if (extensionTag instanceof AdVerificationsExtensionTag) {
                                arrayList4.add((AdVerificationsExtensionTag) extensionTag);
                            }
                        }
                    }
                }
            }
        }
        VastAd vastAd = new VastAd((LinearCreativeTag) pairA.first, (MediaFileTag) pairA.second);
        vastAd.d(arrayList);
        vastAd.c(a());
        vastAd.a(arrayList2);
        vastAd.setWrapperCompanionClickTrackingUrlList(arrayList3);
        vastAd.a(enumMap);
        vastAd.b(a((AdContentTag) inLineAdTag));
        vastAd.a(appodealExtensionTag);
        vastAd.setAdVerificationsExtensionList(arrayList4);
        vastProcessorResult.a(vastAd);
        return vastProcessorResult;
    }

    public VastProcessorResult process(String xmlData) {
        VastLog.d("VastProcessor", "process", new Object[0]);
        VastProcessorResult vastProcessorResult = new VastProcessorResult();
        try {
            VastTag vast = VastParser.parseVast(xmlData);
            if (vast != null && vast.hasAd()) {
                return a(null, vast, new a());
            }
            vastProcessorResult.a(VastSpecError.XML_VALIDATE);
            return vastProcessorResult;
        } catch (Exception unused) {
            vastProcessorResult.a(VastSpecError.XML_PARSING);
            return vastProcessorResult;
        }
    }

    VastProcessor(VastRequest vastRequest, VastMediaPicker vastMediaPicker, int i) {
        this.e = 0;
        this.f10748a = vastRequest;
        this.b = vastMediaPicker;
        this.c = i;
        this.d = new Stack();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    VastProcessorResult a(WrapperAdTag wrapperAdTag) {
        URLConnection uRLConnectionOpenConnection;
        int responseCode;
        VastProcessorResult vastProcessorResult = new VastProcessorResult();
        if (b()) {
            VastLog.e("VastProcessor", "VAST wrapping exceeded max limit of %d", Integer.valueOf(this.c));
            vastProcessorResult.a(wrapperAdTag, VastSpecError.EXCEEDED_WRAPPER_LIMIT);
            return vastProcessorResult;
        }
        this.e++;
        this.d.push(wrapperAdTag);
        if (TextUtils.isEmpty(wrapperAdTag.getVastAdTagUri())) {
            VastLog.e("VastProcessor", "VASTAdTagURI is null or empty", new Object[0]);
            vastProcessorResult.a(wrapperAdTag, VastSpecError.BAD_URI);
            return vastProcessorResult;
        }
        a aVar = new a(wrapperAdTag);
        InputStream inputStream = null;
        try {
            try {
                try {
                    try {
                        uRLConnectionOpenConnection = new URL(wrapperAdTag.getVastAdTagUri()).openConnection();
                        responseCode = ((HttpURLConnection) uRLConnectionOpenConnection).getResponseCode();
                    } catch (Throwable th) {
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (Exception e) {
                                VastLog.e("VastProcessor", e);
                            }
                        }
                        throw th;
                    }
                } catch (UnknownHostException e2) {
                    e = e2;
                    VastLog.e("VastProcessor", e);
                    vastProcessorResult.a(wrapperAdTag, VastSpecError.BAD_URI);
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (Exception e3) {
                            VastLog.e("VastProcessor", e3);
                        }
                    }
                } catch (Exception e4) {
                    VastLog.e("VastProcessor", e4);
                    vastProcessorResult.a(wrapperAdTag, VastSpecError.XML_PARSING);
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (Exception e5) {
                            VastLog.e("VastProcessor", e5);
                        }
                    }
                }
            } catch (SocketTimeoutException e6) {
                e = e6;
                VastLog.e("VastProcessor", e);
                vastProcessorResult.a(wrapperAdTag, VastSpecError.BAD_URI);
                if (0 != 0) {
                }
            } catch (IOException e7) {
                VastLog.e("VastProcessor", e7);
                vastProcessorResult.a(wrapperAdTag, VastSpecError.BAD_URI);
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (Exception e8) {
                        VastLog.e("VastProcessor", e8);
                    }
                }
            }
        } catch (MalformedURLException e9) {
            VastLog.e("VastProcessor", e9);
            vastProcessorResult.a(wrapperAdTag, VastSpecError.BAD_URI);
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (Exception e10) {
                    VastLog.e("VastProcessor", e10);
                }
            }
        } catch (SSLException e11) {
            e = e11;
            VastLog.e("VastProcessor", e);
            vastProcessorResult.a(wrapperAdTag, VastSpecError.BAD_URI);
            if (0 != 0) {
            }
        } catch (ConnectTimeoutException e12) {
            e = e12;
            VastLog.e("VastProcessor", e);
            vastProcessorResult.a(wrapperAdTag, VastSpecError.BAD_URI);
            if (0 != 0) {
            }
        }
        if (responseCode != 200) {
            if (responseCode != 204) {
                vastProcessorResult.a(wrapperAdTag, VastSpecError.BAD_URI);
                return vastProcessorResult;
            }
            VastLog.e("VastProcessor", "Wrapper response code: 204", new Object[0]);
            vastProcessorResult.a(wrapperAdTag, VastSpecError.WRAPPER_RESPONSE_NO_AD);
            return vastProcessorResult;
        }
        InputStream inputStream2 = uRLConnectionOpenConnection.getInputStream();
        VastTag vast = VastParser.parseVast(inputStream2);
        if (vast == null) {
            VastLog.e("VastProcessor", "Invalid Vast", new Object[0]);
            vastProcessorResult.a(wrapperAdTag, VastSpecError.XML_VALIDATE);
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                    return vastProcessorResult;
                } catch (Exception e13) {
                    VastLog.e("VastProcessor", e13);
                    return vastProcessorResult;
                }
            }
        } else if (!vast.hasAd()) {
            VastLog.e("VastProcessor", "Vast has no ad", new Object[0]);
            vastProcessorResult.a(wrapperAdTag, VastSpecError.WRAPPER_RESPONSE_NO_AD);
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                    return vastProcessorResult;
                } catch (Exception e14) {
                    VastLog.e("VastProcessor", e14);
                    return vastProcessorResult;
                }
            }
        } else if (vast.getAdTagList().size() > 1 && !aVar.a()) {
            vastProcessorResult.a(wrapperAdTag, VastSpecError.GENERAL_WRAPPER);
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                    return vastProcessorResult;
                } catch (Exception e15) {
                    VastLog.e("VastProcessor", e15);
                    return vastProcessorResult;
                }
            }
        } else {
            VastProcessorResult vastProcessorResultA = a(wrapperAdTag, vast, aVar);
            vastProcessorResultA.a(false);
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                    return vastProcessorResultA;
                } catch (Exception e16) {
                    VastLog.e("VastProcessor", e16);
                }
            }
            return vastProcessorResultA;
        }
        return vastProcessorResult;
    }

    private boolean b() {
        return this.e >= this.c;
    }

    void b(AdContentTag adContentTag) {
        if (this.d.empty()) {
            return;
        }
        int iSearch = this.d.search(adContentTag);
        for (int i = 0; i < iSearch; i++) {
            this.d.pop();
        }
    }

    private ArrayList a(AdContentTag adContentTag) {
        ArrayList arrayList = new ArrayList();
        List<CreativeTag> creativeTagList = adContentTag.getCreativeTagList();
        if (creativeTagList != null) {
            for (CreativeTag creativeTag : creativeTagList) {
                if (creativeTag != null) {
                    CreativeContentTag creativeContentTag = creativeTag.getCreativeContentTag();
                    if (creativeContentTag instanceof CompanionAdsCreativeTag) {
                        arrayList.addAll(((CompanionAdsCreativeTag) creativeContentTag).getCompanionTagList());
                    }
                }
            }
        }
        return arrayList;
    }

    private ArrayList a() {
        ArrayList arrayList = new ArrayList();
        if (!this.d.empty()) {
            for (AdContentTag adContentTag : this.d) {
                if (adContentTag != null && adContentTag.getErrorUrlList() != null) {
                    arrayList.addAll(adContentTag.getErrorUrlList());
                }
            }
        }
        return arrayList;
    }

    private Pair a(InLineAdTag inLineAdTag) {
        LinearCreativeTag linearCreativeTag;
        List<MediaFileTag> mediaFileTagList;
        List<CreativeTag> creativeTagList = inLineAdTag.getCreativeTagList();
        if (creativeTagList == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (CreativeTag creativeTag : creativeTagList) {
            if (creativeTag != null) {
                CreativeContentTag creativeContentTag = creativeTag.getCreativeContentTag();
                if ((creativeContentTag instanceof LinearCreativeTag) && (mediaFileTagList = (linearCreativeTag = (LinearCreativeTag) creativeContentTag).getMediaFileTagList()) != null && !mediaFileTagList.isEmpty()) {
                    Iterator<MediaFileTag> it = mediaFileTagList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Pair(linearCreativeTag, it.next()));
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Pair pairPickVideo = this.b.pickVideo(arrayList);
        return pairPickVideo != null ? pairPickVideo : new Pair(null, null);
    }

    private void a(Map map, Map map2) {
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            TrackingEvent trackingEvent = (TrackingEvent) entry.getKey();
            List arrayList = (List) map.get(trackingEvent);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(trackingEvent, arrayList);
            }
            arrayList.addAll((Collection) entry.getValue());
        }
    }

    private void a(List list, CompanionAdsCreativeTag companionAdsCreativeTag) {
        List<String> companionClickTrackingList;
        for (CompanionTag companionTag : companionAdsCreativeTag.getCompanionTagList()) {
            if (!companionTag.hasCreative() && (companionClickTrackingList = companionTag.getCompanionClickTrackingList()) != null) {
                list.addAll(companionClickTrackingList);
            }
        }
    }

    void a(List list) {
        this.f10748a.fireErrorUrls(list, null);
    }
}

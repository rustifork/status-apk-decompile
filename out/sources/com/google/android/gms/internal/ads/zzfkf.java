package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.JsonReader;
import com.facebook.imagepipeline.transcoder.JpegTranscoderUtils;
import com.facebook.share.internal.ShareConstants;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import expo.modules.devlauncher.launcher.manifest.DevLauncherOrientation;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.io.encoding.Base64;
import org.bouncycastle.asn1.eac.EACTags;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzfkf {
    public final zzcdk zzA;
    public final String zzB;
    public final JSONObject zzC;
    public final JSONObject zzD;
    public final String zzE;
    public final String zzF;
    public final String zzG;
    public final String zzH;
    public final String zzI;
    public final boolean zzJ;
    public final boolean zzK;
    public final boolean zzL;
    public final boolean zzM;
    public final boolean zzN;
    public final boolean zzO;
    public final boolean zzP;
    public final int zzQ;
    public final int zzR;
    public final boolean zzS;
    public final boolean zzT;
    public final String zzU;
    public final zzflb zzV;
    public final boolean zzW;
    public final boolean zzX;
    public final int zzY;
    public final String zzZ;
    public final List zza;
    public final List zzaA;
    public final boolean zzaB;
    public final List zzaC;
    public final boolean zzaD;
    public final int zzaE;
    public final Bundle zzaF;
    public final boolean zzaG;
    public final JSONArray zzaH;
    public final int zzaI;
    public final int zzaa;
    public final String zzab;
    public final boolean zzac;
    public final zzbzh zzad;
    public final com.google.android.gms.ads.internal.client.zzt zzae;
    public final String zzaf;
    public final boolean zzag;
    public final JSONObject zzah;
    public final boolean zzai;
    public final JSONObject zzaj;
    public final boolean zzak;
    public final String zzal;
    public final boolean zzam;
    public final String zzan;
    public final String zzao;
    public final String zzap;
    public final boolean zzaq;
    public final boolean zzar;
    public final int zzas;
    public final String zzat;
    public final List zzau;
    public final boolean zzav;
    public final Map zzaw;
    public final com.google.android.gms.ads.internal.util.client.zzv zzax;
    public final com.google.android.gms.ads.internal.util.client.zzw zzay;
    public final double zzaz;
    public final int zzb;
    public final List zzc;
    public final List zzd;
    public final int zze;
    public final List zzf;
    public final List zzg;
    public final List zzh;
    public final List zzi;
    public final String zzj;
    public final String zzk;
    public final zzccb zzl;
    public final List zzm;
    public final List zzn;
    public final List zzo;
    public final List zzp;
    public final int zzq;
    public final List zzr;
    public final zzfkk zzs;
    public final List zzt;
    public final List zzu;
    public final JSONObject zzv;
    public final String zzw;
    public final String zzx;
    public final String zzy;
    public final String zzz;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0772 A[PHI: r22 r24
      0x0772: PHI (r22v98 java.util.List) = 
      (r22v5 java.util.List)
      (r22v6 java.util.List)
      (r22v7 java.util.List)
      (r22v8 java.util.List)
      (r22v9 java.util.List)
      (r22v10 java.util.List)
      (r22v11 java.util.List)
      (r22v12 java.util.List)
      (r22v13 java.util.List)
      (r22v14 java.util.List)
      (r22v15 java.util.List)
      (r22v16 java.util.List)
      (r22v17 java.util.List)
      (r22v18 java.util.List)
      (r22v19 java.util.List)
      (r22v20 java.util.List)
      (r22v21 java.util.List)
      (r22v22 java.util.List)
      (r22v23 java.util.List)
      (r22v24 java.util.List)
      (r22v25 java.util.List)
      (r22v26 java.util.List)
      (r22v27 java.util.List)
      (r22v28 java.util.List)
      (r22v29 java.util.List)
      (r22v30 java.util.List)
      (r22v31 java.util.List)
      (r22v32 java.util.List)
      (r22v33 java.util.List)
      (r22v34 java.util.List)
      (r22v35 java.util.List)
      (r22v36 java.util.List)
      (r22v37 java.util.List)
      (r22v38 java.util.List)
      (r22v39 java.util.List)
      (r22v40 java.util.List)
      (r22v41 java.util.List)
      (r22v42 java.util.List)
      (r22v43 java.util.List)
      (r22v44 java.util.List)
      (r22v45 java.util.List)
      (r22v46 java.util.List)
      (r22v47 java.util.List)
      (r22v48 java.util.List)
      (r22v49 java.util.List)
      (r22v50 java.util.List)
      (r22v51 java.util.List)
      (r22v52 java.util.List)
      (r22v53 java.util.List)
      (r22v54 java.util.List)
      (r22v55 java.util.List)
      (r22v56 java.util.List)
      (r22v57 java.util.List)
      (r22v58 java.util.List)
      (r22v59 java.util.List)
      (r22v60 java.util.List)
      (r22v61 java.util.List)
      (r22v62 java.util.List)
      (r22v63 java.util.List)
      (r22v64 java.util.List)
      (r22v65 java.util.List)
      (r22v66 java.util.List)
      (r22v67 java.util.List)
      (r22v68 java.util.List)
      (r22v69 java.util.List)
      (r22v70 java.util.List)
      (r22v71 java.util.List)
      (r22v72 java.util.List)
      (r22v73 java.util.List)
      (r22v74 java.util.List)
      (r22v75 java.util.List)
      (r22v76 java.util.List)
      (r22v77 java.util.List)
      (r22v78 java.util.List)
      (r22v79 java.util.List)
      (r22v80 java.util.List)
      (r22v81 java.util.List)
      (r22v82 java.util.List)
      (r22v83 java.util.List)
      (r22v84 java.util.List)
      (r22v85 java.util.List)
      (r22v86 java.util.List)
      (r22v87 java.util.List)
      (r22v88 java.util.List)
      (r22v89 java.util.List)
      (r22v90 java.util.List)
      (r22v91 java.util.List)
      (r22v92 java.util.List)
      (r22v93 java.util.List)
      (r22v99 java.util.List)
     binds: [B:277:0x076d, B:274:0x075c, B:271:0x074b, B:268:0x073a, B:265:0x0729, B:262:0x0718, B:259:0x0706, B:256:0x06f4, B:253:0x06e2, B:250:0x06d0, B:247:0x06be, B:244:0x06ac, B:241:0x069a, B:238:0x0688, B:235:0x0676, B:232:0x0664, B:229:0x0652, B:226:0x0640, B:223:0x062e, B:220:0x061c, B:217:0x060a, B:214:0x05f8, B:211:0x05e6, B:208:0x05d4, B:205:0x05c2, B:202:0x05b0, B:199:0x059e, B:196:0x058c, B:193:0x057a, B:190:0x0568, B:187:0x0556, B:184:0x0544, B:181:0x0532, B:178:0x0520, B:175:0x050e, B:172:0x04fc, B:169:0x04ea, B:166:0x04d8, B:163:0x04c6, B:160:0x04b4, B:157:0x04a3, B:154:0x0491, B:151:0x047f, B:148:0x046d, B:145:0x045b, B:142:0x0449, B:139:0x0437, B:136:0x0425, B:133:0x0413, B:130:0x0401, B:127:0x03ef, B:124:0x03dd, B:121:0x03cb, B:118:0x03b9, B:115:0x03a7, B:112:0x0395, B:109:0x0383, B:106:0x0372, B:103:0x0360, B:100:0x034e, B:97:0x033c, B:94:0x032a, B:91:0x0318, B:88:0x0306, B:85:0x02f4, B:82:0x02e3, B:79:0x02d1, B:76:0x02bf, B:73:0x02ad, B:70:0x029b, B:67:0x0289, B:64:0x0277, B:61:0x0265, B:58:0x0253, B:55:0x0241, B:52:0x022f, B:49:0x021d, B:46:0x020b, B:43:0x01fa, B:40:0x01e8, B:37:0x01d7, B:34:0x01c5, B:31:0x01b3, B:28:0x01a1, B:25:0x018f, B:22:0x017d, B:19:0x016b, B:16:0x0159, B:13:0x0147, B:11:0x0135] A[DONT_GENERATE, DONT_INLINE]
      0x0772: PHI (r24v92 java.util.List) = 
      (r24v2 java.util.List)
      (r24v3 java.util.List)
      (r24v4 java.util.List)
      (r24v5 java.util.List)
      (r24v6 java.util.List)
      (r24v7 java.util.List)
      (r24v8 java.util.List)
      (r24v9 java.util.List)
      (r24v10 java.util.List)
      (r24v11 java.util.List)
      (r24v12 java.util.List)
      (r24v13 java.util.List)
      (r24v14 java.util.List)
      (r24v15 java.util.List)
      (r24v16 java.util.List)
      (r24v17 java.util.List)
      (r24v18 java.util.List)
      (r24v19 java.util.List)
      (r24v20 java.util.List)
      (r24v21 java.util.List)
      (r24v22 java.util.List)
      (r24v23 java.util.List)
      (r24v24 java.util.List)
      (r24v25 java.util.List)
      (r24v26 java.util.List)
      (r24v27 java.util.List)
      (r24v28 java.util.List)
      (r24v29 java.util.List)
      (r24v30 java.util.List)
      (r24v31 java.util.List)
      (r24v32 java.util.List)
      (r24v33 java.util.List)
      (r24v34 java.util.List)
      (r24v35 java.util.List)
      (r24v36 java.util.List)
      (r24v37 java.util.List)
      (r24v38 java.util.List)
      (r24v39 java.util.List)
      (r24v40 java.util.List)
      (r24v41 java.util.List)
      (r24v42 java.util.List)
      (r24v43 java.util.List)
      (r24v44 java.util.List)
      (r24v45 java.util.List)
      (r24v46 java.util.List)
      (r24v47 java.util.List)
      (r24v48 java.util.List)
      (r24v49 java.util.List)
      (r24v50 java.util.List)
      (r24v51 java.util.List)
      (r24v52 java.util.List)
      (r24v53 java.util.List)
      (r24v54 java.util.List)
      (r24v55 java.util.List)
      (r24v56 java.util.List)
      (r24v57 java.util.List)
      (r24v58 java.util.List)
      (r24v59 java.util.List)
      (r24v60 java.util.List)
      (r24v61 java.util.List)
      (r24v62 java.util.List)
      (r24v63 java.util.List)
      (r24v64 java.util.List)
      (r24v65 java.util.List)
      (r24v66 java.util.List)
      (r24v67 java.util.List)
      (r24v68 java.util.List)
      (r24v69 java.util.List)
      (r24v70 java.util.List)
      (r24v71 java.util.List)
      (r24v72 java.util.List)
      (r24v73 java.util.List)
      (r24v74 java.util.List)
      (r24v75 java.util.List)
      (r24v76 java.util.List)
      (r24v77 java.util.List)
      (r24v78 java.util.List)
      (r24v79 java.util.List)
      (r24v80 java.util.List)
      (r24v81 java.util.List)
      (r24v82 java.util.List)
      (r24v83 java.util.List)
      (r24v84 java.util.List)
      (r24v85 java.util.List)
      (r24v86 java.util.List)
      (r24v87 java.util.List)
      (r24v88 java.util.List)
      (r24v89 java.util.List)
      (r24v90 java.util.List)
      (r24v93 java.util.List)
     binds: [B:277:0x076d, B:274:0x075c, B:271:0x074b, B:268:0x073a, B:265:0x0729, B:262:0x0718, B:259:0x0706, B:256:0x06f4, B:253:0x06e2, B:250:0x06d0, B:247:0x06be, B:244:0x06ac, B:241:0x069a, B:238:0x0688, B:235:0x0676, B:232:0x0664, B:229:0x0652, B:226:0x0640, B:223:0x062e, B:220:0x061c, B:217:0x060a, B:214:0x05f8, B:211:0x05e6, B:208:0x05d4, B:205:0x05c2, B:202:0x05b0, B:199:0x059e, B:196:0x058c, B:193:0x057a, B:190:0x0568, B:187:0x0556, B:184:0x0544, B:181:0x0532, B:178:0x0520, B:175:0x050e, B:172:0x04fc, B:169:0x04ea, B:166:0x04d8, B:163:0x04c6, B:160:0x04b4, B:157:0x04a3, B:154:0x0491, B:151:0x047f, B:148:0x046d, B:145:0x045b, B:142:0x0449, B:139:0x0437, B:136:0x0425, B:133:0x0413, B:130:0x0401, B:127:0x03ef, B:124:0x03dd, B:121:0x03cb, B:118:0x03b9, B:115:0x03a7, B:112:0x0395, B:109:0x0383, B:106:0x0372, B:103:0x0360, B:100:0x034e, B:97:0x033c, B:94:0x032a, B:91:0x0318, B:88:0x0306, B:85:0x02f4, B:82:0x02e3, B:79:0x02d1, B:76:0x02bf, B:73:0x02ad, B:70:0x029b, B:67:0x0289, B:64:0x0277, B:61:0x0265, B:58:0x0253, B:55:0x0241, B:52:0x022f, B:49:0x021d, B:46:0x020b, B:43:0x01fa, B:40:0x01e8, B:37:0x01d7, B:34:0x01c5, B:31:0x01b3, B:28:0x01a1, B:25:0x018f, B:22:0x017d, B:19:0x016b, B:16:0x0159, B:13:0x0147, B:11:0x0135] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    zzfkf(JsonReader jsonReader) throws IllegalStateException, JSONException, IOException, NumberFormatException {
        List list;
        List listZzb;
        byte b;
        List listEmptyList = Collections.emptyList();
        List listEmptyList2 = Collections.emptyList();
        List listEmptyList3 = Collections.emptyList();
        List listEmptyList4 = Collections.emptyList();
        List listEmptyList5 = Collections.emptyList();
        List listEmptyList6 = Collections.emptyList();
        List listEmptyList7 = Collections.emptyList();
        List listEmptyList8 = Collections.emptyList();
        List listEmptyList9 = Collections.emptyList();
        List listEmptyList10 = Collections.emptyList();
        List listEmptyList11 = Collections.emptyList();
        List listEmptyList12 = Collections.emptyList();
        List listEmptyList13 = Collections.emptyList();
        List listEmptyList14 = Collections.emptyList();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        zzgwm.zzi();
        zzgwm zzgwmVarZzi = zzgwm.zzi();
        HashMap map = new HashMap();
        zzgwm zzgwmVarZzi2 = zzgwm.zzi();
        zzgwm zzgwmVarZzi3 = zzgwm.zzi();
        Bundle bundle = new Bundle();
        jsonReader.beginObject();
        JSONObject jSONObjectZzd = jSONObject2;
        JSONObject jSONObjectZzd2 = jSONObject3;
        JSONObject jSONObjectZzd3 = jSONObject4;
        JSONObject jSONObjectZzd4 = jSONObject5;
        JSONObject jSONObjectZzd5 = jSONObject6;
        List listZzb2 = zzgwmVarZzi;
        Map mapZzc = map;
        List listZzb3 = zzgwmVarZzi2;
        zzgwm zzgwmVarZza = zzgwmVarZzi3;
        Bundle bundle2 = bundle;
        zzfkk zzfkkVar = null;
        zzcdk zzcdkVarZza = null;
        zzbzh zzbzhVarZza = null;
        com.google.android.gms.ads.internal.client.zzt zztVarZza = null;
        String strNextString = null;
        com.google.android.gms.ads.internal.util.client.zzv zzvVarZzb = null;
        com.google.android.gms.ads.internal.util.client.zzw zzwVarZzd = null;
        JSONArray jSONArrayZze = null;
        boolean zNextBoolean = true;
        int iZze = -1;
        int iNextInt = -1;
        int iNextInt2 = -1;
        int iNextInt3 = 0;
        boolean zNextBoolean2 = false;
        boolean zNextBoolean3 = false;
        boolean zNextBoolean4 = false;
        boolean zNextBoolean5 = false;
        boolean zNextBoolean6 = false;
        boolean zNextBoolean7 = false;
        boolean zNextBoolean8 = false;
        int iNextInt4 = 0;
        boolean zNextBoolean9 = false;
        boolean zNextBoolean10 = false;
        boolean zNextBoolean11 = false;
        int iNextInt5 = 0;
        boolean zNextBoolean12 = false;
        boolean zNextBoolean13 = false;
        boolean zNextBoolean14 = false;
        boolean zNextBoolean15 = false;
        boolean zNextBoolean16 = false;
        boolean zNextBoolean17 = false;
        boolean zNextBoolean18 = false;
        boolean zNextBoolean19 = false;
        int iNextInt6 = 0;
        boolean zNextBoolean20 = false;
        boolean zNextBoolean21 = false;
        boolean zNextBoolean22 = false;
        int iZza = 2;
        double dNextDouble = 0.0d;
        String strNextString2 = "";
        String strNextString3 = strNextString2;
        String strNextString4 = strNextString3;
        String string = strNextString4;
        String strNextString5 = string;
        String strNextString6 = strNextString5;
        String strNextString7 = strNextString6;
        String strNextString8 = strNextString7;
        String strNextString9 = strNextString8;
        String strNextString10 = strNextString9;
        String strNextString11 = strNextString10;
        String strNextString12 = strNextString11;
        String strNextString13 = strNextString12;
        String strNextString14 = strNextString13;
        String strNextString15 = strNextString14;
        String strNextString16 = strNextString15;
        String strNextString17 = strNextString16;
        String strNextString18 = strNextString17;
        List listZzb4 = listEmptyList11;
        List listZza = listEmptyList12;
        List listZzb5 = listEmptyList13;
        List listZza2 = listEmptyList14;
        JSONObject jSONObjectZzd6 = jSONObject;
        zzccb zzccbVarZza = null;
        int iZzc = 0;
        int iZzd = 0;
        String strNextString19 = strNextString18;
        String strNextString20 = strNextString19;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            String str = strNextName == null ? "" : strNextName;
            switch (str.hashCode()) {
                case -2138196627:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    b = !str.equals("ad_source_instance_name") ? (byte) -1 : (byte) 59;
                    break;
                case -1980587809:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("debug_signals")) {
                        b = Ascii.FS;
                        break;
                    }
                    break;
                case -1965512151:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("omid_settings")) {
                        b = 41;
                        break;
                    }
                    break;
                case -1964744830:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("offline_ad_config")) {
                        b = 80;
                        break;
                    }
                    break;
                case -1871425831:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("recursive_server_response_data")) {
                        b = 69;
                        break;
                    }
                    break;
                case -1843156475:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("is_consent")) {
                        b = 71;
                        break;
                    }
                    break;
                case -1840512279:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("presentation_urls")) {
                        b = 82;
                        break;
                    }
                    break;
                case -1828733410:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("network_ping_config")) {
                        b = 79;
                        break;
                    }
                    break;
                case -1812055556:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("play_prewarm_options")) {
                        b = 49;
                        break;
                    }
                    break;
                case -1785028569:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("parallel_key")) {
                        b = 73;
                        break;
                    }
                    break;
                case -1776946669:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("ad_source_name")) {
                        b = 57;
                        break;
                    }
                    break;
                case -1662989631:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("is_interscroller")) {
                        b = 53;
                        break;
                    }
                    break;
                case -1620552059:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("preload_sort_type")) {
                        b = 77;
                        break;
                    }
                    break;
                case -1620470467:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("backend_query_id")) {
                        b = 47;
                        break;
                    }
                    break;
                case -1550155393:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("nofill_urls")) {
                        b = Ascii.CR;
                        break;
                    }
                    break;
                case -1440104884:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("is_custom_close_blocked")) {
                        b = 35;
                        break;
                    }
                    break;
                case -1439500848:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("orientation")) {
                        b = 37;
                        break;
                    }
                    break;
                case -1428969291:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("enable_omid")) {
                        b = 39;
                        break;
                    }
                    break;
                case -1406227629:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("buffer_click_url_as_ready_to_ping")) {
                        b = 67;
                        break;
                    }
                    break;
                case -1403779768:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("showable_impression_type")) {
                        b = 44;
                        break;
                    }
                    break;
                case -1375413093:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("ad_cover")) {
                        b = 54;
                        break;
                    }
                    break;
                case -1360811658:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("ad_sizes")) {
                        b = 19;
                        break;
                    }
                    break;
                case -1306015996:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("adapters")) {
                        b = Ascii.DC4;
                        break;
                    }
                    break;
                case -1303332046:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("test_mode_enabled")) {
                        b = 34;
                        break;
                    }
                    break;
                case -1289032093:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("extras")) {
                        b = Ascii.GS;
                        break;
                    }
                    break;
                case -1240082064:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("ad_event_value")) {
                        b = 51;
                        break;
                    }
                    break;
                case -1234181075:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("allow_pub_rendered_attribution")) {
                        b = Ascii.RS;
                        break;
                    }
                    break;
                case -1168140544:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("presentation_error_urls")) {
                        b = Ascii.SO;
                        break;
                    }
                    break;
                case -1152230954:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("ad_type")) {
                        b = 1;
                        break;
                    }
                    break;
                case -1146534047:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("is_scroll_aware")) {
                        b = 43;
                        break;
                    }
                    break;
                case -1115838944:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("fill_urls")) {
                        b = Ascii.FF;
                        break;
                    }
                    break;
                case -1081936678:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("allocation_id")) {
                        b = Ascii.NAK;
                        break;
                    }
                    break;
                case -1078050970:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("video_complete_urls")) {
                        b = 8;
                        break;
                    }
                    break;
                case -1051269058:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("active_view")) {
                        b = Ascii.EM;
                        break;
                    }
                    break;
                case -982608540:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("valid_from_timestamp")) {
                        b = 10;
                        break;
                    }
                    break;
                case -972056451:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("ad_source_instance_id")) {
                        b = 60;
                        break;
                    }
                    break;
                case -776859333:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("click_urls")) {
                        b = 2;
                        break;
                    }
                    break;
                case -652881372:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("on_device_storage_configs")) {
                        b = 84;
                        break;
                    }
                    break;
                case -570101180:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("late_load_urls")) {
                        b = 74;
                        break;
                    }
                    break;
                case -544216775:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("safe_browsing")) {
                        b = Ascii.SUB;
                        break;
                    }
                    break;
                case -437057161:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("imp_urls")) {
                        b = 3;
                        break;
                    }
                    break;
                case -404433734:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("rtb_native_required_assets")) {
                        b = 62;
                        break;
                    }
                    break;
                case -404326515:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("render_timeout_ms")) {
                        b = 38;
                        break;
                    }
                    break;
                case -397704715:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("ad_close_time_ms")) {
                        b = 45;
                        break;
                    }
                    break;
                case -388807511:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals(ShareConstants.STORY_DEEP_LINK_URL)) {
                        b = SignedBytes.MAX_POWER_OF_TWO;
                        break;
                    }
                    break;
                case -369773488:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("is_close_button_enabled")) {
                        b = 50;
                        break;
                    }
                    break;
                case -213449460:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("force_disable_hardware_acceleration")) {
                        b = 65;
                        break;
                    }
                    break;
                case -213424028:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals(MBridgeConstans.EXTRA_KEY_WM)) {
                        b = 46;
                        break;
                    }
                    break;
                case -180214626:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("native_required_asset_viewability")) {
                        b = 63;
                        break;
                    }
                    break;
                case -154616268:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("is_offline_ad")) {
                        b = Base64.padSymbol;
                        break;
                    }
                    break;
                case -29338502:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("allow_custom_click_gesture")) {
                        b = 32;
                        break;
                    }
                    break;
                case 3107:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("ad")) {
                        b = Ascii.DC2;
                        break;
                    }
                    break;
                case 3355:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("id")) {
                        b = Ascii.ETB;
                        break;
                    }
                    break;
                case 3076010:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("data")) {
                        b = Ascii.SYN;
                        break;
                    }
                    break;
                case 37109963:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("request_id")) {
                        b = 68;
                        break;
                    }
                    break;
                case 63195984:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("render_test_label")) {
                        b = 33;
                        break;
                    }
                    break;
                case 107433883:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("qdata")) {
                        b = Ascii.CAN;
                        break;
                    }
                    break;
                case 230323073:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("ad_load_urls")) {
                        b = 4;
                        break;
                    }
                    break;
                case 281223176:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("is_secondary_analytics_logging_enabled")) {
                        b = 87;
                        break;
                    }
                    break;
                case 418392395:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("is_closable_area_disabled")) {
                        b = 36;
                        break;
                    }
                    break;
                case 542250332:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("consent_form_action_identifier")) {
                        b = 72;
                        break;
                    }
                    break;
                case 549176928:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("presentation_error_timeout_ms")) {
                        b = Ascii.DLE;
                        break;
                    }
                    break;
                case 597473788:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("debug_dialog_string")) {
                        b = Ascii.ESC;
                        break;
                    }
                    break;
                case 639133141:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("response_info_extras_override")) {
                        b = 86;
                        break;
                    }
                    break;
                case 754887508:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("container_sizes")) {
                        b = 17;
                        break;
                    }
                    break;
                case 791122864:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("impression_type")) {
                        b = 5;
                        break;
                    }
                    break;
                case 805095541:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("analytics_event_name_to_parameters_map")) {
                        b = 78;
                        break;
                    }
                    break;
                case 1010584092:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("transaction_id")) {
                        b = 9;
                        break;
                    }
                    break;
                case 1100650276:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("rewards")) {
                        b = Ascii.VT;
                        break;
                    }
                    break;
                case 1141602460:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("adapter_response_info_key")) {
                        b = 56;
                        break;
                    }
                    break;
                case 1186014765:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("cache_hit_urls")) {
                        b = 66;
                        break;
                    }
                    break;
                case 1303622534:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("preload_sort_value")) {
                        b = 76;
                        break;
                    }
                    break;
                case 1321720943:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("allow_pub_owned_ad_view")) {
                        b = Ascii.US;
                        break;
                    }
                    break;
                case 1422388341:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("is_collapsible")) {
                        b = 70;
                        break;
                    }
                    break;
                case 1437255331:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals(CampaignEx.JSON_KEY_AD_SOURCE_ID)) {
                        b = 58;
                        break;
                    }
                    break;
                case 1556932485:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("post_click_lifecycle_monitoring_duration_ms")) {
                        b = 81;
                        break;
                    }
                    break;
                case 1565514205:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("adapter_only_third_party_impression")) {
                        b = 85;
                        break;
                    }
                    break;
                case 1637553475:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("bid_response")) {
                        b = 40;
                        break;
                    }
                    break;
                case 1638957285:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("video_start_urls")) {
                        b = 6;
                        break;
                    }
                    break;
                case 1686319423:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("ad_network_class_name")) {
                        b = 55;
                        break;
                    }
                    break;
                case 1688341040:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("video_reward_urls")) {
                        b = 7;
                        break;
                    }
                    break;
                case 1799285870:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("use_third_party_container_height")) {
                        b = 48;
                        break;
                    }
                    break;
                case 1839650832:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("renderers")) {
                        b = 0;
                        break;
                    }
                    break;
                case 1875425491:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("is_analytics_logging_enabled")) {
                        b = 42;
                        break;
                    }
                    break;
                case 2004337096:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("recursive_signal_collection")) {
                        b = 88;
                        break;
                    }
                    break;
                case 2068142375:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("rule_line_external_id")) {
                        b = 52;
                        break;
                    }
                    break;
                case 2072888499:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("manual_tracking_urls")) {
                        b = Ascii.SI;
                        break;
                    }
                    break;
                case 2075506442:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (str.equals("render_serially")) {
                        b = 75;
                        break;
                    }
                    break;
                case 2117205836:
                    listZzb = listEmptyList10;
                    list = listEmptyList9;
                    if (str.equals("flow_control")) {
                        b = 83;
                        break;
                    }
                    break;
                default:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    break;
            }
            switch (b) {
                case 0:
                    listEmptyList = com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 1:
                    iZzc = zzc(jsonReader.nextString());
                    listEmptyList9 = list;
                    break;
                case 2:
                    listEmptyList2 = com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 3:
                    listEmptyList3 = com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 4:
                    listEmptyList4 = com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 5:
                    iZzd = zzd(jsonReader.nextInt());
                    listEmptyList9 = list;
                    break;
                case 6:
                    listEmptyList5 = com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 7:
                    listEmptyList6 = com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 8:
                    listEmptyList7 = com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 9:
                    strNextString20 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 10:
                    strNextString19 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 11:
                    zzccbVarZza = zzccb.zza(com.google.android.gms.ads.internal.util.zzbp.zze(jsonReader));
                    listEmptyList9 = list;
                    break;
                case 12:
                    listEmptyList8 = com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 13:
                    listEmptyList9 = com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    break;
                case 14:
                    listZzb = com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 15:
                    listZzb4 = com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 16:
                    iNextInt3 = jsonReader.nextInt();
                    listEmptyList9 = list;
                    break;
                case 17:
                    listZza = zzfkg.zza(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 18:
                    zzfkkVar = new zzfkk(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 19:
                    listZza2 = zzfkg.zza(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 20:
                    listZzb5 = com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 21:
                    strNextString2 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 22:
                    jSONObjectZzd6 = com.google.android.gms.ads.internal.util.zzbp.zzd(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 23:
                    strNextString3 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 24:
                    strNextString4 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 25:
                    string = com.google.android.gms.ads.internal.util.zzbp.zzd(jsonReader).toString();
                    listEmptyList9 = list;
                    break;
                case 26:
                    zzcdkVarZza = zzcdk.zza(com.google.android.gms.ads.internal.util.zzbp.zzd(jsonReader));
                    listEmptyList9 = list;
                    break;
                case 27:
                    strNextString5 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 28:
                    jSONObjectZzd = com.google.android.gms.ads.internal.util.zzbp.zzd(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 29:
                    jSONObjectZzd2 = com.google.android.gms.ads.internal.util.zzbp.zzd(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 30:
                    zNextBoolean2 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 31:
                    zNextBoolean3 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 32:
                    zNextBoolean4 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 33:
                    zNextBoolean5 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 34:
                    zNextBoolean6 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 35:
                    zNextBoolean7 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 36:
                    zNextBoolean8 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 37:
                    iZze = zze(jsonReader.nextString());
                    listEmptyList9 = list;
                    break;
                case 38:
                    iNextInt4 = jsonReader.nextInt();
                    listEmptyList9 = list;
                    break;
                case 39:
                    zNextBoolean9 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 40:
                    strNextString6 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 41:
                    jSONObjectZzd3 = com.google.android.gms.ads.internal.util.zzbp.zzd(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 42:
                    zNextBoolean10 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 43:
                    zNextBoolean11 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 44:
                    iNextInt5 = jsonReader.nextInt();
                    listEmptyList9 = list;
                    break;
                case 45:
                    iNextInt = jsonReader.nextInt();
                    listEmptyList9 = list;
                    break;
                case 46:
                    strNextString7 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 47:
                    strNextString8 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 48:
                    zNextBoolean12 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 49:
                    zzbzhVarZza = zzbzh.zza(com.google.android.gms.ads.internal.util.zzbp.zzd(jsonReader));
                    listEmptyList9 = list;
                    break;
                case 50:
                    jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 51:
                    zztVarZza = com.google.android.gms.ads.internal.client.zzt.zza(com.google.android.gms.ads.internal.util.zzbp.zzd(jsonReader));
                    listEmptyList9 = list;
                    break;
                case 52:
                    strNextString9 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 53:
                    zNextBoolean13 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 54:
                    jSONObjectZzd4 = com.google.android.gms.ads.internal.util.zzbp.zzd(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 55:
                    strNextString10 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 56:
                    strNextString17 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 57:
                    strNextString11 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 58:
                    strNextString12 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 59:
                    strNextString13 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 60:
                    strNextString14 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 61:
                    zNextBoolean14 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 62:
                    jSONObjectZzd5 = com.google.android.gms.ads.internal.util.zzbp.zzd(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 63:
                    zNextBoolean15 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 64:
                    strNextString = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 65:
                    zNextBoolean16 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 66:
                    com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 67:
                    zNextBoolean17 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 68:
                    strNextString15 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 69:
                    strNextString16 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 70:
                    zNextBoolean18 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 71:
                    zNextBoolean19 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 72:
                    iNextInt6 = jsonReader.nextInt();
                    listEmptyList9 = list;
                    break;
                case 73:
                    strNextString18 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case EACTags.CERTIFICATION_AUTHORITY_PUBLIC_KEY /* 74 */:
                    listZzb2 = com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 75:
                    zNextBoolean20 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 76:
                    dNextDouble = jsonReader.nextDouble();
                    listEmptyList9 = list;
                    break;
                case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                    iZza = zzftl.zza(jsonReader.nextInt());
                    listEmptyList9 = list;
                    break;
                case 78:
                    if (!((Boolean) zzbiq.zzaO.zzg()).booleanValue()) {
                        jsonReader.skipValue();
                        listEmptyList9 = list;
                    } else {
                        mapZzc = com.google.android.gms.ads.internal.util.zzbp.zzc(jsonReader);
                        listEmptyList9 = list;
                    }
                    break;
                case 79:
                    if (!((Boolean) zzbiq.zzjP.zzg()).booleanValue()) {
                        jsonReader.skipValue();
                        listEmptyList9 = list;
                    } else {
                        zzvVarZzb = com.google.android.gms.ads.internal.util.client.zzv.zzb(com.google.android.gms.ads.internal.util.zzbp.zzd(jsonReader));
                        listEmptyList9 = list;
                    }
                    break;
                case 80:
                    if (!((Boolean) zzbiq.zzjR.zzg()).booleanValue()) {
                        jsonReader.skipValue();
                        listEmptyList9 = list;
                    } else {
                        zzwVarZzd = com.google.android.gms.ads.internal.util.client.zzw.zzd(com.google.android.gms.ads.internal.util.zzbp.zzd(jsonReader));
                        listEmptyList9 = list;
                    }
                    break;
                case 81:
                    if (((Boolean) zzbiq.zzop.zzg()).booleanValue()) {
                        iNextInt2 = jsonReader.nextInt();
                    } else {
                        jsonReader.skipValue();
                    }
                    listEmptyList9 = list;
                    break;
                case EACTags.HISTORICAL_BYTES /* 82 */:
                    listZzb3 = com.google.android.gms.ads.internal.util.zzbp.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 83:
                    zNextBoolean21 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 84:
                    if (!((Boolean) zzbiq.zziK.zzg()).booleanValue()) {
                        jsonReader.skipValue();
                        listEmptyList9 = list;
                    } else {
                        zzgwmVarZza = zzeap.zza(jsonReader);
                        listEmptyList9 = list;
                    }
                    break;
                case JpegTranscoderUtils.DEFAULT_JPEG_QUALITY /* 85 */:
                    zNextBoolean22 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 86:
                    if (((Boolean) zzbiq.zzhL.zzg()).booleanValue()) {
                        try {
                            Bundle bundleZzl = com.google.android.gms.ads.internal.util.zzbp.zzl(com.google.android.gms.ads.internal.util.zzbp.zzd(jsonReader));
                            if (bundleZzl != null) {
                                bundle2 = bundleZzl;
                            }
                        } catch (IllegalStateException unused) {
                            jsonReader.skipValue();
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                    listEmptyList9 = list;
                    break;
                case 87:
                    zNextBoolean = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 88:
                    jSONArrayZze = com.google.android.gms.ads.internal.util.zzbp.zze(jsonReader);
                    listEmptyList9 = list;
                    break;
                default:
                    jsonReader.skipValue();
                    listEmptyList9 = list;
                    break;
            }
            listEmptyList10 = listZzb;
        }
        jsonReader.endObject();
        this.zza = listEmptyList;
        this.zzb = iZzc;
        this.zzc = listEmptyList2;
        this.zzd = listEmptyList3;
        this.zzf = listEmptyList4;
        this.zze = iZzd;
        this.zzg = listEmptyList5;
        this.zzh = listEmptyList6;
        this.zzi = listEmptyList7;
        this.zzj = strNextString20;
        this.zzk = strNextString19;
        this.zzl = zzccbVarZza;
        this.zzm = listEmptyList8;
        this.zzn = listEmptyList9;
        this.zzo = listEmptyList10;
        this.zzp = listZzb4;
        this.zzq = iNextInt3;
        this.zzr = listZza;
        this.zzs = zzfkkVar;
        this.zzt = listZzb5;
        this.zzu = listZza2;
        this.zzw = strNextString2;
        this.zzv = jSONObjectZzd6;
        this.zzx = strNextString3;
        this.zzy = strNextString4;
        this.zzz = string;
        this.zzA = zzcdkVarZza;
        this.zzB = strNextString5;
        this.zzC = jSONObjectZzd;
        this.zzD = jSONObjectZzd2;
        this.zzJ = zNextBoolean2;
        this.zzK = zNextBoolean3;
        this.zzL = zNextBoolean4;
        this.zzM = zNextBoolean5;
        this.zzN = zNextBoolean6;
        this.zzO = zNextBoolean7;
        this.zzP = zNextBoolean8;
        this.zzQ = iZze;
        this.zzR = iNextInt4;
        this.zzT = zNextBoolean9;
        this.zzU = strNextString6;
        this.zzV = new zzflb(jSONObjectZzd3);
        this.zzW = zNextBoolean10;
        this.zzX = zNextBoolean11;
        this.zzY = iNextInt5;
        this.zzZ = strNextString7;
        this.zzaa = iNextInt;
        this.zzab = strNextString8;
        this.zzac = zNextBoolean12;
        this.zzad = zzbzhVarZza;
        this.zzae = zztVarZza;
        this.zzaf = strNextString9;
        this.zzag = zNextBoolean13;
        this.zzah = jSONObjectZzd4;
        this.zzE = strNextString10;
        this.zzF = strNextString11;
        this.zzG = strNextString12;
        this.zzH = strNextString13;
        this.zzI = strNextString14;
        this.zzai = zNextBoolean14;
        this.zzaj = jSONObjectZzd5;
        this.zzak = zNextBoolean15;
        this.zzal = strNextString;
        this.zzam = zNextBoolean16;
        this.zzS = zNextBoolean17;
        this.zzan = strNextString15;
        this.zzao = strNextString16;
        this.zzap = strNextString17;
        this.zzaq = zNextBoolean18;
        this.zzar = zNextBoolean19;
        this.zzas = iNextInt6;
        this.zzau = listZzb2;
        this.zzat = strNextString18;
        this.zzav = zNextBoolean20;
        this.zzaw = mapZzc;
        this.zzax = zzvVarZzb;
        this.zzay = zzwVarZzd;
        this.zzaz = dNextDouble;
        this.zzaI = iZza;
        this.zzaA = listZzb3;
        this.zzaB = zNextBoolean21;
        this.zzaC = zzgwmVarZza;
        this.zzaD = zNextBoolean22;
        this.zzaE = iNextInt2;
        this.zzaF = bundle2;
        this.zzaG = zNextBoolean;
        this.zzaH = jSONArrayZze;
    }

    public static String zza(int i) {
        switch (i) {
            case 1:
                return "BANNER";
            case 2:
                return "INTERSTITIAL";
            case 3:
                return "NATIVE_EXPRESS";
            case 4:
                return "NATIVE";
            case 5:
                return "REWARDED";
            case 6:
                return "APP_OPEN_AD";
            case 7:
                return "REWARDED_INTERSTITIAL";
            default:
                return "UNKNOWN";
        }
    }

    private static int zzc(String str) {
        if ("banner".equals(str)) {
            return 1;
        }
        if ("interstitial".equals(str)) {
            return 2;
        }
        if ("native_express".equals(str)) {
            return 3;
        }
        if ("native".equals(str)) {
            return 4;
        }
        if ("rewarded".equals(str)) {
            return 5;
        }
        if ("app_open_ad".equals(str)) {
            return 6;
        }
        return "rewarded_interstitial".equals(str) ? 7 : 0;
    }

    private static int zzd(int i) {
        if (i == 0 || i == 1 || i == 3 || i == 4) {
            return i;
        }
        return 0;
    }

    private static int zze(String str) {
        if (DevLauncherOrientation.LANDSCAPE.equalsIgnoreCase(str)) {
            return 6;
        }
        return DevLauncherOrientation.PORTRAIT.equalsIgnoreCase(str) ? 7 : -1;
    }

    public final boolean zzb() {
        return this.zzai || this.zzay != null;
    }
}

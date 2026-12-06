package com.mbridge.msdk.foundation.same.report.metrics;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.tracker.m;
import com.mbridge.msdk.tracker.network.toolbox.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SameMetricsReport.java */
/* JADX INFO: loaded from: classes13.dex */
public class f {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060 A[Catch: Exception -> 0x0864, TRY_LEAVE, TryCatch #2 {Exception -> 0x0864, blocks: (B:3:0x001d, B:5:0x0029, B:8:0x0030, B:10:0x003c, B:38:0x00a6, B:40:0x00ac, B:47:0x00c8, B:49:0x00ce, B:51:0x00d3, B:54:0x00f8, B:56:0x00fe, B:63:0x012d, B:65:0x0131, B:66:0x0134, B:67:0x0138, B:69:0x013e, B:72:0x0147, B:74:0x0190, B:76:0x01ef, B:78:0x01f9, B:80:0x020c, B:81:0x0215, B:83:0x0228, B:85:0x0237, B:86:0x0244, B:89:0x0250, B:92:0x0282, B:94:0x0288, B:96:0x028e, B:97:0x02af, B:98:0x02ba, B:100:0x02c4, B:102:0x02ca, B:105:0x02fd, B:107:0x0305, B:109:0x030b, B:110:0x032c, B:111:0x0337, B:113:0x033f, B:115:0x0345, B:116:0x0366, B:117:0x0371, B:119:0x0379, B:121:0x037f, B:122:0x03a0, B:123:0x03ab, B:126:0x03c0, B:128:0x03ca, B:129:0x03d0, B:130:0x03d5, B:132:0x03db, B:134:0x03e9, B:137:0x03f9, B:139:0x03ff, B:146:0x044b, B:148:0x0455, B:151:0x0461, B:153:0x0467, B:154:0x0482, B:155:0x0486, B:157:0x048c, B:158:0x04a7, B:159:0x04aa, B:161:0x04b4, B:163:0x04c3, B:164:0x04e6, B:165:0x04ef, B:168:0x04f9, B:170:0x04ff, B:176:0x0542, B:180:0x054e, B:182:0x0564, B:184:0x058c, B:186:0x0594, B:188:0x05bc, B:190:0x05c0, B:192:0x05d0, B:193:0x05d5, B:195:0x05df, B:196:0x05e8, B:198:0x05ee, B:199:0x05fb, B:201:0x0619, B:203:0x0620, B:204:0x062d, B:206:0x0637, B:207:0x0640, B:209:0x0648, B:211:0x064f, B:212:0x065c, B:214:0x0666, B:215:0x066f, B:216:0x067c, B:218:0x0684, B:223:0x0692, B:226:0x06a0, B:228:0x06c6, B:230:0x06cc, B:232:0x06d1, B:231:0x06cf, B:233:0x06d8, B:235:0x06e0, B:237:0x06e6, B:239:0x06eb, B:238:0x06e9, B:240:0x06f2, B:243:0x06fc, B:245:0x0704, B:246:0x070c, B:248:0x071a, B:250:0x0720, B:252:0x0725, B:254:0x0734, B:256:0x073a, B:258:0x073f, B:262:0x0751, B:266:0x0771, B:268:0x077a, B:271:0x0796, B:273:0x07a2, B:279:0x07b1, B:281:0x07bd, B:283:0x07c7, B:289:0x07de, B:291:0x07f1, B:293:0x07f7, B:295:0x07fc, B:294:0x07fa, B:290:0x07e8, B:284:0x07d0, B:286:0x07d6, B:305:0x0837, B:296:0x0804, B:298:0x0812, B:300:0x0825, B:302:0x082b, B:304:0x0830, B:303:0x082e, B:299:0x081c, B:269:0x0786, B:265:0x076d, B:257:0x073d, B:251:0x0723, B:187:0x05b5, B:183:0x0585, B:171:0x051a, B:172:0x051e, B:174:0x0524, B:175:0x053f, B:140:0x041c, B:141:0x0422, B:143:0x042a, B:144:0x0445, B:103:0x02ed, B:90:0x0273, B:82:0x021f, B:75:0x01d0, B:41:0x00b4, B:43:0x00ba, B:46:0x00c5, B:44:0x00bf, B:19:0x0060, B:23:0x0074, B:26:0x007d, B:28:0x0083, B:31:0x008e, B:33:0x0094, B:29:0x0088, B:35:0x009a, B:18:0x0057, B:58:0x010c, B:60:0x0127, B:11:0x0041, B:13:0x0047), top: B:317:0x001d, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0869  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce A[Catch: Exception -> 0x0864, TryCatch #2 {Exception -> 0x0864, blocks: (B:3:0x001d, B:5:0x0029, B:8:0x0030, B:10:0x003c, B:38:0x00a6, B:40:0x00ac, B:47:0x00c8, B:49:0x00ce, B:51:0x00d3, B:54:0x00f8, B:56:0x00fe, B:63:0x012d, B:65:0x0131, B:66:0x0134, B:67:0x0138, B:69:0x013e, B:72:0x0147, B:74:0x0190, B:76:0x01ef, B:78:0x01f9, B:80:0x020c, B:81:0x0215, B:83:0x0228, B:85:0x0237, B:86:0x0244, B:89:0x0250, B:92:0x0282, B:94:0x0288, B:96:0x028e, B:97:0x02af, B:98:0x02ba, B:100:0x02c4, B:102:0x02ca, B:105:0x02fd, B:107:0x0305, B:109:0x030b, B:110:0x032c, B:111:0x0337, B:113:0x033f, B:115:0x0345, B:116:0x0366, B:117:0x0371, B:119:0x0379, B:121:0x037f, B:122:0x03a0, B:123:0x03ab, B:126:0x03c0, B:128:0x03ca, B:129:0x03d0, B:130:0x03d5, B:132:0x03db, B:134:0x03e9, B:137:0x03f9, B:139:0x03ff, B:146:0x044b, B:148:0x0455, B:151:0x0461, B:153:0x0467, B:154:0x0482, B:155:0x0486, B:157:0x048c, B:158:0x04a7, B:159:0x04aa, B:161:0x04b4, B:163:0x04c3, B:164:0x04e6, B:165:0x04ef, B:168:0x04f9, B:170:0x04ff, B:176:0x0542, B:180:0x054e, B:182:0x0564, B:184:0x058c, B:186:0x0594, B:188:0x05bc, B:190:0x05c0, B:192:0x05d0, B:193:0x05d5, B:195:0x05df, B:196:0x05e8, B:198:0x05ee, B:199:0x05fb, B:201:0x0619, B:203:0x0620, B:204:0x062d, B:206:0x0637, B:207:0x0640, B:209:0x0648, B:211:0x064f, B:212:0x065c, B:214:0x0666, B:215:0x066f, B:216:0x067c, B:218:0x0684, B:223:0x0692, B:226:0x06a0, B:228:0x06c6, B:230:0x06cc, B:232:0x06d1, B:231:0x06cf, B:233:0x06d8, B:235:0x06e0, B:237:0x06e6, B:239:0x06eb, B:238:0x06e9, B:240:0x06f2, B:243:0x06fc, B:245:0x0704, B:246:0x070c, B:248:0x071a, B:250:0x0720, B:252:0x0725, B:254:0x0734, B:256:0x073a, B:258:0x073f, B:262:0x0751, B:266:0x0771, B:268:0x077a, B:271:0x0796, B:273:0x07a2, B:279:0x07b1, B:281:0x07bd, B:283:0x07c7, B:289:0x07de, B:291:0x07f1, B:293:0x07f7, B:295:0x07fc, B:294:0x07fa, B:290:0x07e8, B:284:0x07d0, B:286:0x07d6, B:305:0x0837, B:296:0x0804, B:298:0x0812, B:300:0x0825, B:302:0x082b, B:304:0x0830, B:303:0x082e, B:299:0x081c, B:269:0x0786, B:265:0x076d, B:257:0x073d, B:251:0x0723, B:187:0x05b5, B:183:0x0585, B:171:0x051a, B:172:0x051e, B:174:0x0524, B:175:0x053f, B:140:0x041c, B:141:0x0422, B:143:0x042a, B:144:0x0445, B:103:0x02ed, B:90:0x0273, B:82:0x021f, B:75:0x01d0, B:41:0x00b4, B:43:0x00ba, B:46:0x00c5, B:44:0x00bf, B:19:0x0060, B:23:0x0074, B:26:0x007d, B:28:0x0083, B:31:0x008e, B:33:0x0094, B:29:0x0088, B:35:0x009a, B:18:0x0057, B:58:0x010c, B:60:0x0127, B:11:0x0041, B:13:0x0047), top: B:317:0x001d, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d3 A[Catch: Exception -> 0x0864, TRY_LEAVE, TryCatch #2 {Exception -> 0x0864, blocks: (B:3:0x001d, B:5:0x0029, B:8:0x0030, B:10:0x003c, B:38:0x00a6, B:40:0x00ac, B:47:0x00c8, B:49:0x00ce, B:51:0x00d3, B:54:0x00f8, B:56:0x00fe, B:63:0x012d, B:65:0x0131, B:66:0x0134, B:67:0x0138, B:69:0x013e, B:72:0x0147, B:74:0x0190, B:76:0x01ef, B:78:0x01f9, B:80:0x020c, B:81:0x0215, B:83:0x0228, B:85:0x0237, B:86:0x0244, B:89:0x0250, B:92:0x0282, B:94:0x0288, B:96:0x028e, B:97:0x02af, B:98:0x02ba, B:100:0x02c4, B:102:0x02ca, B:105:0x02fd, B:107:0x0305, B:109:0x030b, B:110:0x032c, B:111:0x0337, B:113:0x033f, B:115:0x0345, B:116:0x0366, B:117:0x0371, B:119:0x0379, B:121:0x037f, B:122:0x03a0, B:123:0x03ab, B:126:0x03c0, B:128:0x03ca, B:129:0x03d0, B:130:0x03d5, B:132:0x03db, B:134:0x03e9, B:137:0x03f9, B:139:0x03ff, B:146:0x044b, B:148:0x0455, B:151:0x0461, B:153:0x0467, B:154:0x0482, B:155:0x0486, B:157:0x048c, B:158:0x04a7, B:159:0x04aa, B:161:0x04b4, B:163:0x04c3, B:164:0x04e6, B:165:0x04ef, B:168:0x04f9, B:170:0x04ff, B:176:0x0542, B:180:0x054e, B:182:0x0564, B:184:0x058c, B:186:0x0594, B:188:0x05bc, B:190:0x05c0, B:192:0x05d0, B:193:0x05d5, B:195:0x05df, B:196:0x05e8, B:198:0x05ee, B:199:0x05fb, B:201:0x0619, B:203:0x0620, B:204:0x062d, B:206:0x0637, B:207:0x0640, B:209:0x0648, B:211:0x064f, B:212:0x065c, B:214:0x0666, B:215:0x066f, B:216:0x067c, B:218:0x0684, B:223:0x0692, B:226:0x06a0, B:228:0x06c6, B:230:0x06cc, B:232:0x06d1, B:231:0x06cf, B:233:0x06d8, B:235:0x06e0, B:237:0x06e6, B:239:0x06eb, B:238:0x06e9, B:240:0x06f2, B:243:0x06fc, B:245:0x0704, B:246:0x070c, B:248:0x071a, B:250:0x0720, B:252:0x0725, B:254:0x0734, B:256:0x073a, B:258:0x073f, B:262:0x0751, B:266:0x0771, B:268:0x077a, B:271:0x0796, B:273:0x07a2, B:279:0x07b1, B:281:0x07bd, B:283:0x07c7, B:289:0x07de, B:291:0x07f1, B:293:0x07f7, B:295:0x07fc, B:294:0x07fa, B:290:0x07e8, B:284:0x07d0, B:286:0x07d6, B:305:0x0837, B:296:0x0804, B:298:0x0812, B:300:0x0825, B:302:0x082b, B:304:0x0830, B:303:0x082e, B:299:0x081c, B:269:0x0786, B:265:0x076d, B:257:0x073d, B:251:0x0723, B:187:0x05b5, B:183:0x0585, B:171:0x051a, B:172:0x051e, B:174:0x0524, B:175:0x053f, B:140:0x041c, B:141:0x0422, B:143:0x042a, B:144:0x0445, B:103:0x02ed, B:90:0x0273, B:82:0x021f, B:75:0x01d0, B:41:0x00b4, B:43:0x00ba, B:46:0x00c5, B:44:0x00bf, B:19:0x0060, B:23:0x0074, B:26:0x007d, B:28:0x0083, B:31:0x008e, B:33:0x0094, B:29:0x0088, B:35:0x009a, B:18:0x0057, B:58:0x010c, B:60:0x0127, B:11:0x0041, B:13:0x0047), top: B:317:0x001d, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Map<String, String> c(String str, c cVar) {
        CampaignEx campaignEx;
        int i;
        CampaignEx.c cVar2;
        String str2;
        String str3;
        String str4;
        String str5 = str;
        String str6 = "rid_n";
        String str7 = CampaignEx.JSON_KEY_EC_TEMP_ID;
        e eVar = new e();
        try {
            if (Arrays.asList(b.g).contains(str5)) {
                return eVar.a();
            }
            if (cVar == null) {
                eVar.a("metrics_data_reason", "metrics 上报时意外为空");
                return eVar.a();
            }
            List arrayList = new ArrayList();
            try {
            } catch (Throwable th) {
                q0.b("SameMetricsReport", th.getMessage());
            }
            if (cVar.n() != null) {
                if (cVar.n().getAdType() == 295) {
                    if (cVar.n() != null) {
                        arrayList.add(cVar.n());
                    } else {
                        List<CampaignEx> listO = cVar.o() != null ? cVar.o() : cVar.m();
                        if (listO != null) {
                            arrayList.addAll(listO);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        return eVar.a();
                    }
                    Map<String, Map<String, String>> mapW = cVar.w();
                    List<CampaignEx> list = arrayList;
                    String str8 = cVar.t() + str5;
                    if (mapW.containsKey(str8) && mapW.get(str8) != null && mapW.get(str8).containsKey("126_exclude")) {
                        try {
                            String str9 = mapW.get(str8).get("126_exclude");
                            mapW.get(str8).remove("126_exclude");
                            if ("1".equals(str9)) {
                                return eVar.a();
                            }
                        } catch (Exception e) {
                            if (MBridgeConstans.DEBUG) {
                                e.printStackTrace();
                            }
                        }
                    }
                    for (CampaignEx campaignEx2 : list) {
                        if (campaignEx2 != null) {
                            eVar.a(CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(campaignEx2.getFilterCallBackState()));
                            eVar.a("r_index", Integer.valueOf(campaignEx2.getSecondRequestIndex()));
                            eVar.a("s_show_index", Integer.valueOf(campaignEx2.getSecondShowIndex()));
                            eVar.a(CampaignEx.KEY_SECOND_FILTER_AD_VIDEO_CALL_STATE, Integer.valueOf(campaignEx2.getFilterAdsVideoCallState()));
                            eVar.a(CampaignEx.KEY_SECOND_FILTER_AD_SHOW_CALL_STATE, Integer.valueOf(campaignEx2.getFilterAdsShowCallState()));
                            ArrayList<Integer> rsIgnoreCheckRule = campaignEx2.getRsIgnoreCheckRule();
                            if (rsIgnoreCheckRule != null) {
                                i = 1;
                                campaignEx = campaignEx2;
                                eVar.a("ignore_video", Integer.valueOf(!rsIgnoreCheckRule.contains(0) ? 1 : 0));
                                eVar.a("ignore_template", Integer.valueOf(!rsIgnoreCheckRule.contains(1) ? 1 : 0));
                                eVar.a("ignore_ec", Integer.valueOf(!rsIgnoreCheckRule.contains(2) ? 1 : 0));
                            } else {
                                campaignEx = campaignEx2;
                                i = 1;
                                eVar.a("ignore_video", 1);
                                eVar.a("ignore_template", 1);
                                eVar.a("ignore_ec", 1);
                            }
                            if (TextUtils.isEmpty(campaignEx.getNLRid())) {
                                eVar.a("lrid", campaignEx.getLocalRequestId());
                            } else {
                                eVar.a("n_lrid", campaignEx.getNLRid());
                                if (!TextUtils.isEmpty(campaignEx.getNRid())) {
                                    eVar.a("n_rid", campaignEx.getNRid());
                                }
                                eVar.a("lrid", campaignEx.getLocalRequestId());
                            }
                            eVar.a("rid", campaignEx.getRequestId());
                            if (campaignEx.getMof_tplid() != 0) {
                                eVar.a("stid", Integer.valueOf(campaignEx.getMof_tplid()));
                            }
                            CampaignEx.c rewardTemplateMode = campaignEx.getRewardTemplateMode();
                            if (eVar.a(CampaignEx.KEY_LOCAL_CHECK_STATE)) {
                                cVar2 = rewardTemplateMode;
                                eVar.a(CampaignEx.KEY_LOCAL_CHECK_STATE, eVar.b(CampaignEx.KEY_LOCAL_CHECK_STATE) + com.amazon.a.a.o.b.f.f4369a + campaignEx.getLocalCheckShow());
                            } else {
                                cVar2 = rewardTemplateMode;
                                eVar.a(CampaignEx.KEY_LOCAL_CHECK_STATE, Integer.valueOf(campaignEx.getLocalCheckShow()));
                            }
                            if (cVar2 != null && cVar2.k() != 0) {
                                if (eVar.a("vtid")) {
                                    eVar.a("vtid", eVar.b("vtid") + com.amazon.a.a.o.b.f.f4369a + cVar2.k());
                                } else {
                                    eVar.a("vtid", Integer.valueOf(cVar2.k()));
                                }
                            }
                            if (campaignEx.getCreativeId() == 0) {
                                str2 = str6;
                            } else if (eVar.a("crid")) {
                                str2 = str6;
                                eVar.a("crid", eVar.b("crid") + com.amazon.a.a.o.b.f.f4369a + campaignEx.getCreativeId());
                            } else {
                                str2 = str6;
                                eVar.a("crid", Long.valueOf(campaignEx.getCreativeId()));
                            }
                            if (campaignEx.getVidCrtvId() != 0) {
                                if (eVar.a("video_crid")) {
                                    eVar.a("video_crid", eVar.b("video_crid") + com.amazon.a.a.o.b.f.f4369a + campaignEx.getVidCrtvId());
                                } else {
                                    eVar.a("video_crid", Long.valueOf(campaignEx.getVidCrtvId()));
                                }
                            }
                            if (campaignEx.getEcCrtvId() != 0) {
                                if (eVar.a("endcard_crid")) {
                                    eVar.a("endcard_crid", eVar.b("endcard_crid") + com.amazon.a.a.o.b.f.f4369a + campaignEx.getEcCrtvId());
                                } else {
                                    eVar.a("endcard_crid", Long.valueOf(campaignEx.getEcCrtvId()));
                                }
                            }
                            if (campaignEx.getEcTemplateId() != 0) {
                                if (eVar.a(str7)) {
                                    eVar.a(str7, eVar.b(str7) + com.amazon.a.a.o.b.f.f4369a + campaignEx.getEcTemplateId());
                                } else {
                                    eVar.a(str7, Long.valueOf(campaignEx.getEcTemplateId()));
                                }
                            }
                            eVar.a("bid_tk", campaignEx.getBidToken());
                            if (!TextUtils.isEmpty(campaignEx.getMof_template_url())) {
                                if (v0.i(campaignEx.getMof_template_url())) {
                                    eVar.a("sdyv", "1");
                                } else {
                                    eVar.a("sdyv", "2");
                                }
                            }
                            if (campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty(campaignEx.getRewardTemplateMode().j())) {
                                str3 = str7;
                            } else if (!v0.i(campaignEx.getRewardTemplateMode().j())) {
                                str3 = str7;
                                if (eVar.a("vdyv")) {
                                    eVar.a("vdyv", eVar.b("vdyv") + ",2");
                                } else {
                                    eVar.a("vdyv", "2");
                                }
                            } else if (eVar.a("vdyv")) {
                                str3 = str7;
                                eVar.a("vdyv", eVar.b("vdyv") + ",1");
                            } else {
                                str3 = str7;
                                eVar.a("vdyv", "1");
                            }
                            if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
                                if (v0.i(campaignEx.getendcard_url())) {
                                    if (eVar.a("edyv")) {
                                        eVar.a("edyv", eVar.b("edyv") + ",1");
                                    } else {
                                        eVar.a("edyv", "1");
                                    }
                                } else if (eVar.a("edyv")) {
                                    eVar.a("edyv", eVar.b("edyv") + ",2");
                                } else {
                                    eVar.a("edyv", "2");
                                }
                            }
                            if (!TextUtils.isEmpty(campaignEx.getExt_data())) {
                                JSONObject jSONObject = new JSONObject(campaignEx.getExt_data());
                                if (eVar.a("dspid")) {
                                    eVar.a("dspid", eVar.b("dspid") + com.amazon.a.a.o.b.f.f4369a + jSONObject.optString("par_dspid"));
                                } else {
                                    eVar.a("dspid", jSONObject.optString("par_dspid"));
                                }
                            }
                            if (campaignEx.getPlayable_ads_without_video() == 2) {
                                if (eVar.a("only_ec")) {
                                    eVar.a("only_ec", eVar.b("only_ec") + ",2");
                                } else {
                                    eVar.a("only_ec", "2");
                                }
                            } else if (eVar.a("only_ec")) {
                                eVar.a("only_ec", eVar.b("only_ec") + ",1");
                            } else {
                                eVar.a("only_ec", "1");
                            }
                            eVar.a(CampaignEx.JSON_KEY_HB, campaignEx.isBidCampaign() ? "1" : "0");
                            eVar.a(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, Integer.valueOf(campaignEx.getAdSpaceT()));
                            if (eVar.a("cid")) {
                                eVar.a("cid", eVar.b("cid") + com.amazon.a.a.o.b.f.f4369a + campaignEx.getId());
                            } else {
                                eVar.a("cid", campaignEx.getId());
                            }
                            String str10 = str2;
                            if (eVar.a(str10)) {
                                eVar.a(str10, eVar.b(str10) + com.amazon.a.a.o.b.f.f4369a + campaignEx.getRequestIdNotice());
                            } else {
                                eVar.a(str10, campaignEx.getRequestIdNotice());
                            }
                            HashMap<String, String> map = com.mbridge.msdk.foundation.controller.a.r;
                            if (map != null) {
                                String str11 = map.get(campaignEx.getCampaignUnitId());
                                if (!TextUtils.isEmpty(str11)) {
                                    eVar.a("u_stid", str11);
                                }
                            }
                            if (!TextUtils.isEmpty(campaignEx.getCampaignUnitId())) {
                                eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, campaignEx.getCampaignUnitId());
                            }
                            if (campaignEx.getAdType() != 0) {
                                eVar.a("adtp", Integer.valueOf(campaignEx.getAdType()));
                            }
                            eVar.a(CampaignEx.JSON_KEY_HB, Integer.valueOf(campaignEx.isBidCampaign() ? 1 : 0));
                            eVar.a(CampaignEx.URL_KEY_EXP_IDS, campaignEx.getExpIds());
                            if ("2000047".contains(str5)) {
                                if (campaignEx.getTyped() != -1) {
                                    eVar.a("type_d", Integer.valueOf(campaignEx.getTyped()));
                                }
                                if (!TextUtils.isEmpty(campaignEx.getReasond())) {
                                    eVar.a("reason_d", campaignEx.getReasond());
                                }
                            }
                            if ("2000048".contains(str5)) {
                                if (campaignEx.getTyped() != -1) {
                                    eVar.a("type", Integer.valueOf(campaignEx.getTyped()));
                                }
                                if (!TextUtils.isEmpty(campaignEx.getReasond())) {
                                    eVar.a("reason", campaignEx.getReasond());
                                }
                                eVar.a(CampaignEx.JSON_KEY_RETARGET_TYPE, Integer.valueOf(campaignEx.getRtinsType()));
                            }
                            if (campaignEx.getAdType() == 94 || campaignEx.getAdType() == 287) {
                                if (Arrays.asList(b.j).contains(str5)) {
                                    eVar.a(CampaignEx.KEY_SHOW_INDEX, Integer.valueOf(campaignEx.getShowIndex()));
                                    eVar.a("trigger_show_type", Integer.valueOf(campaignEx.getShowType()));
                                    if (Arrays.asList(b.l).contains(str5)) {
                                        eVar.a("temp_display_type", Integer.valueOf(campaignEx.isTemplateRenderSucc() ? a.e : a.f));
                                    }
                                    if (str5.equals("2000147")) {
                                        eVar.a("temp_display_type", Integer.valueOf(campaignEx.isECTemplateRenderSucc() ? a.e : a.f));
                                    }
                                }
                                if (TextUtils.equals(str5, "2000130")) {
                                    String strJ = campaignEx.getRewardTemplateMode() != null ? campaignEx.getRewardTemplateMode().j() : "";
                                    String str12 = campaignEx.getendcard_url();
                                    str4 = str10;
                                    eVar.a("ec_full_screen_click", Integer.valueOf((TextUtils.isEmpty(str12) || !str12.contains("alecfc=1")) ? a.h : a.g));
                                    eVar.a("temp_full_screen_click", Integer.valueOf((TextUtils.isEmpty(strJ) || !strJ.contains("alecfc=1")) ? a.h : a.g));
                                    int i2 = campaignEx.getPlayable_ads_without_video() == 2 ? i : 0;
                                    com.mbridge.msdk.videocommon.setting.c cVarC = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.n().b(), cVar.B());
                                    eVar.a("video_skip_result", Integer.valueOf(cVarC == null ? 2 : cVarC.E()));
                                    if (i2 != 0) {
                                        eVar.a(CampaignEx.VIDEO_END_TYPE, 2);
                                    } else {
                                        eVar.a(CampaignEx.VIDEO_END_TYPE, Integer.valueOf(campaignEx.getVideo_end_type()));
                                    }
                                } else {
                                    str4 = str10;
                                }
                                if (Arrays.asList(b.k).contains(str5)) {
                                    int clickTempSource = campaignEx.getClickTempSource();
                                    if (clickTempSource == i) {
                                        if (campaignEx.getRewardTemplateMode().j().contains("alecfc=1")) {
                                            eVar.a("full_screen_click", Integer.valueOf(a.g));
                                        } else {
                                            eVar.a("full_screen_click", Integer.valueOf(a.h));
                                        }
                                        eVar.a("temp_display_type", Integer.valueOf(campaignEx.isTemplateRenderSucc() ? a.e : a.f));
                                    } else if (clickTempSource == 2) {
                                        String str13 = campaignEx.getendcard_url();
                                        if ((campaignEx.getMof_tplid() != 501 || TextUtils.isEmpty(campaignEx.getMof_template_url())) ? !TextUtils.isEmpty(str13) ? str13.contains("alecfc=1") : false : campaignEx.getMof_template_url().contains("alecfc=1")) {
                                            eVar.a("full_screen_click", Integer.valueOf(a.g));
                                        } else {
                                            eVar.a("full_screen_click", Integer.valueOf(a.h));
                                        }
                                        eVar.a("temp_display_type", Integer.valueOf(campaignEx.isECTemplateRenderSucc() ? a.e : a.f));
                                    }
                                    eVar.a(CampaignEx.KEY_CLICK_TEMP_SOURCE, Integer.valueOf(campaignEx.getClickTempSource()));
                                    eVar.a("trigger_click_type", Integer.valueOf(campaignEx.getClickType()));
                                    eVar.a(CampaignEx.KEY_TRIGGER_CLICK_SOURCE, Integer.valueOf(campaignEx.getTriggerClickSource()));
                                }
                                str5 = str;
                                str6 = str4;
                            } else {
                                str6 = str10;
                            }
                            str7 = str3;
                        }
                    }
                } else {
                    if (Arrays.asList(b.f).contains(str5)) {
                        try {
                            if ("m_download_start".equals(str5) || "m_download_end".equals(str5)) {
                                arrayList = a(cVar, str5);
                            } else {
                                List<CampaignEx> listO2 = cVar.o() != null ? cVar.o() : cVar.m();
                                if (listO2 != null && listO2.size() > 0) {
                                    arrayList.addAll(listO2);
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            if (MBridgeConstans.DEBUG) {
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                    }
                }
            }
        } catch (Exception e3) {
            e = e3;
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return eVar.a();
    }

    private Map<String, String> d(String str, c cVar) {
        return (cVar == null || TextUtils.isEmpty(str)) ? new HashMap() : cVar.c(str);
    }

    private Map<String, String> e(String str, c cVar) {
        e eVar = new e();
        try {
            if (str.equals("2000125")) {
                eVar.a(TypedValues.TransitionType.S_DURATION, Long.valueOf(cVar.b("2000123")));
            } else if (str.equals("2000126")) {
                eVar.a(TypedValues.TransitionType.S_DURATION, Long.valueOf(cVar.b("2000125")));
            } else if (str.equals("2000127")) {
                eVar.a(TypedValues.TransitionType.S_DURATION, Long.valueOf(cVar.b("2000123")));
            } else if (str.equals("2000154")) {
                eVar.a(TypedValues.TransitionType.S_DURATION, Long.valueOf(cVar.b("2000126")));
            } else if (str.equals("2000047") || str.equals("2000048")) {
                eVar.a(TypedValues.TransitionType.S_DURATION, Long.valueOf(cVar.b("2000123")));
            } else if (str.equals("2000155")) {
                eVar.a(TypedValues.TransitionType.S_DURATION, Long.valueOf(cVar.b("2000154")));
            } else if (str.equals("2000146")) {
                eVar.a(TypedValues.TransitionType.S_DURATION, Long.valueOf(cVar.b("2000130")));
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return eVar.a();
    }

    public void a(String str, m mVar, c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        Map<String, String> mapE;
        HashMap map = new HashMap();
        if (cVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            cVar.j(str);
            Map<String, String> mapC = c(str, cVar);
            if (mapC != null) {
                map.putAll(mapC);
            }
            Map<String, String> mapA = a(str, cVar.B(), mVar);
            if (mapA != null) {
                map.putAll(mapA);
            }
            if (Arrays.asList(b.d).contains(str) && (mapE = e(str, cVar)) != null) {
                map.putAll(mapE);
            }
            Map<String, String> mapA2 = a(str, cVar);
            if (mapA2 != null) {
                map.putAll(mapA2);
            }
            Map<String, String> mapB = b(str, cVar);
            if (mapB != null) {
                map.putAll(mapB);
            }
            if (!map.containsKey("lrid") || TextUtils.isEmpty(map.get("lrid"))) {
                map.put("lrid", cVar.t());
            }
            if (map.containsKey("lrid")) {
                String str2 = map.get("lrid");
                if (!TextUtils.isEmpty(str2) && str2.contains("label_second")) {
                    map.put("lrid", str2.replace("label_second", ""));
                }
            }
            if (map.containsKey("n_lrid")) {
                String str3 = map.get("n_lrid");
                if (!TextUtils.isEmpty(str3) && str3.contains("label_second")) {
                    map.put("n_lrid", str3.replace("n_lrid", ""));
                }
            }
            Map<String, String> mapD = d(str, cVar);
            if (mapD != null) {
                map.putAll(mapD);
            }
            String str4 = "1";
            if (cVar.j() == null || !cVar.j().equals("1") || !Arrays.asList(b.b).contains(str) || cVar.g() == 296) {
                if (Arrays.asList(b.m).contains(str)) {
                    map.put("use_local_dns", i.b().e() ? "1" : "0");
                    if (!i.b().d()) {
                        str4 = "0";
                    }
                    map.put("local_dns_available", str4);
                }
                com.mbridge.msdk.tracker.e eVarA = a(str, map);
                if (mVar != null && eVarA != null) {
                    mVar.d(eVarA);
                }
                if (aVar != null) {
                    aVar.a();
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public void b(String str, m mVar, c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        if (cVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            cVar.j(str);
            Map<String, String> mapA = a(str, cVar.B(), mVar);
            if (mapA != null) {
                map.putAll(mapA);
            }
            Map<String, String> mapA2 = a(str, cVar);
            if (mapA2 != null) {
                map.putAll(mapA2);
            }
            Map<String, String> mapB = b(str, cVar);
            if (mapB != null) {
                map.putAll(mapB);
            }
            Map<String, String> mapD = d(str, cVar);
            if (mapD != null) {
                map.putAll(mapD);
            }
            com.mbridge.msdk.tracker.e eVarA = a(str, map);
            if (mVar != null && eVarA != null) {
                mVar.d(eVarA);
            }
            if (aVar != null) {
                aVar.a();
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public Map<String, String> b(String str, c cVar) {
        return cVar != null ? cVar.a(cVar.t() + str) : new HashMap();
    }

    private com.mbridge.msdk.tracker.e a(String str, Map<String, String> map) {
        if (map == null || TextUtils.isEmpty(str)) {
            return null;
        }
        com.mbridge.msdk.tracker.e eVar = new com.mbridge.msdk.tracker.e(str);
        try {
            JSONObject jSONObject = new JSONObject(map);
            Boolean boolA = com.mbridge.msdk.foundation.same.b.b().a();
            if (boolA != null) {
                jSONObject.put("r_v_r", boolA.booleanValue() ? 1 : 0);
            }
            eVar.a(jSONObject);
            eVar.b(0);
            eVar.a(0);
            return eVar;
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            return eVar;
        }
    }

    private Map<String, String> a(String str, String str2, m mVar) {
        e eVar = new e();
        try {
            g gVarF = com.mbridge.msdk.setting.i.b().f(com.mbridge.msdk.foundation.controller.c.n().b());
            if (gVarF == null) {
                gVarF = com.mbridge.msdk.setting.i.b().a();
            }
            if (!TextUtils.isEmpty(gVarF.q0())) {
                eVar.a("as_rid", gVarF.q0());
            }
            String strL = gVarF.L();
            JSONArray jSONArrayK = gVarF.K();
            if (jSONArrayK != null) {
                int i = 0;
                while (true) {
                    if (i >= jSONArrayK.length()) {
                        break;
                    }
                    if (str.equals(jSONArrayK.getString(i))) {
                        strL = "1.0";
                        break;
                    }
                    i++;
                }
            }
            if (!TextUtils.isEmpty(strL)) {
                eVar.a("log_rate", strL);
            } else {
                eVar.a("log_rate", -1);
            }
            if (!TextUtils.isEmpty(str2)) {
                com.mbridge.msdk.setting.m mVarD = com.mbridge.msdk.setting.i.b().d(com.mbridge.msdk.foundation.controller.c.n().b(), str2);
                if (mVarD != null && !TextUtils.isEmpty(mVarD.I())) {
                    eVar.a("us_rid", mVarD.I());
                }
                if (mVarD != null && !TextUtils.isEmpty(mVarD.a())) {
                    eVar.a("u_stid", mVarD.a());
                }
                e eVarC = d.b().c(str2);
                if (eVarC != null) {
                    if (mVar != null && mVar.c() != null) {
                        try {
                            mVar.c().put("r_stid", eVarC.b("r_stid"));
                            eVarC.c("r_stid");
                        } catch (JSONException unused) {
                        }
                    }
                    eVar.a(eVarC);
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return eVar.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056 A[Catch: Exception -> 0x009a, TryCatch #0 {Exception -> 0x009a, blocks: (B:4:0x0007, B:6:0x0022, B:8:0x0028, B:10:0x0038, B:22:0x0056, B:24:0x005c, B:27:0x0067, B:29:0x006d, B:25:0x0061, B:30:0x0071, B:32:0x0077, B:33:0x007f, B:35:0x0085, B:38:0x0090, B:40:0x0096, B:36:0x008a, B:11:0x003f, B:13:0x0043, B:16:0x004b, B:18:0x004f), top: B:47:0x0007, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071 A[Catch: Exception -> 0x009a, TryCatch #0 {Exception -> 0x009a, blocks: (B:4:0x0007, B:6:0x0022, B:8:0x0028, B:10:0x0038, B:22:0x0056, B:24:0x005c, B:27:0x0067, B:29:0x006d, B:25:0x0061, B:30:0x0071, B:32:0x0077, B:33:0x007f, B:35:0x0085, B:38:0x0090, B:40:0x0096, B:36:0x008a, B:11:0x003f, B:13:0x0043, B:16:0x004b, B:18:0x004f), top: B:47:0x0007, inners: #1 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004d -> B:19:0x0052). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x004f -> B:19:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<CampaignEx> a(c cVar, String str) {
        int iIntValue;
        ArrayList arrayList = new ArrayList();
        if (cVar != null) {
            try {
                String str2 = cVar.t() + str;
                Map<String, Map<String, String>> mapW = cVar.w();
                if (mapW == null || !mapW.containsKey(str2)) {
                    iIntValue = -1;
                    if (iIntValue != 1) {
                        List<CampaignEx> listO = cVar.o() != null ? cVar.o() : cVar.m();
                        if (listO != null && listO.size() > 0) {
                            arrayList.addAll(listO);
                        }
                    } else if (cVar.n() != null) {
                        arrayList.add(cVar.n());
                    } else {
                        List<CampaignEx> listO2 = cVar.o() != null ? cVar.o() : cVar.m();
                        if (listO2 != null && listO2.size() > 0) {
                            arrayList.addAll(listO2);
                        }
                    }
                } else {
                    try {
                        Object obj = mapW.get(str2).get("resource_type");
                        if (obj instanceof String) {
                            iIntValue = Integer.parseInt((String) obj);
                        } else if (obj instanceof Integer) {
                            iIntValue = ((Integer) obj).intValue();
                        }
                    } catch (NumberFormatException e) {
                        if (MBridgeConstans.DEBUG) {
                            e.printStackTrace();
                        }
                    }
                    if (iIntValue != 1) {
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    public Map<String, String> a(String str, c cVar) {
        HashMap map = new HashMap();
        try {
            if (Arrays.asList(b.e).contains(str)) {
                String strJ = "";
                if (cVar != null) {
                    strJ = cVar.j();
                }
                map.put("auto_load", strJ);
            }
            if (cVar != null) {
                Map<String, Map<String, String>> mapW = cVar.w();
                String str2 = cVar.t() + str;
                if (mapW.containsKey(str2) && mapW.get(str2) != null) {
                    map.putAll(mapW.get(str2));
                }
                try {
                    Map<String, Map<String, String>> mapV = cVar.v();
                    String str3 = cVar.t() + "_" + cVar.q() + "_" + str;
                    if (mapV.containsKey(str3) && mapV.get(str3) != null) {
                        map.putAll(mapV.get(str3));
                        return map;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return map;
    }
}

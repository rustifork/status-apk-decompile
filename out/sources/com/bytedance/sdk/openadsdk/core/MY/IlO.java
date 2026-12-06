package com.bytedance.sdk.openadsdk.core.MY;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.openadsdk.core.MY.EO;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.lEW.lEW;
import com.bytedance.sdk.openadsdk.core.lEW.xF;
import com.bytedance.sdk.openadsdk.core.lMM;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.bytedance.sdk.openadsdk.utils.zPa;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends MY {
    private int DM;
    private boolean EO;
    private boolean IlO;
    private boolean MY;
    private WeakReference<InterfaceC0272IlO> YA;
    private boolean mmj;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.MY.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0272IlO {
        long getVideoProgress();
    }

    public boolean EO() {
        return false;
    }

    public boolean MY() {
        return false;
    }

    public IlO(Context context, oeT oet, String str, int i) {
        super(context, oet, str, i);
        this.IlO = true;
        this.MY = false;
        this.EO = false;
        this.mmj = false;
    }

    public void IlO(boolean z) {
        this.IlO = z;
    }

    public void MY(boolean z) {
        this.MY = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ec  */
    @Override // com.bytedance.sdk.openadsdk.core.MY.MY, com.bytedance.sdk.openadsdk.core.MY.EO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void IlO(View view, float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, boolean z) {
        JSONObject jSONObject;
        boolean z2;
        int i;
        JSONObject jSONObject2;
        View view2;
        Activity activityIlO;
        Context context;
        boolean z3;
        String str;
        if (!IlO(view, 2, f, f2, f3, f4, sparseArray, z)) {
            this.vCE.Cc(true);
            this.vCE.Ei();
            if (!this.vCE.EV()) {
                this.vCE.IlO(true);
            }
            if (oeT.Cc(this.vCE)) {
                com.bytedance.sdk.openadsdk.tV.EO.MY(this.vCE, this.Bc, this.vCE.VC());
            }
            if (this.bWL != null) {
                if (this.f5387cl == null) {
                    this.f5387cl = new HashMap();
                }
                this.f5387cl.put(TypedValues.TransitionType.S_DURATION, Long.valueOf(this.bWL.Cc()));
            }
            int iIK = this.vCE.IK();
            this.vCE.zLG(0);
            if (this.zPa != null) {
                this.zPa.IlO(iIK > 0 ? iIK : 0);
            }
            if (this.f5387cl != null) {
                this.f5387cl.remove("dsp_click_type");
                this.f5387cl.remove("click_probability_jump");
                this.f5387cl.remove("auto_click");
            }
            if (iIK > 0) {
                if (this.f5387cl == null) {
                    this.f5387cl = new HashMap();
                }
                if (this.vCE.xJ() && iIK < 11) {
                    this.f5387cl.put("dsp_click_type", Integer.valueOf(iIK));
                }
                if (iIK >= 11 && this.vCE.lQ() == 0) {
                    this.f5387cl.put("click_probability_jump", Integer.valueOf(com.bytedance.sdk.openadsdk.core.model.Bc.IlO(iIK)));
                }
            }
            if (this.vCE.xJ()) {
                if (view != null) {
                    Object tag = view.getTag(570425345);
                    if (tag instanceof String) {
                        str = (String) tag;
                    } else {
                        str = "VAST_ACTION_BUTTON";
                    }
                    this.vCE.QfH().Cc(str);
                    if (!TextUtils.isEmpty(str)) {
                        IlO(str);
                    }
                    WeakReference<InterfaceC0272IlO> weakReference = this.YA;
                    long videoProgress = (weakReference == null || weakReference.get() == null) ? 0L : this.YA.get().getVideoProgress();
                    if ("VAST_ICON".equals(str)) {
                        if (this.vCE.QfH().MY() != null) {
                            this.vCE.QfH().MY().IlO(videoProgress);
                        }
                    } else if ("VAST_END_CARD".equals(str)) {
                        if (this.vCE.QfH().EO() != null) {
                            this.vCE.QfH().EO().IlO(videoProgress);
                        }
                    } else {
                        this.vCE.QfH().IlO().Bc(videoProgress);
                    }
                }
            }
            if (NV() && tV(view) && !this.EO) {
                super.IlO(view, f, f2, f3, f4, sparseArray, z);
                return;
            }
            if (this.tV == null) {
                this.tV = cl.IlO();
            }
            if (this.tV != null && IlO(view, z)) {
                JSONObject jSONObjectIlO = xF.IlO(view);
                if (this.Cc != null) {
                    i = this.Cc.rp;
                    jSONObject = this.Cc.hp;
                    jSONObject2 = this.Cc.f5397cl;
                    z2 = this.Cc.cL;
                } else {
                    jSONObject = jSONObjectIlO;
                    z2 = false;
                    i = -1;
                    jSONObject2 = null;
                }
                this.EV = IlO(f, f2, f3, f4, sparseArray, this.pP, this.tl, this.DmF == null ? tV() : this.DmF.get(), this.NV == null ? Cc() : this.NV.get(), vCE(), BS.Bc(this.tV), BS.DmF(this.tV), BS.lEW(this.tV), i, jSONObject, jSONObject2);
                if (z2) {
                    com.bytedance.sdk.openadsdk.tV.EO.IlO(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.vCE, this.EV, this.Bc, true, this.f5387cl, z ? 1 : 2);
                    return;
                }
                int iJz = this.vCE.Jz();
                if (iJz == 2 || iJz == 3) {
                    if (iJz == 3) {
                        String strPFe = this.vCE.pFe();
                        if (!TextUtils.isEmpty(strPFe) && strPFe.contains("play.google.com/store")) {
                            if (com.bytedance.sdk.openadsdk.es.IlO.IlO.tV.IlO(this.tV, strPFe, strPFe.substring(strPFe.indexOf("?id=") + 4), this.Bc, this.vCE)) {
                                if (this.IlO) {
                                    com.bytedance.sdk.openadsdk.tV.EO.IlO(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.vCE, this.EV, this.Bc, true, this.f5387cl, z ? 1 : 2);
                                }
                                view2 = view;
                            }
                        }
                    }
                    if (this.hp != null || this.MY) {
                        com.bytedance.sdk.openadsdk.tV.EO.IlO("click_button", this.vCE, this.EV, this.Bc, true, this.f5387cl, z ? 1 : 2);
                    }
                    if (view != null) {
                        try {
                            if (view.getId() != 520093726) {
                                view2 = view;
                                try {
                                    if (!(view2 instanceof com.bytedance.sdk.openadsdk.core.rp.MY.vCE)) {
                                    }
                                } catch (Exception unused) {
                                }
                            } else {
                                view2 = view;
                            }
                            lMM.IlO(true);
                        } catch (Exception unused2) {
                            view2 = view;
                        }
                        activityIlO = view2 != null ? com.bytedance.sdk.component.utils.MY.IlO(view2) : null;
                        context = activityIlO != null ? this.tV : activityIlO;
                        if (es.EO(this.vCE) || !this.mmj) {
                            boolean zIlO = lMM.IlO(context, this.vCE, this.lEW, this.hp, this.cL, this.Bc, this.zPa, true, iIK);
                            lMM.IlO(false);
                            z3 = zIlO;
                        } else {
                            z3 = false;
                        }
                        if (this.IlO) {
                            com.bytedance.sdk.openadsdk.tV.EO.IlO(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.vCE, this.EV, this.Bc, z3, this.f5387cl, z ? 1 : 2);
                        }
                    } else {
                        view2 = view;
                    }
                    Boolean bool = (Boolean) view2.getTag(520093762);
                    if (bool.booleanValue()) {
                        lMM.IlO(true);
                    }
                    if (view2 != null) {
                    }
                    if (activityIlO != null) {
                    }
                    if (es.EO(this.vCE)) {
                        boolean zIlO2 = lMM.IlO(context, this.vCE, this.lEW, this.hp, this.cL, this.Bc, this.zPa, true, iIK);
                        lMM.IlO(false);
                        z3 = zIlO2;
                        if (this.IlO) {
                        }
                    }
                } else {
                    if (iJz != 4) {
                        if (iJz == 5) {
                            String strMY = MY(this.Bc);
                            if (!TextUtils.isEmpty(strMY)) {
                                com.bytedance.sdk.openadsdk.tV.EO.IlO("click_call", this.vCE, this.EV, strMY, true, this.f5387cl, z ? 1 : 2);
                            }
                            com.bytedance.sdk.openadsdk.tV.EO.IlO(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.vCE, this.EV, this.Bc, zLG.MY(view.getContext(), this.vCE.qz()), this.f5387cl, z ? 1 : 2);
                        } else if (iJz != 8) {
                            view2 = view;
                            iJz = -1;
                        }
                    } else if (OOq.MY(this.vCE) && (this.hp != null || this.cL != null)) {
                        activityIlO = view != null ? com.bytedance.sdk.component.utils.MY.IlO(view) : null;
                        boolean zIlO3 = lMM.IlO(activityIlO == null ? this.tV : activityIlO, this.vCE, this.lEW, this.hp, this.cL, this.Bc, this.zPa, true, iIK);
                        if (this.IlO) {
                            com.bytedance.sdk.openadsdk.tV.EO.IlO(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.vCE, this.EV, this.Bc, zIlO3, this.f5387cl, z ? 1 : 2);
                        }
                    } else if (this.zPa != null) {
                        this.zPa.tV();
                        Map<String, Object> map = this.f5387cl;
                        if (this.vCE.EV() && !this.vCE.NV()) {
                            map.put("auto_click", Boolean.TRUE);
                            this.vCE.MY(false);
                        }
                        if (this.IlO) {
                            com.bytedance.sdk.openadsdk.tV.EO.IlO(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.vCE, this.EV, this.Bc, true, map, z ? 1 : 2);
                        }
                    }
                    view2 = view;
                }
                if (this.rp != null) {
                    this.rp.IlO(view2, iJz);
                }
            }
        }
    }

    protected boolean IlO() {
        if (this.vCE == null) {
            return true;
        }
        int iMY = cl.tV().MY(this.vCE.hFV());
        int iEO = com.bytedance.sdk.component.utils.xF.EO(cl.IlO());
        if (iMY == 1) {
            return zLG.tV(iEO);
        }
        if (iMY == 2) {
            return zLG.Cc(iEO) || zLG.tV(iEO) || zLG.vCE(iEO);
        }
        if (iMY != 3) {
            return iMY != 5 || zLG.tV(iEO) || zLG.vCE(iEO);
        }
        return false;
    }

    private boolean lEW() {
        return oeT.Cc(this.vCE) && this.vCE.lMM() == 1;
    }

    private boolean tV(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof com.bytedance.sdk.openadsdk.core.rp.MY.vCE) || view.getId() == zPa.aP || view.getId() == zPa.ssS || view.getId() == zPa.gQ || view.getId() == zPa.HSR || view.getId() == zPa.AK || view.getId() == 520093726 || view.getId() == zPa.xJ) {
            return true;
        }
        if (view instanceof ViewGroup) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    break;
                }
                if (tV(viewGroup.getChildAt(i))) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    private boolean DmF() {
        return this instanceof lEW;
    }

    private boolean NV() {
        if (this.vCE == null || DmF()) {
            return false;
        }
        if (this.vCE.uI() != 5 && this.vCE.uI() != 15) {
            return false;
        }
        if (this.DM == 0) {
            this.DM = this.vCE.OyN();
        }
        MY();
        IlO();
        EO();
        if (this.DM == 5 && lEW() && IlO() && !MY() && !EO()) {
            return false;
        }
        int i = this.DM;
        return i == 1 || i == 2 || i == 5;
    }

    private String MY(String str) {
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return "banner_call";
            case "open_ad":
                return "open_ad";
            case "embeded_ad":
                return "feed_call";
            case "interaction":
                return "interaction_call";
            case "slide_banner_ad":
                return "banner_call";
            default:
                return "";
        }
    }

    public void EO(boolean z) {
        this.EO = z;
    }

    public void IlO(InterfaceC0272IlO interfaceC0272IlO) {
        this.YA = new WeakReference<>(interfaceC0272IlO);
    }

    public void tV(boolean z) {
        this.mmj = z;
    }
}

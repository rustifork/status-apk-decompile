package com.bytedance.sdk.openadsdk.core.MY;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.DmF;
import com.bytedance.sdk.openadsdk.core.MY.EO;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.lMM;
import com.bytedance.sdk.openadsdk.core.model.NV;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.bWL;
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
public class MY extends EO {
    private static int YA = Integer.MIN_VALUE;
    protected final String Bc;
    public bWL Cc;
    protected WeakReference<View> DmF;
    private boolean EO;
    protected NV EV;
    private String IlO;
    private WeakReference<Activity> MY;
    protected WeakReference<View> NV;
    protected com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO bWL;
    protected com.bytedance.sdk.openadsdk.core.EO.IlO cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    protected Map<String, Object> f5387cl;
    protected boolean ea;
    protected com.bytedance.sdk.openadsdk.core.lEW.MY es;
    protected PAGNativeAd hp;
    protected final int lEW;
    protected IlO rp;
    protected Context tV;
    protected final oeT vCE;
    protected int xF;
    protected com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE zPa;

    public interface IlO {
        void IlO(View view, int i);
    }

    public boolean IlO(NV nv, Map<String, Object> map) {
        return false;
    }

    public void IlO(com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE vce) {
        this.zPa = vce;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.lEW.MY my) {
        this.es = my;
    }

    public void IlO(PAGNativeAd pAGNativeAd) {
        this.hp = pAGNativeAd;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.EO.IlO ilO) {
        this.cL = ilO;
    }

    public void Cc(boolean z) {
        this.ea = z;
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo) {
        this.bWL = eo;
    }

    public MY(Context context, oeT oet, String str, int i) {
        this.ea = false;
        this.xF = 0;
        this.EO = false;
        this.tV = context;
        this.vCE = oet;
        this.Bc = str;
        this.lEW = i;
    }

    public MY(Context context, oeT oet, String str, int i, boolean z) {
        this(context, oet, str, i);
        this.EO = z;
    }

    public void IlO(IlO ilO) {
        this.rp = ilO;
    }

    public void IlO(Activity activity) {
        if (activity == null) {
            return;
        }
        this.MY = new WeakReference<>(activity);
    }

    public void IlO(View view) {
        if (view == null) {
            return;
        }
        this.DmF = new WeakReference<>(view);
    }

    public void MY(View view) {
        if (view == null) {
            return;
        }
        this.NV = new WeakReference<>(view);
    }

    public View tV() {
        WeakReference<Activity> weakReference = this.MY;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.MY.get().findViewById(R.id.content);
    }

    public View Cc() {
        WeakReference<Activity> weakReference = this.MY;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        View viewFindViewById = this.MY.get().findViewById(520093713);
        return viewFindViewById == null ? this.MY.get().findViewById(520093713) : viewFindViewById;
    }

    public void IlO(Map<String, Object> map) {
        Map<String, Object> map2 = this.f5387cl;
        if (map2 != null) {
            map2.putAll(map);
            map.putAll(this.f5387cl);
        }
        this.f5387cl = map;
    }

    public void IlO(int i) {
        this.oc = i;
    }

    public void MY(int i) {
        this.wPn = i;
    }

    public void EO(int i) {
        this.OOq = i;
    }

    public void tV(int i) {
        this.xF = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.MY.EO
    public void IlO(View view, float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, boolean z) {
        int i;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        oeT oet;
        if (this.tV == null) {
            this.tV = cl.IlO();
        }
        if ((this.EO || !IlO(view, 1, f, f2, f3, f4, sparseArray, z)) && this.tV != null) {
            bWL bwl = this.Cc;
            if (bwl != null) {
                i = bwl.rp;
                jSONObject = this.Cc.hp;
                jSONObject2 = this.Cc.f5397cl;
                z2 = this.Cc.cL;
            } else {
                i = -1;
                z2 = false;
                jSONObject = null;
                jSONObject2 = null;
            }
            long j = this.pP;
            long j2 = this.tl;
            WeakReference<View> weakReference = this.DmF;
            View view2 = weakReference == null ? null : weakReference.get();
            WeakReference<View> weakReference2 = this.NV;
            NV nvIlO = IlO(f, f2, f3, f4, sparseArray, j, j2, view2, weakReference2 == null ? null : weakReference2.get(), vCE(), BS.Bc(this.tV), BS.DmF(this.tV), BS.lEW(this.tV), i, jSONObject, jSONObject2);
            this.EV = nvIlO;
            if (IlO(nvIlO, this.f5387cl)) {
                return;
            }
            if (this.bWL != null) {
                if (this.f5387cl == null) {
                    this.f5387cl = new HashMap();
                }
                this.f5387cl.put(TypedValues.TransitionType.S_DURATION, Long.valueOf(this.bWL.Cc()));
            }
            if (this.EO || z2) {
                com.bytedance.sdk.openadsdk.tV.EO.IlO(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.vCE, this.EV, this.Bc, true, this.f5387cl, z ? 1 : 2);
                return;
            }
            IlO ilO = this.rp;
            if (ilO != null) {
                ilO.IlO(view, -1);
            }
            if (IlO(view, z)) {
                boolean zMY = OOq.MY(this.vCE);
                String strIlO = zMY ? this.Bc : zLG.IlO(this.lEW);
                if (view != null) {
                    try {
                        Boolean bool = (Boolean) view.getTag(520093762);
                        if (bool.booleanValue()) {
                            lMM.IlO(true);
                        }
                    } catch (Exception unused) {
                    }
                }
                Activity activityIlO = view != null ? com.bytedance.sdk.component.utils.MY.IlO(view) : null;
                boolean zIlO = lMM.IlO(activityIlO == null ? this.tV : activityIlO, this.vCE, this.lEW, this.hp, this.cL, strIlO, this.zPa, zMY, 0);
                lMM.IlO(false);
                if (zIlO || (oet = this.vCE) == null || oet.zTS() == null || this.vCE.zTS().EO() != 2) {
                    oeT oet2 = this.vCE;
                    if (oet2 != null && !zIlO && TextUtils.isEmpty(oet2.pFe()) && com.bytedance.sdk.openadsdk.tV.MY.IlO(this.Bc)) {
                        com.bytedance.sdk.openadsdk.es.IlO.IlO.Bc.IlO(this.tV, this.vCE, this.Bc).tV();
                    }
                    com.bytedance.sdk.openadsdk.tV.EO.IlO(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.vCE, this.EV, this.Bc, zIlO, this.f5387cl, z ? 1 : 2);
                }
            }
        }
    }

    public boolean IlO(View view, boolean z) {
        return IlO(view, this.vCE, z);
    }

    public static boolean IlO(View view, oeT oet, boolean z) {
        if (view != null && oet != null) {
            try {
                String strValueOf = String.valueOf(view.getTag(com.bytedance.sdk.component.adexpress.dynamic.IlO.xF));
                if (view.getTag(com.bytedance.sdk.component.adexpress.dynamic.IlO.xF) != null && !TextUtils.isEmpty(strValueOf)) {
                    if (CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(strValueOf)) {
                        return z;
                    }
                    return true;
                }
            } catch (Exception unused) {
            }
            if (EO(view)) {
                return oet.tl() != 1 || z;
            }
            if (oet.pP() == 1 && !z) {
                return false;
            }
        }
        return true;
    }

    protected NV IlO(float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, long j, long j2, View view, View view2, String str, float f5, int i, float f6, int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        return new NV.IlO().vCE(f).Cc(f2).tV(f3).EO(f4).MY(j).IlO(j2).MY(BS.IlO(view)).IlO(BS.IlO(view2)).EO(BS.EO(view)).tV(BS.EO(view2)).tV(this.OOq).Cc(this.wPn).vCE(this.oc).IlO(sparseArray).MY(DmF.MY().IlO() ? 1 : 2).IlO(str).IlO(f5).EO(i).MY(f6).IlO(i2).IlO(jSONObject).MY(jSONObject2).IlO();
    }

    protected boolean IlO(View view, int i, float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, boolean z) {
        if (this.es == null) {
            return false;
        }
        int[] iArrIlO = new int[2];
        int[] iArrEO = new int[2];
        WeakReference<View> weakReference = this.NV;
        if (weakReference != null) {
            iArrIlO = BS.IlO(weakReference.get());
            iArrEO = BS.EO(this.NV.get());
        }
        this.es.IlO(view, i, new bWL.IlO().tV(f).EO(f2).MY(f3).IlO(f4).MY(this.pP).IlO(this.tl).tV(iArrIlO[0]).Cc(iArrIlO[1]).vCE(iArrEO[0]).Bc(iArrEO[1]).IlO(sparseArray).IlO(z).IlO());
        return true;
    }

    public static boolean EO(View view) {
        return 520093705 == view.getId() || 520093707 == view.getId() || 520093703 == view.getId() || IlO(view.getContext()) == view.getId() || zPa.tf == view.getId() || zPa.DYs == view.getId();
    }

    private static int IlO(Context context) {
        if (YA == Integer.MIN_VALUE) {
            YA = pP.Cc(context, "btn_native_creative");
        }
        return YA;
    }

    public String vCE() {
        return this.IlO;
    }

    public void IlO(String str) {
        this.IlO = str;
    }
}

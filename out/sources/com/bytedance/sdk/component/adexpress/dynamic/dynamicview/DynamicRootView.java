package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class DynamicRootView extends FrameLayout implements com.bytedance.sdk.component.adexpress.dynamic.tV, com.bytedance.sdk.component.adexpress.theme.IlO {
    private String bgColor;
    private Map<Integer, String> bgMaterialCenterCalcColor;
    private Cc dynamicBaseWidget;
    private int logoUnionHeight;
    private Context mContext;
    private com.bytedance.sdk.component.adexpress.dynamic.vCE.IlO mDynamicClickListener;
    boolean mIsMute;
    private ThemeStatusBroadcastReceiver mReceiver;
    private com.bytedance.sdk.component.adexpress.MY.EV mRenderListener;
    private com.bytedance.sdk.component.adexpress.MY.hp mRenderRequest;
    private ViewGroup mTimeOut;
    private com.bytedance.sdk.component.adexpress.dynamic.MY muteListener;
    protected final com.bytedance.sdk.component.adexpress.MY.bWL renderResult;
    private int scoreCountWithIcon;
    private List<com.bytedance.sdk.component.adexpress.dynamic.EO> timeOutListener;
    private int timedown;
    private com.bytedance.sdk.component.adexpress.dynamic.Cc videoListener;
    public View videoView;

    public DynamicRootView(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.MY.hp hpVar, com.bytedance.sdk.component.adexpress.dynamic.vCE.IlO ilO) {
        super(context);
        this.mTimeOut = null;
        this.timedown = 0;
        this.timeOutListener = new ArrayList();
        this.logoUnionHeight = 0;
        this.scoreCountWithIcon = 0;
        this.mContext = context;
        com.bytedance.sdk.component.adexpress.MY.bWL bwl = new com.bytedance.sdk.component.adexpress.MY.bWL();
        this.renderResult = bwl;
        bwl.IlO(2);
        this.mDynamicClickListener = ilO;
        ilO.IlO(this);
        this.mReceiver = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.IlO(this);
        this.mIsMute = z;
        this.mRenderRequest = hpVar;
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setRenderListener(com.bytedance.sdk.component.adexpress.MY.EV ev) {
        this.mRenderListener = ev;
        this.mDynamicClickListener.IlO(ev);
    }

    public void render(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, int i) {
        this.dynamicBaseWidget = renderDynamicView(lew, this, i);
        this.renderResult.IlO(true);
        this.renderResult.IlO(this.dynamicBaseWidget.Cc);
        this.renderResult.MY(this.dynamicBaseWidget.vCE);
        this.renderResult.IlO(this.videoView);
        this.mRenderListener.IlO(this.renderResult);
    }

    public Cc renderDynamicView(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, ViewGroup viewGroup, int i) {
        if (lew == null) {
            return null;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> listEV = lew.EV();
        Cc ccIlO = com.bytedance.sdk.component.adexpress.dynamic.IlO.MY.IlO(this.mContext, this, lew);
        if (ccIlO instanceof dY) {
            callBackRenderFail(i == 3 ? 128 : 118, "unknow widget");
            return null;
        }
        checkCanOpenLandingPage(lew);
        ccIlO.EO();
        if (viewGroup != null) {
            viewGroup.addView(ccIlO);
            setClipChildren(viewGroup, lew);
        }
        if (listEV == null || listEV.size() <= 0) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it = listEV.iterator();
        while (it.hasNext()) {
            renderDynamicView(it.next(), ccIlO, i);
        }
        return ccIlO;
    }

    private void checkCanOpenLandingPage(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc;
        com.bytedance.sdk.component.adexpress.dynamic.tV.Cc ccNV = lew.NV();
        if (ccNV == null || (vceCc = ccNV.Cc()) == null) {
            return;
        }
        this.renderResult.MY(vceCc.KS());
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.bgMaterialCenterCalcColor;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> map) {
        this.bgMaterialCenterCalcColor = map;
    }

    private void setClipChildren(ViewGroup viewGroup, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = (ViewGroup) viewGroup.getParent()) == null || !lew.kBB()) {
            return;
        }
        viewGroup2.setClipChildren(false);
        viewGroup2.setClipToPadding(false);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
        if (viewGroup3 != null) {
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    public void updateRenderInfoForVideo(double d, double d2, double d3, double d4, float f) {
        this.renderResult.EO(d);
        this.renderResult.tV(d2);
        this.renderResult.Cc(d3);
        this.renderResult.vCE(d4);
        this.renderResult.IlO(f);
        this.renderResult.MY(f);
        this.renderResult.EO(f);
        this.renderResult.tV(f);
    }

    public void callBackRenderFail(int i, String str) {
        this.renderResult.IlO(false);
        this.renderResult.MY(i);
        this.renderResult.IlO(str);
        this.mRenderListener.IlO(this.renderResult);
    }

    public void setMuteListener(com.bytedance.sdk.component.adexpress.dynamic.MY my) {
        this.muteListener = my;
    }

    public void setDislikeView(View view) {
        this.mDynamicClickListener.MY(view);
    }

    public com.bytedance.sdk.component.adexpress.MY.EV getRenderListener() {
        return this.mRenderListener;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.vCE.IlO getDynamicClickListener() {
        return this.mDynamicClickListener;
    }

    private boolean checkSizeValid() {
        return this.dynamicBaseWidget.Cc > 0.0f && this.dynamicBaseWidget.vCE > 0.0f;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.IlO
    public void onThemeChanged(int i) {
        Cc cc = this.dynamicBaseWidget;
        if (cc == null) {
            return;
        }
        cc.IlO(i);
    }

    public void beginShowFromInvisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 0);
    }

    public void beginHideFromVisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 4);
    }

    public void beginShowFromInvisible(Cc cc, int i) {
        if (cc == null) {
            return;
        }
        if (cc.getBeginInvisibleAndShow()) {
            cc.setVisibility(i);
            if (cc.ea != null) {
                cc.ea.setVisibility(i);
            }
        }
        int childCount = cc.getChildCount();
        if (childCount <= 0) {
            return;
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            if (cc.getChildAt(i2) instanceof Cc) {
                beginShowFromInvisible((Cc) cc.getChildAt(i2), i);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.tV
    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        for (int i3 = 0; i3 < this.timeOutListener.size(); i3++) {
            if (this.timeOutListener.get(i3) != null) {
                this.timeOutListener.get(i3).IlO(charSequence, i == 1, i2, z);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.tV
    public void setSoundMute(boolean z) {
        com.bytedance.sdk.component.adexpress.dynamic.MY my = this.muteListener;
        if (my != null) {
            my.setSoundMute(z);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.tV
    public void setTimeUpdate(int i) {
        this.videoListener.setTimeUpdate(i);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.tV
    public void onvideoComplate() {
        try {
            this.videoListener.IlO();
        } catch (Exception unused) {
        }
    }

    public ViewGroup getTimeOut() {
        return this.mTimeOut;
    }

    public void setTimeOut(ViewGroup viewGroup) {
        this.mTimeOut = viewGroup;
    }

    public int getTimedown() {
        return this.timedown;
    }

    public void setTimedown(int i) {
        this.timedown = i;
    }

    public List<com.bytedance.sdk.component.adexpress.dynamic.EO> getTimeOutListener() {
        return this.timeOutListener;
    }

    public void setTimeOutListener(com.bytedance.sdk.component.adexpress.dynamic.EO eo) {
        this.timeOutListener.add(eo);
    }

    public void setVideoListener(com.bytedance.sdk.component.adexpress.dynamic.Cc cc) {
        this.videoListener = cc;
    }

    public int getScoreCountWithIcon() {
        return this.scoreCountWithIcon;
    }

    public void setScoreCountWithIcon(int i) {
        this.scoreCountWithIcon = i;
    }

    public int getLogoUnionHeight() {
        return this.logoUnionHeight;
    }

    public void setLogoUnionHeight(int i) {
        this.logoUnionHeight = i;
    }

    public com.bytedance.sdk.component.adexpress.MY.hp getRenderRequest() {
        return this.mRenderRequest;
    }
}

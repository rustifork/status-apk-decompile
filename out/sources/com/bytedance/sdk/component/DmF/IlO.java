package com.bytedance.sdk.component.DmF;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.DmF;
import com.bytedance.sdk.component.utils.dY;
import com.bytedance.sdk.component.utils.vSq;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends EO implements vSq.IlO {
    private volatile float Bc;
    private final int Cc;
    private final int EO;
    private long EV;
    private final int MY;
    private float cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private float f5349cl;
    private String es;
    private int hp;
    private volatile float lEW;
    private long rp;
    private final List<Integer> tV;
    private final Context vCE;
    private View.OnTouchListener xF;
    private boolean zPa;
    private float DmF = -1.0f;
    private float NV = -1.0f;
    private final Handler ea = new vSq(DmF.IlO().getLooper(), this);
    InterfaceC0230IlO IlO = new InterfaceC0230IlO() { // from class: com.bytedance.sdk.component.DmF.IlO.1
        @Override // com.bytedance.sdk.component.DmF.IlO.InterfaceC0230IlO
        public void IlO() {
            if (IlO.this.DmF == -1.0f && IlO.this.NV == -1.0f && IlO.this.rp == -1) {
                new Object[]{"first trigger triggerJump()", ", mTriggerX: ", Float.valueOf(IlO.this.DmF), ", mTriggerY: ", Float.valueOf(IlO.this.NV)};
                IlO ilO = IlO.this;
                ilO.DmF = ilO.Bc;
                IlO ilO2 = IlO.this;
                ilO2.NV = ilO2.lEW;
                IlO ilO3 = IlO.this;
                ilO3.rp = ilO3.EV;
                IlO.this.zPa = true;
            }
            new Object[]{"everytime trigger triggerJump()", ", mTriggerX: ", Float.valueOf(IlO.this.DmF), ", mTriggerY: ", Float.valueOf(IlO.this.NV)};
        }

        @Override // com.bytedance.sdk.component.DmF.IlO.InterfaceC0230IlO
        public void IlO(int i) {
            IlO.this.hp = i;
            IlO.this.MY();
        }
    };
    private int AXM = -1;
    private final List<Integer> bWL = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.sdk.component.DmF.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0230IlO {
        void IlO();

        void IlO(int i);
    }

    public IlO(Context context, int i, int i2, List<Integer> list, int i3) {
        this.vCE = context;
        if (i == -1) {
            this.MY = dY.IlO(context);
        } else {
            this.MY = dY.IlO(context, i);
        }
        this.EO = dY.IlO(context, i2);
        this.tV = list;
        this.Cc = i3;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        IlO ilO;
        int action = motionEvent.getAction();
        new Object[]{"action: ", Integer.valueOf(action), ", x: ", Float.valueOf(motionEvent.getX()), ",y: ", Float.valueOf(motionEvent.getY())};
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        this.EV = SystemClock.elapsedRealtime();
        this.Bc = x;
        this.lEW = y;
        if (action == 0) {
            ilO = this;
            ilO.f5349cl = x;
            ilO.cL = y;
            new Object[]{"ACTION_DOWN: ", "downX: ", Float.valueOf(x), "downY: ", Float.valueOf(ilO.cL)};
        } else if (action != 1) {
            ilO = this;
        } else {
            new Object[]{"ACTION_UP: ", "upX: ", Float.valueOf(x), "upY: ", Float.valueOf(y)};
            ilO = this;
            if (ilO.IlO(x, y, this.f5349cl, this.cL, this.vCE)) {
                int iIlO = IlO(ilO.Bc, ilO.lEW, ilO.EV);
                boolean zContains = ilO.bWL.contains(Integer.valueOf(ilO.hp));
                IlO(view, motionEvent, iIlO, !zContains);
                if (!zContains) {
                    ilO.bWL.add(Integer.valueOf(ilO.hp));
                }
                if (iIlO == 0) {
                    motionEvent.setAction(3);
                }
            }
        }
        View.OnTouchListener onTouchListener = ilO.xF;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.DmF.EO
    public void IlO(View.OnTouchListener onTouchListener) {
        this.xF = onTouchListener;
    }

    public InterfaceC0230IlO IlO() {
        return this.IlO;
    }

    private void IlO(View view, MotionEvent motionEvent, int i, boolean z) {
        String url;
        JSONObject jSONObject = new JSONObject();
        WebView webView = view instanceof WebView ? (WebView) view : null;
        if (webView != null) {
            try {
                url = webView.getUrl();
            } catch (Throwable unused) {
            }
        } else {
            url = "";
        }
        jSONObject.put("arbi_current_url", url);
        jSONObject.put("click_x", motionEvent.getX());
        jSONObject.put("click_y", motionEvent.getY());
        jSONObject.put("is_interceptor", i == 0 ? 1 : 0);
        jSONObject.put("is_first_click", z ? 1 : 0);
        jSONObject.put("click_timestamp", System.currentTimeMillis());
        jSONObject.put("arbi_interceptor_type", i);
        jSONObject.put("current_url_index", this.hp);
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = jSONObject;
        this.ea.sendMessageDelayed(messageObtain, 200L);
    }

    public void IlO(String str) {
        this.es = str;
    }

    private int IlO(float f, float f2, long j) {
        if (this.DmF == -1.0f && this.NV == -1.0f && this.rp == -1) {
            return 1;
        }
        new Object[]{"mInterceptorPageList: ", this.tV, "mPageIndex:", Integer.valueOf(this.hp)};
        if (!this.tV.contains(Integer.valueOf(this.hp))) {
            return 2;
        }
        if (j - this.rp > this.Cc) {
            MY();
            return 3;
        }
        float fAbs = Math.abs(f - this.DmF);
        float fAbs2 = Math.abs(f2 - this.NV);
        new Object[]{"mTouchX: ", Float.valueOf(f), ", mTriggerX : ", Float.valueOf(this.DmF), " ,x distance：", Float.valueOf(fAbs)};
        new Object[]{"mTouchY: ", Float.valueOf(f2), ", mTriggerY: ", Float.valueOf(this.NV), " ,y distance：", Float.valueOf(fAbs2)};
        new Object[]{"mInterceptorXPx: ", Integer.valueOf(this.MY), ", mInterceptorYPx: ", Integer.valueOf(this.EO)};
        if (fAbs <= this.MY / 2.0f && fAbs2 <= this.EO / 2.0f) {
            return 0;
        }
        MY();
        return 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY() {
        this.DmF = -1.0f;
        this.NV = -1.0f;
        this.rp = -1L;
    }

    @Override // com.bytedance.sdk.component.utils.vSq.IlO
    public void IlO(Message message) {
        int i = message.what;
        Object obj = message.obj;
        JSONObject jSONObject = new JSONObject();
        if (i == 100) {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
                try {
                    jSONObject.put("is_trigger_jump", this.zPa ? 1 : 0);
                    this.zPa = false;
                } catch (Throwable unused) {
                }
            }
            if (com.bytedance.sdk.component.DmF.IlO.IlO.IlO().MY() != null) {
                com.bytedance.sdk.component.DmF.IlO.IlO.IlO().MY().IlO(this.es, "arbitrage_click_event", jSONObject);
            }
        }
    }
}

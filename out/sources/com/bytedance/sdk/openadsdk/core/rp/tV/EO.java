package com.bytedance.sdk.openadsdk.core.rp.tV;

import com.bykv.vk.openvk.IlO.IlO.IlO.IlO;
import com.bykv.vk.openvk.IlO.IlO.MY.EO.tV;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends tV {
    private final IlO tV;
    private final List<MY> IlO = Collections.synchronizedList(new ArrayList());
    private int MY = 1;
    private int EO = 1;

    public interface MY extends IlO.InterfaceC0203IlO {
        void IlO(int i, int i2);
    }

    static /* synthetic */ int IlO(EO eo) {
        int i = eo.EO;
        eo.EO = i + 1;
        return i;
    }

    public EO() {
        IlO ilO = new IlO();
        this.tV = ilO;
        super.IlO(ilO);
        IlO(500);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.tV
    public long zPa() {
        return super.zPa() * ((long) this.MY);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.tV
    public long cl() {
        return super.cl() + (((long) (this.EO - 1)) * super.zPa());
    }

    public void EO(int i) {
        this.MY = Math.max(1, i);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.tV
    public void IlO(IlO.InterfaceC0203IlO interfaceC0203IlO) {
        if (interfaceC0203IlO instanceof MY) {
            if (this.IlO.contains(interfaceC0203IlO)) {
                return;
            }
            this.IlO.add((MY) interfaceC0203IlO);
            return;
        }
        super.IlO(interfaceC0203IlO);
    }

    public int xF() {
        return this.EO;
    }

    private class IlO implements IlO.InterfaceC0203IlO {
        private IlO() {
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            EO.IlO(EO.this);
            if (EO.this.EO <= EO.this.MY) {
                Iterator it = EO.this.IlO.iterator();
                while (it.hasNext()) {
                    ((MY) it.next()).IlO(EO.this.EO, EO.this.MY);
                }
                EO.this.DmF();
                return;
            }
            Iterator it2 = EO.this.IlO.iterator();
            while (it2.hasNext()) {
                ((MY) it2.next()).IlO(ilO);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, long j) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).IlO(ilO, j);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).MY(ilO);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO ilO2) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).IlO(ilO, ilO2);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, boolean z) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).IlO(ilO, z);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void EO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).EO(ilO);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i, int i2) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).IlO(ilO, i, i2);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i, int i2, int i3) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).IlO(ilO, i, i2, i3);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).IlO(ilO, i);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).MY(ilO, i);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, long j, long j2) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).IlO(ilO, j, j2);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void tV(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).tV(ilO);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void Cc(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).Cc(ilO);
            }
        }
    }
}

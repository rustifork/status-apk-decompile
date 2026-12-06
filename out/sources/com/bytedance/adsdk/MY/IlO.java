package com.bytedance.adsdk.MY;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes9.dex */
public final class IlO<E> implements Collection<E>, Set<E> {
    private static Object[] Bc;
    private static Object[] Cc;
    private static int lEW;
    private static int vCE;
    private int[] DmF;
    Object[] IlO;
    int MY;
    private ea<E, E> NV;
    private static final int[] EO = new int[0];
    private static final Object[] tV = new Object[0];

    private int IlO(Object obj, int i) {
        int i2 = this.MY;
        if (i2 == 0) {
            return -1;
        }
        int iIlO = MY.IlO(this.DmF, i2, i);
        if (iIlO < 0 || obj.equals(this.IlO[iIlO])) {
            return iIlO;
        }
        int i3 = iIlO + 1;
        while (i3 < i2 && this.DmF[i3] == i) {
            if (obj.equals(this.IlO[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iIlO - 1; i4 >= 0 && this.DmF[i4] == i; i4--) {
            if (obj.equals(this.IlO[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    private int IlO() {
        int i = this.MY;
        if (i == 0) {
            return -1;
        }
        int iIlO = MY.IlO(this.DmF, i, 0);
        if (iIlO < 0 || this.IlO[iIlO] == null) {
            return iIlO;
        }
        int i2 = iIlO + 1;
        while (i2 < i && this.DmF[i2] == 0) {
            if (this.IlO[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iIlO - 1; i3 >= 0 && this.DmF[i3] == 0; i3--) {
            if (this.IlO[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    private void tV(int i) {
        if (i == 8) {
            synchronized (IlO.class) {
                Object[] objArr = Bc;
                if (objArr != null) {
                    this.IlO = objArr;
                    Bc = (Object[]) objArr[0];
                    this.DmF = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    lEW--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (IlO.class) {
                Object[] objArr2 = Cc;
                if (objArr2 != null) {
                    this.IlO = objArr2;
                    Cc = (Object[]) objArr2[0];
                    this.DmF = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    vCE--;
                    return;
                }
            }
        }
        this.DmF = new int[i];
        this.IlO = new Object[i];
    }

    private static void IlO(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (IlO.class) {
                if (lEW < 10) {
                    objArr[0] = Bc;
                    objArr[1] = iArr;
                    for (int i2 = i - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    Bc = objArr;
                    lEW++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (IlO.class) {
                if (vCE < 10) {
                    objArr[0] = Cc;
                    objArr[1] = iArr;
                    for (int i3 = i - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    Cc = objArr;
                    vCE++;
                }
            }
        }
    }

    public IlO() {
        this(0);
    }

    public IlO(int i) {
        if (i == 0) {
            this.DmF = EO;
            this.IlO = tV;
        } else {
            tV(i);
        }
        this.MY = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.MY;
        if (i != 0) {
            IlO(this.DmF, this.IlO, i);
            this.DmF = EO;
            this.IlO = tV;
            this.MY = 0;
        }
    }

    public void IlO(int i) {
        int[] iArr = this.DmF;
        if (iArr.length < i) {
            Object[] objArr = this.IlO;
            tV(i);
            int i2 = this.MY;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.DmF, 0, i2);
                System.arraycopy(objArr, 0, this.IlO, 0, this.MY);
            }
            IlO(iArr, objArr, this.MY);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return IlO(obj) >= 0;
    }

    public int IlO(Object obj) {
        return obj == null ? IlO() : IlO(obj, obj.hashCode());
    }

    public E MY(int i) {
        return (E) this.IlO[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.MY <= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int iIlO;
        if (e == null) {
            iIlO = IlO();
            i = 0;
        } else {
            int iHashCode = e.hashCode();
            i = iHashCode;
            iIlO = IlO(e, iHashCode);
        }
        if (iIlO >= 0) {
            return false;
        }
        int i2 = ~iIlO;
        int i3 = this.MY;
        int[] iArr = this.DmF;
        if (i3 >= iArr.length) {
            int i4 = 8;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.IlO;
            tV(i4);
            int[] iArr2 = this.DmF;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.IlO, 0, objArr.length);
            }
            IlO(iArr, objArr, this.MY);
        }
        int i5 = this.MY;
        if (i2 < i5) {
            int[] iArr3 = this.DmF;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.IlO;
            System.arraycopy(objArr2, i2, objArr2, i6, this.MY - i2);
        }
        this.DmF[i2] = i;
        this.IlO[i2] = e;
        this.MY++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIlO = IlO(obj);
        if (iIlO < 0) {
            return false;
        }
        EO(iIlO);
        return true;
    }

    public E EO(int i) {
        Object[] objArr = this.IlO;
        E e = (E) objArr[i];
        int i2 = this.MY;
        if (i2 <= 1) {
            IlO(this.DmF, objArr, i2);
            this.DmF = EO;
            this.IlO = tV;
            this.MY = 0;
            return e;
        }
        int[] iArr = this.DmF;
        if (iArr.length > 8 && i2 < iArr.length / 3) {
            tV(i2 > 8 ? i2 + (i2 >> 1) : 8);
            this.MY--;
            if (i > 0) {
                System.arraycopy(iArr, 0, this.DmF, 0, i);
                System.arraycopy(objArr, 0, this.IlO, 0, i);
            }
            int i3 = this.MY;
            if (i < i3) {
                int i4 = i + 1;
                System.arraycopy(iArr, i4, this.DmF, i, i3 - i);
                System.arraycopy(objArr, i4, this.IlO, i, this.MY - i);
            }
            return e;
        }
        int i5 = i2 - 1;
        this.MY = i5;
        if (i < i5) {
            int i6 = i + 1;
            System.arraycopy(iArr, i6, iArr, i, i5 - i);
            Object[] objArr2 = this.IlO;
            System.arraycopy(objArr2, i6, objArr2, i, this.MY - i);
        }
        this.IlO[this.MY] = null;
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.MY;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.MY;
        Object[] objArr = new Object[i];
        System.arraycopy(this.IlO, 0, objArr, 0, i);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.MY) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.MY));
        }
        System.arraycopy(this.IlO, 0, tArr, 0, this.MY);
        int length = tArr.length;
        int i = this.MY;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i = 0; i < this.MY; i++) {
                try {
                    if (!set.contains(MY(i))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.DmF;
        int i = this.MY;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.MY * 14);
        sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
        for (int i = 0; i < this.MY; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E eMY = MY(i);
            if (eMY != this) {
                sb.append(eMY);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }

    private ea<E, E> MY() {
        if (this.NV == null) {
            this.NV = new ea<E, E>() { // from class: com.bytedance.adsdk.MY.IlO.1
                @Override // com.bytedance.adsdk.MY.ea
                protected int IlO() {
                    return IlO.this.MY;
                }

                @Override // com.bytedance.adsdk.MY.ea
                protected Object IlO(int i, int i2) {
                    return IlO.this.IlO[i];
                }

                @Override // com.bytedance.adsdk.MY.ea
                protected int IlO(Object obj) {
                    return IlO.this.IlO(obj);
                }

                @Override // com.bytedance.adsdk.MY.ea
                protected Map<E, E> MY() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // com.bytedance.adsdk.MY.ea
                protected void IlO(int i) {
                    IlO.this.EO(i);
                }

                @Override // com.bytedance.adsdk.MY.ea
                protected void EO() {
                    IlO.this.clear();
                }
            };
        }
        return this.NV;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return MY().tV().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        IlO(this.MY + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.MY - 1; i >= 0; i--) {
            if (!collection.contains(this.IlO[i])) {
                EO(i);
                z = true;
            }
        }
        return z;
    }
}

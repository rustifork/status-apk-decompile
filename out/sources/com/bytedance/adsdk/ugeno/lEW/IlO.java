package com.bytedance.adsdk.ugeno.lEW;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class IlO implements Parcelable {
    private final Parcelable MY;
    public static final IlO IlO = new IlO() { // from class: com.bytedance.adsdk.ugeno.lEW.IlO.1
    };
    public static final Parcelable.Creator<IlO> CREATOR = new Parcelable.ClassLoaderCreator<IlO>() { // from class: com.bytedance.adsdk.ugeno.lEW.IlO.2
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public IlO createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public IlO createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) != null) {
                throw new IllegalStateException("superState must be null");
            }
            return IlO.IlO;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public IlO[] newArray(int i) {
            return new IlO[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private IlO() {
        this.MY = null;
    }

    protected IlO(Parcelable parcelable) {
        if (parcelable == null) {
            throw new IllegalArgumentException("superState must not be null");
        }
        this.MY = parcelable == IlO ? null : parcelable;
    }

    protected IlO(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.MY = parcelable == null ? IlO : parcelable;
    }

    public final Parcelable IlO() {
        return this.MY;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.MY, i);
    }
}

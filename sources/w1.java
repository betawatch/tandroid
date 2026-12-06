// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w1 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ byte a;

    public /* synthetic */ w1(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return x1.b;
                }
                fpb.c("superState must be null");
                return null;
            case 1:
                return new ye9(parcel, classLoader);
            case 2:
                return new z3a(parcel, classLoader);
            case 3:
                return new c5c(parcel, classLoader);
            default:
                return new bqc(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new ye9[i];
            case 2:
                return new z3a[i];
            case 3:
                return new c5c[i];
            default:
                return new bqc[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                fpb.c("superState must be null");
                return null;
            case 1:
                return new ye9(parcel, null);
            case 2:
                return new z3a(parcel, null);
            case 3:
                return new c5c(parcel, null);
            default:
                return new bqc(parcel, null);
        }
    }
}

// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                cub.b("superState must be null");
                return null;
            case 1:
                return new wi9(parcel, classLoader);
            case 2:
                return new s7a(parcel, classLoader);
            case 3:
                return new jac(parcel, classLoader);
            default:
                return new xvc(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new wi9[i];
            case 2:
                return new s7a[i];
            case 3:
                return new jac[i];
            default:
                return new xvc[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                cub.b("superState must be null");
                return null;
            case 1:
                return new wi9(parcel, null);
            case 2:
                return new s7a(parcel, null);
            case 3:
                return new jac(parcel, null);
            default:
                return new xvc(parcel, null);
        }
    }
}

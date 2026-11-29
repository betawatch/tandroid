// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                okb.g("superState must be null");
                return null;
            case 1:
                return new ra9(parcel, classLoader);
            case 2:
                return new qz9(parcel, classLoader);
            case 3:
                return new i0c(parcel, classLoader);
            default:
                return new glc(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new ra9[i];
            case 2:
                return new qz9[i];
            case 3:
                return new i0c[i];
            default:
                return new glc[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                okb.g("superState must be null");
                return null;
            case 1:
                return new ra9(parcel, null);
            case 2:
                return new qz9(parcel, null);
            case 3:
                return new i0c(parcel, null);
            default:
                return new glc(parcel, null);
        }
    }
}

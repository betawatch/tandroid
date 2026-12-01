// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                qmb.g("superState must be null");
                return null;
            case 1:
                return new sc9(parcel, classLoader);
            case 2:
                return new r1a(parcel, classLoader);
            case 3:
                return new m2c(parcel, classLoader);
            default:
                return new gnc(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new sc9[i];
            case 2:
                return new r1a[i];
            case 3:
                return new m2c[i];
            default:
                return new gnc[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                qmb.g("superState must be null");
                return null;
            case 1:
                return new sc9(parcel, null);
            case 2:
                return new r1a(parcel, null);
            case 3:
                return new m2c(parcel, null);
            default:
                return new gnc(parcel, null);
        }
    }
}

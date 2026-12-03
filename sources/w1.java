// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                knb.g("superState must be null");
                return null;
            case 1:
                return new jd9(parcel, classLoader);
            case 2:
                return new i2a(parcel, classLoader);
            case 3:
                return new h3c(parcel, classLoader);
            default:
                return new foc(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new jd9[i];
            case 2:
                return new i2a[i];
            case 3:
                return new h3c[i];
            default:
                return new foc[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                knb.g("superState must be null");
                return null;
            case 1:
                return new jd9(parcel, null);
            case 2:
                return new i2a(parcel, null);
            case 3:
                return new h3c(parcel, null);
            default:
                return new foc(parcel, null);
        }
    }
}

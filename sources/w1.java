// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                jnb.g("superState must be null");
                return null;
            case 1:
                return new id9(parcel, classLoader);
            case 2:
                return new h2a(parcel, classLoader);
            case 3:
                return new g3c(parcel, classLoader);
            default:
                return new eoc(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new id9[i];
            case 2:
                return new h2a[i];
            case 3:
                return new g3c[i];
            default:
                return new eoc[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                jnb.g("superState must be null");
                return null;
            case 1:
                return new id9(parcel, null);
            case 2:
                return new h2a(parcel, null);
            case 3:
                return new g3c(parcel, null);
            default:
                return new eoc(parcel, null);
        }
    }
}

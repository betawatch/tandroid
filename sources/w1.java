// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                trb.b("superState must be null");
                return null;
            case 1:
                return new zg9(parcel, classLoader);
            case 2:
                return new u5a(parcel, classLoader);
            case 3:
                return new s7c(parcel, classLoader);
            default:
                return new osc(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new zg9[i];
            case 2:
                return new u5a[i];
            case 3:
                return new s7c[i];
            default:
                return new osc[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                trb.b("superState must be null");
                return null;
            case 1:
                return new zg9(parcel, null);
            case 2:
                return new u5a(parcel, null);
            case 3:
                return new s7c(parcel, null);
            default:
                return new osc(parcel, null);
        }
    }
}

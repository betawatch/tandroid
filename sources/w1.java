// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                llb.g("superState must be null");
                return null;
            case 1:
                return new ob9(parcel, classLoader);
            case 2:
                return new o0a(parcel, classLoader);
            case 3:
                return new f1c(parcel, classLoader);
            default:
                return new dmc(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new ob9[i];
            case 2:
                return new o0a[i];
            case 3:
                return new f1c[i];
            default:
                return new dmc[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                llb.g("superState must be null");
                return null;
            case 1:
                return new ob9(parcel, null);
            case 2:
                return new o0a(parcel, null);
            case 3:
                return new f1c(parcel, null);
            default:
                return new dmc(parcel, null);
        }
    }
}

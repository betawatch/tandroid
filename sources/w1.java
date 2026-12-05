// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                xob.c("superState must be null");
                return null;
            case 1:
                return new oe9(parcel, classLoader);
            case 2:
                return new o3a(parcel, classLoader);
            case 3:
                return new v4c(parcel, classLoader);
            default:
                return new upc(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new oe9[i];
            case 2:
                return new o3a[i];
            case 3:
                return new v4c[i];
            default:
                return new upc[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                xob.c("superState must be null");
                return null;
            case 1:
                return new oe9(parcel, null);
            case 2:
                return new o3a(parcel, null);
            case 3:
                return new v4c(parcel, null);
            default:
                return new upc(parcel, null);
        }
    }
}

// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                vrb.b("superState must be null");
                return null;
            case 1:
                return new bh9(parcel, classLoader);
            case 2:
                return new w5a(parcel, classLoader);
            case 3:
                return new u7c(parcel, classLoader);
            default:
                return new qsc(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new bh9[i];
            case 2:
                return new w5a[i];
            case 3:
                return new u7c[i];
            default:
                return new qsc[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                vrb.b("superState must be null");
                return null;
            case 1:
                return new bh9(parcel, null);
            case 2:
                return new w5a(parcel, null);
            case 3:
                return new u7c(parcel, null);
            default:
                return new qsc(parcel, null);
        }
    }
}

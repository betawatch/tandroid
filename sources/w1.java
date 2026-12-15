// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                prb.b("superState must be null");
                return null;
            case 1:
                return new yg9(parcel, classLoader);
            case 2:
                return new t5a(parcel, classLoader);
            case 3:
                return new q7c(parcel, classLoader);
            default:
                return new msc(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new yg9[i];
            case 2:
                return new t5a[i];
            case 3:
                return new q7c[i];
            default:
                return new msc[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                prb.b("superState must be null");
                return null;
            case 1:
                return new yg9(parcel, null);
            case 2:
                return new t5a(parcel, null);
            case 3:
                return new q7c(parcel, null);
            default:
                return new msc(parcel, null);
        }
    }
}

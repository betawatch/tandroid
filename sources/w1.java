// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                irb.b("superState must be null");
                return null;
            case 1:
                return new vg9(parcel, classLoader);
            case 2:
                return new q5a(parcel, classLoader);
            case 3:
                return new j7c(parcel, classLoader);
            default:
                return new esc(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new vg9[i];
            case 2:
                return new q5a[i];
            case 3:
                return new j7c[i];
            default:
                return new esc[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                irb.b("superState must be null");
                return null;
            case 1:
                return new vg9(parcel, null);
            case 2:
                return new q5a(parcel, null);
            case 3:
                return new j7c(parcel, null);
            default:
                return new esc(parcel, null);
        }
    }
}

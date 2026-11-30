// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                wtb.i("superState must be null");
                return null;
            case 1:
                return new ha9(parcel, classLoader);
            case 2:
                return new hz9(parcel, classLoader);
            case 3:
                return new yzb(parcel, classLoader);
            default:
                return new vkc(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new ha9[i];
            case 2:
                return new hz9[i];
            case 3:
                return new yzb[i];
            default:
                return new vkc[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                wtb.i("superState must be null");
                return null;
            case 1:
                return new ha9(parcel, null);
            case 2:
                return new hz9(parcel, null);
            case 3:
                return new yzb(parcel, null);
            default:
                return new vkc(parcel, null);
        }
    }
}

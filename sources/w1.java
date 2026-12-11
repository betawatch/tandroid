// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                xpb.d("superState must be null");
                return null;
            case 1:
                return new tf9(parcel, classLoader);
            case 2:
                return new l4a(parcel, classLoader);
            case 3:
                return new q5c(parcel, classLoader);
            default:
                return new lqc(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x1[i];
            case 1:
                return new tf9[i];
            case 2:
                return new l4a[i];
            case 3:
                return new q5c[i];
            default:
                return new lqc[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return x1.b;
                }
                xpb.d("superState must be null");
                return null;
            case 1:
                return new tf9(parcel, null);
            case 2:
                return new l4a(parcel, null);
            case 3:
                return new q5c(parcel, null);
            default:
                return new lqc(parcel, null);
        }
    }
}

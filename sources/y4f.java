// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class y4f {
    public static zx9 a(byte[] bArr, Parcelable.Creator creator) {
        u2f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        zx9 zx9Var = (zx9) creator.createFromParcel(obtain);
        obtain.recycle();
        return zx9Var;
    }
}

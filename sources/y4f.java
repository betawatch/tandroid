// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class y4f {
    public static ay9 a(byte[] bArr, Parcelable.Creator creator) {
        u2f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        ay9 ay9Var = (ay9) creator.createFromParcel(obtain);
        obtain.recycle();
        return ay9Var;
    }
}

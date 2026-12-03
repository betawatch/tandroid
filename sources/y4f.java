// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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

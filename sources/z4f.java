// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class z4f {
    public static ay9 a(byte[] bArr, Parcelable.Creator creator) {
        v2f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        ay9 ay9Var = (ay9) creator.createFromParcel(obtain);
        obtain.recycle();
        return ay9Var;
    }
}

// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

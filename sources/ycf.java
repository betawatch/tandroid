// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class ycf {
    public static j3a a(byte[] bArr, Parcelable.Creator creator) {
        saf.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        j3a j3aVar = (j3a) creator.createFromParcel(obtain);
        obtain.recycle();
        return j3aVar;
    }
}

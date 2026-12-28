// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class xwh {
    public static t0a a(byte[] bArr, Parcelable.Creator creator) {
        dvh.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        t0a t0aVar = (t0a) creator.createFromParcel(obtain);
        obtain.recycle();
        return t0aVar;
    }
}

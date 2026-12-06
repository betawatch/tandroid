// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class x6f {
    public static sz9 a(byte[] bArr, Parcelable.Creator creator) {
        r4f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        sz9 sz9Var = (sz9) creator.createFromParcel(obtain);
        obtain.recycle();
        return sz9Var;
    }
}

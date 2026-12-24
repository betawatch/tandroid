// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class xcf {
    public static j3a a(byte[] bArr, Parcelable.Creator creator) {
        raf.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        j3a j3aVar = (j3a) creator.createFromParcel(obtain);
        obtain.recycle();
        return j3aVar;
    }
}

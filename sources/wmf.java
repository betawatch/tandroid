// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class wmf {
    public static qaa a(byte[] bArr, Parcelable.Creator creator) {
        zkf.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        qaa qaaVar = (qaa) creator.createFromParcel(obtain);
        obtain.recycle();
        return qaaVar;
    }
}

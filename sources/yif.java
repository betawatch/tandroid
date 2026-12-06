// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yif extends hcd implements djf {
    public final wif Z(px7 px7Var, ljf ljfVar) {
        wif wifVar;
        Parcel R = R();
        int i = ztd.a;
        R.writeStrongBinder(px7Var);
        R.writeInt(1);
        ljfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            wifVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            wifVar = queryLocalInterface instanceof wif ? (wif) queryLocalInterface : new wif(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return wifVar;
    }
}

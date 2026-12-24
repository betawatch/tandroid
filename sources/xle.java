// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xle extends yrd implements oye {
    public final ufe Z(a78 a78Var, eff effVar) {
        ufe ufeVar;
        Parcel R = R();
        int i = m9e.a;
        R.writeStrongBinder(a78Var);
        R.writeInt(1);
        effVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            ufeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            ufeVar = queryLocalInterface instanceof ufe ? (ufe) queryLocalInterface : new ufe(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return ufeVar;
    }
}

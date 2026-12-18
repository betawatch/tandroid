// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wvf extends kpd implements awf {
    public final uvf Z(l58 l58Var, iwf iwfVar) {
        uvf uvfVar;
        Parcel R = R();
        int i = x6e.a;
        R.writeStrongBinder(l58Var);
        R.writeInt(1);
        iwfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            uvfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            uvfVar = queryLocalInterface instanceof uvf ? (uvf) queryLocalInterface : new uvf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return uvfVar;
    }
}

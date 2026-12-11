// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class v6e extends tcd implements nje {
    public final s0e Z(hy7 hy7Var, d0f d0fVar) {
        s0e s0eVar;
        Parcel R = R();
        int i = lud.a;
        R.writeStrongBinder(hy7Var);
        R.writeInt(1);
        d0fVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            s0eVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            s0eVar = queryLocalInterface instanceof s0e ? (s0e) queryLocalInterface : new s0e(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return s0eVar;
    }
}

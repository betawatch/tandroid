// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xof extends iid implements cpf {
    public final vof Z(o08 o08Var, kpf kpfVar) {
        vof vofVar;
        Parcel R = R();
        int i = a0e.a;
        R.writeStrongBinder(o08Var);
        R.writeInt(1);
        kpfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            vofVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            vofVar = queryLocalInterface instanceof vof ? (vof) queryLocalInterface : new vof(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return vofVar;
    }
}

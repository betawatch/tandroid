// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class x7i extends o1g implements c8i {
    public final v7i Z(oz7 oz7Var, k8i k8iVar) {
        v7i v7iVar;
        Parcel R = R();
        int i = bjg.a;
        R.writeStrongBinder(oz7Var);
        R.writeInt(1);
        k8iVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            v7iVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            v7iVar = queryLocalInterface instanceof v7i ? (v7i) queryLocalInterface : new v7i(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return v7iVar;
    }
}

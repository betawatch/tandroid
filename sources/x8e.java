// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class x8e extends ued implements ple {
    public final u2e Z(hz7 hz7Var, g2f g2fVar) {
        u2e u2eVar;
        Parcel R = R();
        int i = mwd.a;
        R.writeStrongBinder(hz7Var);
        R.writeInt(1);
        g2fVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            u2eVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            u2eVar = queryLocalInterface instanceof u2e ? (u2e) queryLocalInterface : new u2e(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return u2eVar;
    }
}

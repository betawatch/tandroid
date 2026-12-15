// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class z8e extends wed implements rle {
    public final w2e Z(iz7 iz7Var, i2f i2fVar) {
        w2e w2eVar;
        Parcel R = R();
        int i = owd.a;
        R.writeStrongBinder(iz7Var);
        R.writeInt(1);
        i2fVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            w2eVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            w2eVar = queryLocalInterface instanceof w2e ? (w2e) queryLocalInterface : new w2e(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return w2eVar;
    }
}

// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vdf extends e7d implements aef {
    public final tdf Z(gt7 gt7Var, ief iefVar) {
        tdf tdfVar;
        Parcel R = R();
        int i = vod.a;
        R.writeStrongBinder(gt7Var);
        R.writeInt(1);
        iefVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            tdfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            tdfVar = queryLocalInterface instanceof tdf ? (tdf) queryLocalInterface : new tdf(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return tdfVar;
    }
}

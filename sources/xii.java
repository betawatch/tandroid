// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xii extends ucg implements cji {
    public final vii Z(xt7 xt7Var, jji jjiVar) {
        vii viiVar;
        Parcel R = R();
        int i = dug.a;
        R.writeStrongBinder(xt7Var);
        R.writeInt(1);
        jjiVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            viiVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            viiVar = queryLocalInterface instanceof vii ? (vii) queryLocalInterface : new vii(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return viiVar;
    }
}

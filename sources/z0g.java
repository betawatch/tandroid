// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class z0g {
    public static jtg a;

    public static mm0 a(Bitmap bitmap) {
        try {
            jtg jtgVar = a;
            g4h.i(jtgVar, "IBitmapDescriptorFactory is not initialized");
            thg thgVar = (thg) jtgVar;
            Parcel R = thgVar.R();
            qsf.b(R, bitmap);
            Parcel Q = thgVar.Q(R, 6);
            cx5 T = v68.T(Q.readStrongBinder());
            Q.recycle();
            return new mm0(T, (byte) 0);
        } catch (RemoteException e) {
            yaf.j(e);
            return null;
        }
    }

    public static mm0 b(int i) {
        try {
            jtg jtgVar = a;
            g4h.i(jtgVar, "IBitmapDescriptorFactory is not initialized");
            thg thgVar = (thg) jtgVar;
            Parcel R = thgVar.R();
            R.writeInt(i);
            Parcel Q = thgVar.Q(R, 1);
            cx5 T = v68.T(Q.readStrongBinder());
            Q.recycle();
            return new mm0(T, (byte) 0);
        } catch (RemoteException e) {
            yaf.j(e);
            return null;
        }
    }
}

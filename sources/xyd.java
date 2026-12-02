// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class xyd {
    public static yre a;

    public static vr9 a(Bitmap bitmap) {
        try {
            yre yreVar = a;
            x1f.i(yreVar, "IBitmapDescriptorFactory is not initialized");
            hge hgeVar = (hge) yreVar;
            Parcel R = hgeVar.R();
            crd.b(R, bitmap);
            Parcel Q = hgeVar.Q(R, 6);
            ao5 T = jv7.T(Q.readStrongBinder());
            Q.recycle();
            return new vr9(T);
        } catch (RemoteException e) {
            u5d.k(e);
            return null;
        }
    }

    public static vr9 b(int i) {
        try {
            yre yreVar = a;
            x1f.i(yreVar, "IBitmapDescriptorFactory is not initialized");
            hge hgeVar = (hge) yreVar;
            Parcel R = hgeVar.R();
            R.writeInt(i);
            Parcel Q = hgeVar.Q(R, 1);
            ao5 T = jv7.T(Q.readStrongBinder());
            Q.recycle();
            return new vr9(T);
        } catch (RemoteException e) {
            u5d.k(e);
            return null;
        }
    }
}

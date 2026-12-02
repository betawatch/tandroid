// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class z55 {
    public final zq6 a;

    public z55(zq6 zq6Var) {
        this.a = zq6Var;
    }

    public final mp5 a() {
        zq6 zq6Var = this.a;
        zq6Var.getClass();
        try {
            fvf fvfVar = (fvf) zq6Var.a;
            Parcel Q = fvfVar.Q(fvfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = iud.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new mp5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            t8d.j(e);
            return null;
        }
    }

    public final void b(mp5 mp5Var) {
        LatLng latLng = new LatLng(mp5Var.a, mp5Var.b);
        zq6 zq6Var = this.a;
        zq6Var.getClass();
        try {
            fvf fvfVar = (fvf) zq6Var.a;
            Parcel R = fvfVar.R();
            iud.b(R, latLng);
            fvfVar.V(R, 3);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    public final void c(float f) {
        zq6 zq6Var = this.a;
        zq6Var.getClass();
        try {
            fvf fvfVar = (fvf) zq6Var.a;
            Parcel R = fvfVar.R();
            R.writeFloat(f);
            fvfVar.V(R, 22);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }
}

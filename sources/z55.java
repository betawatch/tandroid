// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class z55 {
    public final ar6 a;

    public z55(ar6 ar6Var) {
        this.a = ar6Var;
    }

    public final np5 a() {
        ar6 ar6Var = this.a;
        ar6Var.getClass();
        try {
            nvf nvfVar = (nvf) ar6Var.a;
            Parcel Q = nvfVar.Q(nvfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = oud.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new np5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            c9d.j(e);
            return null;
        }
    }

    public final void b(np5 np5Var) {
        LatLng latLng = new LatLng(np5Var.a, np5Var.b);
        ar6 ar6Var = this.a;
        ar6Var.getClass();
        try {
            nvf nvfVar = (nvf) ar6Var.a;
            Parcel R = nvfVar.R();
            oud.b(R, latLng);
            nvfVar.V(R, 3);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    public final void c(float f) {
        ar6 ar6Var = this.a;
        ar6Var.getClass();
        try {
            nvf nvfVar = (nvf) ar6Var.a;
            Parcel R = nvfVar.R();
            R.writeFloat(f);
            nvfVar.V(R, 22);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }
}

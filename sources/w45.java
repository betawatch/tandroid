// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w45 {
    public et4 a;
    public HashMap b;
    public HashMap c;

    public final v45 a(xu4 xu4Var) {
        nid uufVar;
        et4 et4Var = this.a;
        up6 up6Var = (up6) xu4Var.b;
        et4Var.getClass();
        try {
            r4f.i(up6Var, "MarkerOptions must not be null.");
            dje djeVar = (dje) et4Var.b;
            Parcel R = djeVar.R();
            wtd.b(R, up6Var);
            Parcel Q = djeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = bvf.b;
            if (readStrongBinder == null) {
                uufVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                uufVar = queryLocalInterface instanceof nid ? (nid) queryLocalInterface : new uuf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
            }
            Q.recycle();
            tp6 tp6Var = uufVar != null ? new tp6(uufVar) : null;
            v45 v45Var = new v45(tp6Var);
            this.b.put(tp6Var, v45Var);
            return v45Var;
        } catch (RemoteException e) {
            i8d.j(e);
            return null;
        }
    }

    public final void b(bo5 bo5Var) {
        et4 et4Var = this.a;
        yk0 yk0Var = ((t45) bo5Var).a;
        et4Var.getClass();
        try {
            r4f.i(yk0Var, "CameraUpdate must not be null.");
            dje djeVar = (dje) et4Var.b;
            jp5 jp5Var = yk0Var.a;
            Parcel R = djeVar.R();
            wtd.c(R, jp5Var);
            djeVar.V(R, 5);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final void c(bo5 bo5Var) {
        et4 et4Var = this.a;
        yk0 yk0Var = ((t45) bo5Var).a;
        et4Var.getClass();
        try {
            r4f.i(yk0Var, "CameraUpdate must not be null.");
            dje djeVar = (dje) et4Var.b;
            jp5 jp5Var = yk0Var.a;
            Parcel R = djeVar.R();
            wtd.c(R, jp5Var);
            R.writeInt(500);
            wtd.c(R, null);
            djeVar.V(R, 7);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final v26 d() {
        et4 et4Var = this.a;
        et4Var.getClass();
        try {
            dje djeVar = (dje) et4Var.b;
            Parcel Q = djeVar.Q(djeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = wtd.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            return new v26(new jo5(latLng.a, latLng.b), createFromParcel.b, (byte) 2);
        } catch (RemoteException e) {
            i8d.j(e);
            return null;
        }
    }

    public final float e() {
        et4 et4Var = this.a;
        et4Var.getClass();
        try {
            dje djeVar = (dje) et4Var.b;
            Parcel Q = djeVar.Q(djeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            i8d.j(e);
            return 0.0f;
        }
    }

    public final float f() {
        et4 et4Var = this.a;
        et4Var.getClass();
        try {
            dje djeVar = (dje) et4Var.b;
            Parcel Q = djeVar.Q(djeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            i8d.j(e);
            return 0.0f;
        }
    }

    public final pm4 g() {
        ltd ltdVar;
        et4 et4Var = this.a;
        et4Var.getClass();
        try {
            n59 n59Var = (n59) et4Var.c;
            if (n59Var == null) {
                dje djeVar = (dje) et4Var.b;
                Parcel Q = djeVar.Q(djeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    ltdVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    ltdVar = queryLocalInterface instanceof ltd ? (ltd) queryLocalInterface : new ltd(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                n59Var = new n59((Object) ltdVar, (byte) 22);
                et4Var.c = n59Var;
            }
            pm4 pm4Var = new pm4();
            pm4Var.a = n59Var;
            return pm4Var;
        } catch (RemoteException e) {
            i8d.j(e);
            return null;
        }
    }

    public final void h(bo5 bo5Var) {
        et4 et4Var = this.a;
        yk0 yk0Var = ((t45) bo5Var).a;
        et4Var.getClass();
        try {
            r4f.i(yk0Var, "CameraUpdate must not be null.");
            dje djeVar = (dje) et4Var.b;
            jp5 jp5Var = yk0Var.a;
            Parcel R = djeVar.R();
            wtd.c(R, jp5Var);
            djeVar.V(R, 4);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final void i(fo5 fo5Var) {
        et4 et4Var = this.a;
        bp6 bp6Var = fo5Var == null ? null : ((x45) fo5Var).a;
        et4Var.getClass();
        try {
            dje djeVar = (dje) et4Var.b;
            Parcel R = djeVar.R();
            wtd.b(R, bp6Var);
            Parcel Q = djeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final void j(int i) {
        et4 et4Var = this.a;
        if (i == 0) {
            et4Var.S(1);
        } else if (i == 1) {
            et4Var.S(2);
        } else {
            if (i != 2) {
                return;
            }
            et4Var.S(4);
        }
    }

    public final void k(boolean z) {
        et4 et4Var = this.a;
        et4Var.getClass();
        try {
            dje djeVar = (dje) et4Var.b;
            Parcel R = djeVar.R();
            int i = wtd.a;
            R.writeInt(z ? 1 : 0);
            djeVar.V(R, 22);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final void l(ko5 ko5Var) {
        et4 et4Var = this.a;
        d45 d45Var = new d45((Object) ko5Var, (byte) 6);
        et4Var.getClass();
        try {
            dje djeVar = (dje) et4Var.b;
            whd whdVar = new whd(d45Var, 0);
            Parcel R = djeVar.R();
            wtd.c(R, whdVar);
            djeVar.V(R, 96);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final void m(p32 p32Var) {
        et4 et4Var = this.a;
        d45 d45Var = new d45(this, p32Var);
        et4Var.getClass();
        try {
            dje djeVar = (dje) et4Var.b;
            whd whdVar = new whd(d45Var);
            Parcel R = djeVar.R();
            wtd.c(R, whdVar);
            djeVar.V(R, 30);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        et4 et4Var = this.a;
        et4Var.getClass();
        try {
            dje djeVar = (dje) et4Var.b;
            Parcel R = djeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            djeVar.V(R, 39);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }
}

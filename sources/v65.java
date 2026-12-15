// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class v65 {
    public yt4 a;
    public HashMap b;
    public HashMap c;

    public final u65 a(yl4 yl4Var) {
        fld lxfVar;
        yt4 yt4Var = this.a;
        zr6 zr6Var = (zr6) yl4Var.b;
        yt4Var.getClass();
        try {
            n7f.i(zr6Var, "MarkerOptions must not be null.");
            wle wleVar = (wle) yt4Var.b;
            Parcel R = wleVar.R();
            nwd.b(R, zr6Var);
            Parcel Q = wleVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = sxf.b;
            if (readStrongBinder == null) {
                lxfVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                lxfVar = queryLocalInterface instanceof fld ? (fld) queryLocalInterface : new lxf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
            }
            Q.recycle();
            yr6 yr6Var = lxfVar != null ? new yr6(lxfVar) : null;
            u65 u65Var = new u65(yr6Var);
            this.b.put(yr6Var, u65Var);
            return u65Var;
        } catch (RemoteException e) {
            bbd.g(e);
            return null;
        }
    }

    public final void b(eq5 eq5Var) {
        yt4 yt4Var = this.a;
        el0 el0Var = ((s65) eq5Var).a;
        yt4Var.getClass();
        try {
            n7f.i(el0Var, "CameraUpdate must not be null.");
            wle wleVar = (wle) yt4Var.b;
            mr5 mr5Var = el0Var.a;
            Parcel R = wleVar.R();
            nwd.c(R, mr5Var);
            wleVar.V(R, 5);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    public final void c(eq5 eq5Var) {
        yt4 yt4Var = this.a;
        el0 el0Var = ((s65) eq5Var).a;
        yt4Var.getClass();
        try {
            n7f.i(el0Var, "CameraUpdate must not be null.");
            wle wleVar = (wle) yt4Var.b;
            mr5 mr5Var = el0Var.a;
            Parcel R = wleVar.R();
            nwd.c(R, mr5Var);
            R.writeInt(500);
            nwd.c(R, null);
            wleVar.V(R, 7);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    public final k15 d() {
        yt4 yt4Var = this.a;
        yt4Var.getClass();
        try {
            wle wleVar = (wle) yt4Var.b;
            Parcel Q = wleVar.Q(wleVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = nwd.a;
            CameraPosition createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            LatLng latLng = createFromParcel.a;
            return new k15(new mq5(latLng.a, latLng.b), createFromParcel.b);
        } catch (RemoteException e) {
            bbd.g(e);
            return null;
        }
    }

    public final float e() {
        yt4 yt4Var = this.a;
        yt4Var.getClass();
        try {
            wle wleVar = (wle) yt4Var.b;
            Parcel Q = wleVar.Q(wleVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            bbd.g(e);
            return 0.0f;
        }
    }

    public final float f() {
        yt4 yt4Var = this.a;
        yt4Var.getClass();
        try {
            wle wleVar = (wle) yt4Var.b;
            Parcel Q = wleVar.Q(wleVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            bbd.g(e);
            return 0.0f;
        }
    }

    public final w64 g() {
        cwd cwdVar;
        yt4 yt4Var = this.a;
        yt4Var.getClass();
        try {
            u89 u89Var = (u89) yt4Var.c;
            if (u89Var == null) {
                wle wleVar = (wle) yt4Var.b;
                Parcel Q = wleVar.Q(wleVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    cwdVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    cwdVar = queryLocalInterface instanceof cwd ? (cwd) queryLocalInterface : new cwd(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                }
                Q.recycle();
                u89Var = new u89((Object) cwdVar, (byte) 19);
                yt4Var.c = u89Var;
            }
            w64 w64Var = new w64();
            w64Var.a = u89Var;
            return w64Var;
        } catch (RemoteException e) {
            bbd.g(e);
            return null;
        }
    }

    public final void h(eq5 eq5Var) {
        yt4 yt4Var = this.a;
        el0 el0Var = ((s65) eq5Var).a;
        yt4Var.getClass();
        try {
            n7f.i(el0Var, "CameraUpdate must not be null.");
            wle wleVar = (wle) yt4Var.b;
            mr5 mr5Var = el0Var.a;
            Parcel R = wleVar.R();
            nwd.c(R, mr5Var);
            wleVar.V(R, 4);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    public final void i(iq5 iq5Var) {
        yt4 yt4Var = this.a;
        gr6 gr6Var = iq5Var == null ? null : ((w65) iq5Var).a;
        yt4Var.getClass();
        try {
            wle wleVar = (wle) yt4Var.b;
            Parcel R = wleVar.R();
            nwd.b(R, gr6Var);
            Parcel Q = wleVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    public final void j(int i) {
        yt4 yt4Var = this.a;
        if (i == 0) {
            yt4Var.j0(1);
        } else if (i == 1) {
            yt4Var.j0(2);
        } else {
            if (i != 2) {
                return;
            }
            yt4Var.j0(4);
        }
    }

    public final void k(boolean z) {
        yt4 yt4Var = this.a;
        yt4Var.getClass();
        try {
            wle wleVar = (wle) yt4Var.b;
            Parcel R = wleVar.R();
            int i = nwd.a;
            R.writeInt(z ? 1 : 0);
            wleVar.V(R, 22);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    public final void l(nq5 nq5Var) {
        yt4 yt4Var = this.a;
        c65 c65Var = new c65((Object) nq5Var, (byte) 6);
        yt4Var.getClass();
        try {
            wle wleVar = (wle) yt4Var.b;
            okd okdVar = new okd(c65Var, 0);
            Parcel R = wleVar.R();
            nwd.c(R, okdVar);
            wleVar.V(R, 96);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    public final void m(p32 p32Var) {
        yt4 yt4Var = this.a;
        c65 c65Var = new c65(this, p32Var);
        yt4Var.getClass();
        try {
            wle wleVar = (wle) yt4Var.b;
            okd okdVar = new okd(c65Var);
            Parcel R = wleVar.R();
            nwd.c(R, okdVar);
            wleVar.V(R, 30);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        yt4 yt4Var = this.a;
        yt4Var.getClass();
        try {
            wle wleVar = (wle) yt4Var.b;
            Parcel R = wleVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            wleVar.V(R, 39);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }
}

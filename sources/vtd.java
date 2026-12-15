// default package

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class vtd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lud b;
    public final /* synthetic */ int c;

    public /* synthetic */ vtd(lud ludVar, int i, byte b) {
        this.a = b;
        this.b = ludVar;
        this.c = i;
    }

    private final void a() {
        lud ludVar = this.b;
        sud sudVar = ludVar.c;
        sudVar.y = -1;
        sudVar.z = -1;
        sudVar.u = null;
        sudVar.v = null;
        sudVar.w = 0.0d;
        sudVar.j();
        sudVar.x = false;
        sudVar.A = null;
        sud sudVar2 = ludVar.c;
        sudVar2.G = (byte) 1;
        int i = this.c;
        synchronized (sudVar2.F) {
            Iterator it = ludVar.c.F.iterator();
            while (it.hasNext()) {
                ynd yndVar = ((cld) it.next()).a.e;
                if (yndVar != null) {
                    try {
                        mv2 mv2Var = new mv2(i, null, null);
                        nnd nndVar = (nnd) yndVar;
                        Parcel R = nndVar.R();
                        awd.c(R, mv2Var);
                        nndVar.V(R, 3);
                    } catch (RemoteException e) {
                        af1.m.a(e, "Unable to call %s on %s.", "onDisconnected", ynd.class.getSimpleName());
                    }
                }
            }
        }
        ludVar.c.h();
        sud sudVar3 = ludVar.c;
        oe6 oe6Var = v64.j0(sudVar3.g, sudVar3.l, "castDeviceControllerListenerKey").b;
        j7f.i(oe6Var, "Key must not be null");
        sudVar3.c(oe6Var, 8415);
    }

    private final void b() {
        lud ludVar = this.b;
        int i = this.c;
        sud sudVar = ludVar.c;
        if (i == 0) {
            sudVar.G = (byte) 2;
            sudVar.n = true;
            sudVar.o = true;
            synchronized (sudVar.F) {
                Iterator it = ludVar.c.F.iterator();
                while (it.hasNext()) {
                    ((cld) it.next()).a();
                }
            }
            return;
        }
        sudVar.G = (byte) 1;
        synchronized (sudVar.F) {
            Iterator it2 = ludVar.c.F.iterator();
            while (it2.hasNext()) {
                ynd yndVar = ((cld) it2.next()).a.e;
                if (yndVar != null) {
                    try {
                        mv2 mv2Var = new mv2(i, null, null);
                        nnd nndVar = (nnd) yndVar;
                        Parcel R = nndVar.R();
                        awd.c(R, mv2Var);
                        nndVar.V(R, 3);
                    } catch (RemoteException e) {
                        af1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", ynd.class.getSimpleName());
                    }
                }
            }
        }
        ludVar.c.h();
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                a();
                return;
            case 1:
                b();
                return;
            case 2:
                this.b.c.E.b(this.c);
                return;
            default:
                lud ludVar = this.b;
                sud sudVar = ludVar.c;
                sudVar.G = (byte) 3;
                int i = this.c;
                synchronized (sudVar.F) {
                    Iterator it = ludVar.c.F.iterator();
                    while (it.hasNext()) {
                        ynd yndVar = ((cld) it.next()).a.e;
                        if (yndVar != null) {
                            try {
                                nnd nndVar = (nnd) yndVar;
                                Parcel R = nndVar.R();
                                R.writeInt(i);
                                nndVar.V(R, 2);
                            } catch (RemoteException e) {
                                af1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", ynd.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}

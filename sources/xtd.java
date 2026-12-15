// default package

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xtd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nud b;
    public final /* synthetic */ int c;

    public /* synthetic */ xtd(nud nudVar, int i, byte b) {
        this.a = b;
        this.b = nudVar;
        this.c = i;
    }

    private final void a() {
        nud nudVar = this.b;
        uud uudVar = nudVar.c;
        uudVar.y = -1;
        uudVar.z = -1;
        uudVar.u = null;
        uudVar.v = null;
        uudVar.w = 0.0d;
        uudVar.j();
        uudVar.x = false;
        uudVar.A = null;
        uud uudVar2 = nudVar.c;
        uudVar2.G = (byte) 1;
        int i = this.c;
        synchronized (uudVar2.F) {
            Iterator it = nudVar.c.F.iterator();
            while (it.hasNext()) {
                aod aodVar = ((eld) it.next()).a.e;
                if (aodVar != null) {
                    try {
                        mv2 mv2Var = new mv2(i, null, null);
                        pnd pndVar = (pnd) aodVar;
                        Parcel R = pndVar.R();
                        cwd.c(R, mv2Var);
                        pndVar.V(R, 3);
                    } catch (RemoteException e) {
                        af1.m.a(e, "Unable to call %s on %s.", "onDisconnected", aod.class.getSimpleName());
                    }
                }
            }
        }
        nudVar.c.h();
        uud uudVar3 = nudVar.c;
        pe6 pe6Var = w64.j0(uudVar3.g, uudVar3.l, "castDeviceControllerListenerKey").b;
        l7f.i(pe6Var, "Key must not be null");
        uudVar3.c(pe6Var, 8415);
    }

    private final void b() {
        nud nudVar = this.b;
        int i = this.c;
        uud uudVar = nudVar.c;
        if (i == 0) {
            uudVar.G = (byte) 2;
            uudVar.n = true;
            uudVar.o = true;
            synchronized (uudVar.F) {
                Iterator it = nudVar.c.F.iterator();
                while (it.hasNext()) {
                    ((eld) it.next()).a();
                }
            }
            return;
        }
        uudVar.G = (byte) 1;
        synchronized (uudVar.F) {
            Iterator it2 = nudVar.c.F.iterator();
            while (it2.hasNext()) {
                aod aodVar = ((eld) it2.next()).a.e;
                if (aodVar != null) {
                    try {
                        mv2 mv2Var = new mv2(i, null, null);
                        pnd pndVar = (pnd) aodVar;
                        Parcel R = pndVar.R();
                        cwd.c(R, mv2Var);
                        pndVar.V(R, 3);
                    } catch (RemoteException e) {
                        af1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", aod.class.getSimpleName());
                    }
                }
            }
        }
        nudVar.c.h();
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
                nud nudVar = this.b;
                uud uudVar = nudVar.c;
                uudVar.G = (byte) 3;
                int i = this.c;
                synchronized (uudVar.F) {
                    Iterator it = nudVar.c.F.iterator();
                    while (it.hasNext()) {
                        aod aodVar = ((eld) it.next()).a.e;
                        if (aodVar != null) {
                            try {
                                pnd pndVar = (pnd) aodVar;
                                Parcel R = pndVar.R();
                                R.writeInt(i);
                                pndVar.V(R, 2);
                            } catch (RemoteException e) {
                                af1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", aod.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}

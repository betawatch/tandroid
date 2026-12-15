// default package

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ztd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pud b;
    public final /* synthetic */ int c;

    public /* synthetic */ ztd(pud pudVar, int i, byte b) {
        this.a = b;
        this.b = pudVar;
        this.c = i;
    }

    private final void a() {
        pud pudVar = this.b;
        wud wudVar = pudVar.c;
        wudVar.y = -1;
        wudVar.z = -1;
        wudVar.u = null;
        wudVar.v = null;
        wudVar.w = 0.0d;
        wudVar.j();
        wudVar.x = false;
        wudVar.A = null;
        wud wudVar2 = pudVar.c;
        wudVar2.G = (byte) 1;
        int i = this.c;
        synchronized (wudVar2.F) {
            Iterator it = pudVar.c.F.iterator();
            while (it.hasNext()) {
                cod codVar = ((gld) it.next()).a.e;
                if (codVar != null) {
                    try {
                        mv2 mv2Var = new mv2(i, null, null);
                        rnd rndVar = (rnd) codVar;
                        Parcel R = rndVar.R();
                        ewd.c(R, mv2Var);
                        rndVar.V(R, 3);
                    } catch (RemoteException e) {
                        af1.m.a(e, "Unable to call %s on %s.", "onDisconnected", cod.class.getSimpleName());
                    }
                }
            }
        }
        pudVar.c.h();
        wud wudVar3 = pudVar.c;
        re6 re6Var = w64.j0(wudVar3.g, wudVar3.l, "castDeviceControllerListenerKey").b;
        n7f.i(re6Var, "Key must not be null");
        wudVar3.c(re6Var, 8415);
    }

    private final void b() {
        pud pudVar = this.b;
        int i = this.c;
        wud wudVar = pudVar.c;
        if (i == 0) {
            wudVar.G = (byte) 2;
            wudVar.n = true;
            wudVar.o = true;
            synchronized (wudVar.F) {
                Iterator it = pudVar.c.F.iterator();
                while (it.hasNext()) {
                    ((gld) it.next()).a();
                }
            }
            return;
        }
        wudVar.G = (byte) 1;
        synchronized (wudVar.F) {
            Iterator it2 = pudVar.c.F.iterator();
            while (it2.hasNext()) {
                cod codVar = ((gld) it2.next()).a.e;
                if (codVar != null) {
                    try {
                        mv2 mv2Var = new mv2(i, null, null);
                        rnd rndVar = (rnd) codVar;
                        Parcel R = rndVar.R();
                        ewd.c(R, mv2Var);
                        rndVar.V(R, 3);
                    } catch (RemoteException e) {
                        af1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", cod.class.getSimpleName());
                    }
                }
            }
        }
        pudVar.c.h();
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
                pud pudVar = this.b;
                wud wudVar = pudVar.c;
                wudVar.G = (byte) 3;
                int i = this.c;
                synchronized (wudVar.F) {
                    Iterator it = pudVar.c.F.iterator();
                    while (it.hasNext()) {
                        cod codVar = ((gld) it.next()).a.e;
                        if (codVar != null) {
                            try {
                                rnd rndVar = (rnd) codVar;
                                Parcel R = rndVar.R();
                                R.writeInt(i);
                                rndVar.V(R, 2);
                            } catch (RemoteException e) {
                                af1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", cod.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}

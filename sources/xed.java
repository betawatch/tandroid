// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xed extends kgd {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ xha n;

    public xed(xha xhaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = xhaVar;
    }

    @Override // kgd
    public final void b() {
        zed zedVar = (zed) this.n.b;
        zedVar.n = (IInterface) zedVar.i.a(this.h);
        igd igdVar = zedVar.b;
        int i = 0;
        igdVar.b("linkToDeath", new Object[0]);
        try {
            zedVar.n.asBinder().linkToDeath(zedVar.k, 0);
        } catch (RemoteException e) {
            igdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        zedVar.g = false;
        ArrayList arrayList = zedVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        zedVar.d.clear();
    }
}

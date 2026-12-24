// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zrd extends mtd {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ nra n;

    public zrd(nra nraVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = nraVar;
    }

    @Override // mtd
    public final void b() {
        bsd bsdVar = (bsd) this.n.b;
        bsdVar.n = (IInterface) bsdVar.i.a(this.h);
        ktd ktdVar = bsdVar.b;
        int i = 0;
        ktdVar.b("linkToDeath", new Object[0]);
        try {
            bsdVar.n.asBinder().linkToDeath(bsdVar.k, 0);
        } catch (RemoteException e) {
            ktdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        bsdVar.g = false;
        ArrayList arrayList = bsdVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        bsdVar.d.clear();
    }
}

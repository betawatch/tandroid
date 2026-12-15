// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zed extends mgd {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ zha n;

    public zed(zha zhaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = zhaVar;
    }

    @Override // mgd
    public final void b() {
        bfd bfdVar = (bfd) this.n.b;
        bfdVar.n = (IInterface) bfdVar.i.a(this.h);
        kgd kgdVar = bfdVar.b;
        int i = 0;
        kgdVar.b("linkToDeath", new Object[0]);
        try {
            bfdVar.n.asBinder().linkToDeath(bfdVar.k, 0);
        } catch (RemoteException e) {
            kgdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        bfdVar.g = false;
        ArrayList arrayList = bfdVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        bfdVar.d.clear();
    }
}

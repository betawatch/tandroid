// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zcg extends meg {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ pca n;

    public zcg(pca pcaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = pcaVar;
    }

    @Override // meg
    public final void b() {
        bdg bdgVar = (bdg) this.n.b;
        bdgVar.n = (IInterface) bdgVar.i.a(this.h);
        keg kegVar = bdgVar.b;
        int i = 0;
        kegVar.b("linkToDeath", new Object[0]);
        try {
            bdgVar.n.asBinder().linkToDeath(bdgVar.k, 0);
        } catch (RemoteException e) {
            kegVar.a(e, "linkToDeath failed", new Object[0]);
        }
        bdgVar.g = false;
        ArrayList arrayList = bdgVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        bdgVar.d.clear();
    }
}

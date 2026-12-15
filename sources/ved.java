// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ved extends igd {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ wha n;

    public ved(wha whaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = whaVar;
    }

    @Override // igd
    public final void b() {
        xed xedVar = (xed) this.n.b;
        xedVar.n = (IInterface) xedVar.i.a(this.h);
        ggd ggdVar = xedVar.b;
        int i = 0;
        ggdVar.b("linkToDeath", new Object[0]);
        try {
            xedVar.n.asBinder().linkToDeath(xedVar.k, 0);
        } catch (RemoteException e) {
            ggdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        xedVar.g = false;
        ArrayList arrayList = xedVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        xedVar.d.clear();
    }
}

// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vcg extends ieg {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ c8a n;

    public vcg(c8a c8aVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = c8aVar;
    }

    @Override // ieg
    public final void b() {
        xcg xcgVar = (xcg) this.n.b;
        xcgVar.n = (IInterface) xcgVar.i.a(this.h);
        geg gegVar = xcgVar.b;
        int i = 0;
        gegVar.b("linkToDeath", new Object[0]);
        try {
            xcgVar.n.asBinder().linkToDeath(xcgVar.k, 0);
        } catch (RemoteException e) {
            gegVar.a(e, "linkToDeath failed", new Object[0]);
        }
        xcgVar.g = false;
        ArrayList arrayList = xcgVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        xcgVar.d.clear();
    }
}

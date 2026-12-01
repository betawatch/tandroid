// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class x3e implements ServiceConnection {
    public final int a;
    public final /* synthetic */ sg0 b;

    public x3e(sg0 sg0Var, int i) {
        this.b = sg0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        sg0 sg0Var = this.b;
        if (iBinder == null) {
            sg0Var.z();
            return;
        }
        synchronized (sg0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            sg0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof rfd)) ? new rfd(iBinder) : (rfd) queryLocalInterface;
        }
        sg0 sg0Var2 = this.b;
        int i = this.a;
        pge pgeVar = new pge(sg0Var2, 0, null);
        bmd bmdVar = sg0Var2.k;
        bmdVar.sendMessage(bmdVar.obtainMessage(7, i, -1, pgeVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        sg0 sg0Var = this.b;
        synchronized (sg0Var.m) {
            sg0Var.n = null;
        }
        sg0 sg0Var2 = this.b;
        int i = this.a;
        bmd bmdVar = sg0Var2.k;
        bmdVar.sendMessage(bmdVar.obtainMessage(6, i, 1));
    }
}

// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vke implements ServiceConnection {
    public final int a;
    public final /* synthetic */ dj0 b;

    public vke(dj0 dj0Var, int i) {
        this.b = dj0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        dj0 dj0Var = this.b;
        if (iBinder == null) {
            dj0Var.z();
            return;
        }
        synchronized (dj0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            dj0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof uwd)) ? new uwd(iBinder) : (uwd) queryLocalInterface;
        }
        dj0 dj0Var2 = this.b;
        int i = this.a;
        lxe lxeVar = new lxe(dj0Var2, 0, null);
        z2e z2eVar = dj0Var2.k;
        z2eVar.sendMessage(z2eVar.obtainMessage(7, i, -1, lxeVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        dj0 dj0Var = this.b;
        synchronized (dj0Var.m) {
            dj0Var.n = null;
        }
        dj0 dj0Var2 = this.b;
        int i = this.a;
        z2e z2eVar = dj0Var2.k;
        z2eVar.sendMessage(z2eVar.obtainMessage(6, i, 1));
    }
}

// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class v4e implements ServiceConnection {
    public final int a;
    public final /* synthetic */ fh0 b;

    public v4e(fh0 fh0Var, int i) {
        this.b = fh0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        fh0 fh0Var = this.b;
        if (iBinder == null) {
            fh0Var.z();
            return;
        }
        synchronized (fh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            fh0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof pgd)) ? new pgd(iBinder) : (pgd) queryLocalInterface;
        }
        fh0 fh0Var2 = this.b;
        int i = this.a;
        nhe nheVar = new nhe(fh0Var2, 0, null);
        and andVar = fh0Var2.k;
        andVar.sendMessage(andVar.obtainMessage(7, i, -1, nheVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        fh0 fh0Var = this.b;
        synchronized (fh0Var.m) {
            fh0Var.n = null;
        }
        fh0 fh0Var2 = this.b;
        int i = this.a;
        and andVar = fh0Var2.k;
        andVar.sendMessage(andVar.obtainMessage(6, i, 1));
    }
}

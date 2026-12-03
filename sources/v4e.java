// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class v4e implements ServiceConnection {
    public final int a;
    public final /* synthetic */ gh0 b;

    public v4e(gh0 gh0Var, int i) {
        this.b = gh0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        gh0 gh0Var = this.b;
        if (iBinder == null) {
            gh0Var.z();
            return;
        }
        synchronized (gh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            gh0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof pgd)) ? new pgd(iBinder) : (pgd) queryLocalInterface;
        }
        gh0 gh0Var2 = this.b;
        int i = this.a;
        nhe nheVar = new nhe(gh0Var2, 0, null);
        and andVar = gh0Var2.k;
        andVar.sendMessage(andVar.obtainMessage(7, i, -1, nheVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        gh0 gh0Var = this.b;
        synchronized (gh0Var.m) {
            gh0Var.n = null;
        }
        gh0 gh0Var2 = this.b;
        int i = this.a;
        and andVar = gh0Var2.k;
        andVar.sendMessage(andVar.obtainMessage(6, i, 1));
    }
}

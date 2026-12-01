// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class w3e implements ServiceConnection {
    public final int a;
    public final /* synthetic */ sg0 b;

    public w3e(sg0 sg0Var, int i) {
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
            sg0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof qfd)) ? new qfd(iBinder) : (qfd) queryLocalInterface;
        }
        sg0 sg0Var2 = this.b;
        int i = this.a;
        oge ogeVar = new oge(sg0Var2, 0, null);
        amd amdVar = sg0Var2.k;
        amdVar.sendMessage(amdVar.obtainMessage(7, i, -1, ogeVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        sg0 sg0Var = this.b;
        synchronized (sg0Var.m) {
            sg0Var.n = null;
        }
        sg0 sg0Var2 = this.b;
        int i = this.a;
        amd amdVar = sg0Var2.k;
        amdVar.sendMessage(amdVar.obtainMessage(6, i, 1));
    }
}

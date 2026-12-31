// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z6h implements ServiceConnection {
    public final int a;
    public final /* synthetic */ bi0 b;

    public z6h(bi0 bi0Var, int i) {
        this.b = bi0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        bi0 bi0Var = this.b;
        if (iBinder == null) {
            bi0Var.z();
            return;
        }
        synchronized (bi0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            bi0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof ajg)) ? new ajg(iBinder) : (ajg) queryLocalInterface;
        }
        bi0 bi0Var2 = this.b;
        int i = this.a;
        qjh qjhVar = new qjh(bi0Var2, 0, null);
        gpg gpgVar = bi0Var2.k;
        gpgVar.sendMessage(gpgVar.obtainMessage(7, i, -1, qjhVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        bi0 bi0Var = this.b;
        synchronized (bi0Var.m) {
            bi0Var.n = null;
        }
        bi0 bi0Var2 = this.b;
        int i = this.a;
        gpg gpgVar = bi0Var2.k;
        gpgVar.sendMessage(gpgVar.obtainMessage(6, i, 1));
    }
}

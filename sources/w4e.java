// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class w4e implements ServiceConnection {
    public final int a;
    public final /* synthetic */ fh0 b;

    public w4e(fh0 fh0Var, int i) {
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
            fh0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof qgd)) ? new qgd(iBinder) : (qgd) queryLocalInterface;
        }
        fh0 fh0Var2 = this.b;
        int i = this.a;
        ohe oheVar = new ohe(fh0Var2, 0, null);
        bnd bndVar = fh0Var2.k;
        bndVar.sendMessage(bndVar.obtainMessage(7, i, -1, oheVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        fh0 fh0Var = this.b;
        synchronized (fh0Var.m) {
            fh0Var.n = null;
        }
        fh0 fh0Var2 = this.b;
        int i = this.a;
        bnd bndVar = fh0Var2.k;
        bndVar.sendMessage(bndVar.obtainMessage(6, i, 1));
    }
}

// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xbe extends rhd {
    public final IBinder g;
    public final /* synthetic */ kh0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xbe(kh0 kh0Var, int i, IBinder iBinder, Bundle bundle) {
        super(kh0Var, i, bundle);
        this.h = kh0Var;
        this.g = iBinder;
    }

    @Override // rhd
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            r4f.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            kh0 kh0Var = this.h;
            String l = kh0Var.l();
            n59 n59Var = kh0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = kh0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = kh0Var.b(iBinder);
            if (b == null || !(kh0Var.y(2, 4, b) || kh0Var.y(3, 4, b))) {
                return false;
            }
            kh0Var.z = null;
            Bundle g = kh0Var.g();
            if (n59Var == null) {
                return true;
            }
            ((j45) n59Var.b).onConnected(g);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // rhd
    public final void b(wu2 wu2Var) {
        kh0 kh0Var = this.h;
        he9 he9Var = kh0Var.u;
        if (he9Var != null) {
            ((k45) he9Var.b).onConnectionFailed(wu2Var);
        }
        kh0Var.s(wu2Var);
    }
}

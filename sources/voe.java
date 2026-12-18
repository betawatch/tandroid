// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class voe extends xud {
    public final IBinder g;
    public final /* synthetic */ di0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public voe(di0 di0Var, int i, IBinder iBinder, Bundle bundle) {
        super(di0Var, i, bundle);
        this.h = di0Var;
        this.g = iBinder;
    }

    @Override // xud
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            mif.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            di0 di0Var = this.h;
            String l = di0Var.l();
            grd grdVar = di0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = di0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = di0Var.b(iBinder);
            if (b == null || !(di0Var.y(2, 4, b) || di0Var.y(3, 4, b))) {
                return false;
            }
            di0Var.z = null;
            Bundle g = di0Var.g();
            if (grdVar == null) {
                return true;
            }
            ((wa5) grdVar.b).onConnected(g);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // xud
    public final void b(sw2 sw2Var) {
        di0 di0Var = this.h;
        zzb zzbVar = di0Var.u;
        if (zzbVar != null) {
            ((xa5) zzbVar.b).onConnectionFailed(sw2Var);
        }
        di0Var.s(sw2Var);
    }
}

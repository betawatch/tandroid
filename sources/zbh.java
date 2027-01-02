// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zbh extends dig {
    public final IBinder g;
    public final /* synthetic */ ai0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zbh(ai0 ai0Var, int i, IBinder iBinder, Bundle bundle) {
        super(ai0Var, i, bundle);
        this.h = ai0Var;
        this.g = iBinder;
    }

    @Override // dig
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            c7i.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            ai0 ai0Var = this.h;
            String l = ai0Var.l();
            pqf pqfVar = ai0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = ai0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = ai0Var.b(iBinder);
            if (b == null || !(ai0Var.y(2, 4, b) || ai0Var.y(3, 4, b))) {
                return false;
            }
            ai0Var.z = null;
            Bundle g = ai0Var.g();
            if (pqfVar == null) {
                return true;
            }
            ((g35) pqfVar.b).onConnected(g);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // dig
    public final void b(ks2 ks2Var) {
        ai0 ai0Var = this.h;
        abb abbVar = ai0Var.u;
        if (abbVar != null) {
            ((h35) abbVar.b).onConnectionFailed(ks2Var);
        }
        ai0Var.s(ks2Var);
    }
}

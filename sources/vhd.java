// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vhd extends h55 {
    public final uhd F;

    public vhd(Context context, Looper looper, rg4 rg4Var, uhd uhdVar, n55 n55Var, o55 o55Var) {
        super(68, rg4Var, n55Var, o55Var, context, looper);
        uhdVar = uhdVar == null ? uhd.c : uhdVar;
        vec vecVar = new vec((byte) 10, false);
        vecVar.b = Boolean.FALSE;
        uhd uhdVar2 = uhd.c;
        uhdVar.getClass();
        vecVar.b = Boolean.valueOf(uhdVar.a);
        vecVar.c = uhdVar.b;
        vecVar.c = phd.a();
        this.F = new uhd(vecVar);
    }

    @Override // qh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof xhd ? (xhd) queryLocalInterface : new xhd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // qh0
    public final Bundle h() {
        uhd uhdVar = this.F;
        uhdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", uhdVar.a);
        bundle.putString("log_session_id", uhdVar.b);
        return bundle;
    }

    @Override // qh0
    public final int i() {
        return 12800000;
    }

    @Override // qh0
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // qh0
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}

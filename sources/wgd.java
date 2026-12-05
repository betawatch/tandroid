// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wgd extends w35 {
    public final vgd F;

    public wgd(Context context, Looper looper, jg4 jg4Var, vgd vgdVar, d45 d45Var, e45 e45Var) {
        super(68, jg4Var, d45Var, e45Var, context, looper);
        vgdVar = vgdVar == null ? vgd.c : vgdVar;
        dkb dkbVar = new dkb((byte) 12, false);
        dkbVar.b = Boolean.FALSE;
        vgd vgdVar2 = vgd.c;
        vgdVar.getClass();
        dkbVar.b = Boolean.valueOf(vgdVar.a);
        dkbVar.c = vgdVar.b;
        dkbVar.c = qgd.a();
        this.F = new vgd(dkbVar);
    }

    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof ygd ? (ygd) queryLocalInterface : new ygd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // gh0
    public final Bundle h() {
        vgd vgdVar = this.F;
        vgdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", vgdVar.a);
        bundle.putString("log_session_id", vgdVar.b);
        return bundle;
    }

    @Override // gh0
    public final int i() {
        return 12800000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}

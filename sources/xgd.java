// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xgd extends h55 {
    public final ssb F;

    public xgd(Context context, Looper looper, qg4 qg4Var, ssb ssbVar, n55 n55Var, o55 o55Var) {
        super(ru7.s4, qg4Var, n55Var, o55Var, context, looper);
        this.F = ssbVar;
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof pgd ? (pgd) queryLocalInterface : new pgd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // rh0
    public final hb4[] f() {
        return rrd.c;
    }

    @Override // rh0
    public final Bundle h() {
        ssb ssbVar = this.F;
        ssbVar.getClass();
        Bundle bundle = new Bundle();
        String str = ssbVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // rh0
    public final int i() {
        return 203400000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // rh0
    public final boolean p() {
        return true;
    }
}

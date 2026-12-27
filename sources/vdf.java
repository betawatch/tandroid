// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vdf extends rb5 {
    public final nmd F;

    public vdf(Context context, Looper looper, sl4 sl4Var, nmd nmdVar, xb5 xb5Var, yb5 yb5Var) {
        super(q28.s4, sl4Var, xb5Var, yb5Var, context, looper);
        this.F = nmdVar;
    }

    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof ldf ? (ldf) queryLocalInterface : new ldf(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // aj0
    public final hg4[] f() {
        return oof.c;
    }

    @Override // aj0
    public final Bundle h() {
        nmd nmdVar = this.F;
        nmdVar.getClass();
        Bundle bundle = new Bundle();
        String str = nmdVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // aj0
    public final int i() {
        return 203400000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // aj0
    public final boolean p() {
        return true;
    }
}

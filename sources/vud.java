// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vud extends vb5 {
    public final l3c F;

    public vud(Context context, Looper looper, yl4 yl4Var, l3c l3cVar, bc5 bc5Var, cc5 cc5Var) {
        super(v28.s4, yl4Var, bc5Var, cc5Var, context, looper);
        this.F = l3cVar;
    }

    @Override // dj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof lud ? (lud) queryLocalInterface : new lud(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // dj0
    public final ng4[] f() {
        return m5e.c;
    }

    @Override // dj0
    public final Bundle h() {
        l3c l3cVar = this.F;
        l3cVar.getClass();
        Bundle bundle = new Bundle();
        String str = l3cVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // dj0
    public final int i() {
        return 203400000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // dj0
    public final boolean p() {
        return true;
    }
}

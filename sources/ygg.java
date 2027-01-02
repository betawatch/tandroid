// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ygg extends a35 {
    public final lre F;

    public ygg(Context context, Looper looper, ee4 ee4Var, lre lreVar, g35 g35Var, h35 h35Var) {
        super(jq7.s4, ee4Var, g35Var, h35Var, context, looper);
        this.F = lreVar;
    }

    @Override // ai0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof qgg ? (qgg) queryLocalInterface : new qgg(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // ai0
    public final a94[] f() {
        return nrg.c;
    }

    @Override // ai0
    public final Bundle h() {
        lre lreVar = this.F;
        lreVar.getClass();
        Bundle bundle = new Bundle();
        String str = lreVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // ai0
    public final int i() {
        return 203400000;
    }

    @Override // ai0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // ai0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // ai0
    public final boolean p() {
        return true;
    }
}

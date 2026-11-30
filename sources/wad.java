// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wad extends a15 {
    public final ymb F;

    public wad(Context context, Looper looper, f0c f0cVar, ymb ymbVar, h15 h15Var, i15 i15Var) {
        super(ep7.s4, h15Var, i15Var, f0cVar, context, looper);
        this.F = ymbVar;
    }

    @Override // hg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof oad ? (oad) queryLocalInterface : new oad(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // hg0
    public final j94[] f() {
        return jld.c;
    }

    @Override // hg0
    public final Bundle h() {
        ymb ymbVar = this.F;
        ymbVar.getClass();
        Bundle bundle = new Bundle();
        String str = ymbVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // hg0
    public final int i() {
        return 203400000;
    }

    @Override // hg0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // hg0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // hg0
    public final boolean p() {
        return true;
    }
}

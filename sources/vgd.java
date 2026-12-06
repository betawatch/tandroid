// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vgd extends c45 {
    public final Bundle F;

    public vgd(ng4 ng4Var, j45 j45Var, k45 k45Var, Context context, Looper looper) {
        super(212, ng4Var, j45Var, k45Var, context, looper);
        this.F = new Bundle();
    }

    @Override // kh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof phd ? (phd) queryLocalInterface : new phd(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override // kh0
    public final eb4[] f() {
        return jrd.b;
    }

    @Override // kh0
    public final Bundle h() {
        return this.F;
    }

    @Override // kh0
    public final int i() {
        return 17895000;
    }

    @Override // kh0
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // kh0
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // kh0
    public final boolean p() {
        return true;
    }

    @Override // kh0
    public final boolean x() {
        return true;
    }
}

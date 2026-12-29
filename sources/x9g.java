// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class x9g extends q75 {
    public final Bundle F;

    public x9g(bi4 bi4Var, x75 x75Var, y75 y75Var, Context context, Looper looper) {
        super(ex7.p3, bi4Var, x75Var, y75Var, context, looper);
        this.F = new Bundle();
    }

    @Override // hi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof rag ? (rag) queryLocalInterface : new rag(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override // hi0
    public final tc4[] f() {
        return gkg.b;
    }

    @Override // hi0
    public final Bundle h() {
        return this.F;
    }

    @Override // hi0
    public final int i() {
        return 17895000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // hi0
    public final boolean p() {
        return true;
    }

    @Override // hi0
    public final boolean x() {
        return true;
    }
}

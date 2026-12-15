// default package

import android.content.Context;
import android.os.Bundle;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yhd extends pgd implements f65, g65 {
    public static final ay5 l = did.a;
    public final Context c;
    public final ai9 d;
    public final ay5 e;
    public final Set f;
    public final gh4 i;
    public iua j;
    public mhd k;

    public yhd(Context context, ai9 ai9Var, gh4 gh4Var) {
        super((byte) 1);
        this.c = context;
        this.d = ai9Var;
        this.i = gh4Var;
        this.f = (Set) gh4Var.b;
        this.e = l;
    }

    @Override // pgd
    public final void U(sid sidVar) {
        this.d.post(new l1e((Object) this, (Object) sidVar, false, (byte) 13));
    }

    @Override // f65
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override // g65
    public final void onConnectionFailed(mv2 mv2Var) {
        this.k.b(mv2Var);
    }

    @Override // f65
    public final void onConnectionSuspended(int i) {
        mhd mhdVar = this.k;
        khd khdVar = (khd) mhdVar.f.s.get(mhdVar.b);
        if (khdVar != null) {
            if (khdVar.k) {
                khdVar.k(new mv2(17, null, null));
            } else {
                khdVar.onConnectionSuspended(i);
            }
        }
    }
}

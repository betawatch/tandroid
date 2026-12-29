// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xka implements bc1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public xka(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // bc1
    public final void D(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof isb)) {
            if (this.b != null) {
                nm.h3(new wka(this, b));
                return;
            }
            return;
        }
        isb isbVar = (isb) tLObject;
        boolean z = isbVar.password_pending;
        SessionsActivity sessionsActivity = this.c;
        if (z) {
            sessionsActivity.e.add(0, isbVar);
            sessionsActivity.Y = 4;
            sessionsActivity.x0(false);
        } else {
            sessionsActivity.d.add(0, isbVar);
        }
        sessionsActivity.z0();
        sessionsActivity.a.f();
        sessionsActivity.r.m(0L, this.a, 11);
    }

    @Override // bc1
    public final boolean T(String str, ub1 ub1Var) {
        this.a = null;
        this.b = null;
        nm.i3(new uka((Object) this, (Object) str, (Object) ub1Var, (byte) 1), 750L);
        return true;
    }

    @Override // bc1
    public final String q0() {
        return null;
    }

    @Override // bc1
    public final void onDismiss() {
    }

    @Override // bc1
    public final void N0(yp7 yp7Var) {
    }
}

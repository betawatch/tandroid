// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wia implements vb1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public wia(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // vb1
    public final void C(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                bm.f3(new via(this, b));
                return;
            }
            return;
        }
        TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
        boolean z = tL_authorization.password_pending;
        SessionsActivity sessionsActivity = this.c;
        if (z) {
            sessionsActivity.e.add(0, tL_authorization);
            sessionsActivity.V = 4;
            sessionsActivity.p0(false);
        } else {
            sessionsActivity.d.add(0, tL_authorization);
        }
        sessionsActivity.r0();
        sessionsActivity.a.f();
        sessionsActivity.r.m(0L, this.a, 11);
    }

    @Override // vb1
    public final boolean L(String str, ob1 ob1Var) {
        this.a = null;
        this.b = null;
        bm.g3(new zt9(this, str, ob1Var, (byte) 19), 750L);
        return true;
    }

    @Override // vb1
    public final String c0() {
        return null;
    }

    @Override // vb1
    public final void onDismiss() {
    }

    @Override // vb1
    public final void w0(eo7 eo7Var) {
    }
}

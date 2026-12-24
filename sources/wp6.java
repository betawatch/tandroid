// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wp6 implements q0b {
    public final /* synthetic */ eq6 a;

    public wp6(eq6 eq6Var) {
        this.a = eq6Var;
    }

    @Override // q0b
    public final void c0() {
        eq6 eq6Var = this.a;
        xp6 xp6Var = eq6Var.U0;
        int X = xp6Var == null ? 0 : xp6Var.X(8);
        eq6Var.V0.setText(xo6.G(X, "LocationStories", new Object[0]));
        up6 up6Var = eq6Var.T;
        boolean z = X > 0;
        if (up6Var.d0 != z) {
            up6Var.d0 = z;
            up6Var.f();
            eq6Var.U.C0(0, cn.M(200.0f), null);
        }
    }

    @Override // q0b
    public final uo9 d() {
        return this.a.U;
    }

    @Override // q0b
    public final TLRPC.Chat e() {
        return null;
    }

    @Override // q0b
    public final boolean e0() {
        return false;
    }

    @Override // q0b
    public final boolean h(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // q0b
    public final boolean x() {
        return true;
    }

    @Override // q0b
    public final void N() {
    }
}

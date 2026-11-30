// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ve6 implements nla {
    public final /* synthetic */ df6 a;

    public ve6(df6 df6Var) {
        this.a = df6Var;
    }

    @Override // nla
    public final void U() {
        df6 df6Var = this.a;
        we6 we6Var = df6Var.R0;
        int W = we6Var == null ? 0 : we6Var.W(8);
        df6Var.S0.setText(xd6.G(W, "LocationStories", new Object[0]));
        te6 te6Var = df6Var.Q;
        boolean z = W > 0;
        if (te6Var.a0 != z) {
            te6Var.a0 = z;
            te6Var.f();
            df6Var.R.z0(0, hl.M(200.0f), null);
        }
    }

    @Override // nla
    public final boolean W() {
        return false;
    }

    @Override // nla
    public final ra9 d() {
        return this.a.R;
    }

    @Override // nla
    public final TLRPC.Chat e() {
        return null;
    }

    @Override // nla
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // nla
    public final boolean t() {
        return true;
    }

    @Override // nla
    public final void H() {
    }
}

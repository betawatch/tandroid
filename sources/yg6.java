// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yg6 implements roa {
    public final /* synthetic */ gh6 a;

    public yg6(gh6 gh6Var) {
        this.a = gh6Var;
    }

    @Override // roa
    public final void W() {
        gh6 gh6Var = this.a;
        zg6 zg6Var = gh6Var.R0;
        int Y = zg6Var == null ? 0 : zg6Var.Y(8);
        gh6Var.S0.setText(ag6.G(Y, "LocationStories", new Object[0]));
        wg6 wg6Var = gh6Var.Q;
        boolean z = Y > 0;
        if (wg6Var.a0 != z) {
            wg6Var.a0 = z;
            wg6Var.f();
            gh6Var.R.A0(0, pl.M(200.0f), null);
        }
    }

    @Override // roa
    public final boolean Y() {
        return false;
    }

    @Override // roa
    public final td9 e() {
        return this.a.R;
    }

    @Override // roa
    public final TLRPC.Chat f() {
        return null;
    }

    @Override // roa
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // roa
    public final boolean u() {
        return true;
    }

    @Override // roa
    public final void K() {
    }
}

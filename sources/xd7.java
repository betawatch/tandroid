// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xd7 implements toa {
    public final /* synthetic */ ge7 a;

    public xd7(ge7 ge7Var) {
        this.a = ge7Var;
    }

    @Override // toa
    public final void F1(Location location) {
        ge7 ge7Var = this.a;
        TLRPC.User user = ge7Var.A0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        ge7Var.D0 = location;
        ge7Var.T(true, user, ge7Var.v0, "");
    }

    @Override // toa
    public final void p1() {
        this.a.Q();
    }
}

// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x57 implements rea {
    public final /* synthetic */ g67 a;

    public x57(g67 g67Var) {
        this.a = g67Var;
    }

    @Override // rea
    public final void L() {
        this.a.Q();
    }

    @Override // rea
    public final void O(Location location) {
        g67 g67Var = this.a;
        TLRPC.User user = g67Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        g67Var.A0 = location;
        g67Var.T(true, user, g67Var.s0, "");
    }
}

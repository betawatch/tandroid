// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh2 implements hp6, f3a {
    public final /* synthetic */ yh2 a;

    public /* synthetic */ wh2(yh2 yh2Var) {
        this.a = yh2Var;
    }

    @Override // f3a
    public final boolean A1(int i) {
        return true;
    }

    @Override // f3a
    public final vn6 D0() {
        return null;
    }

    @Override // f3a
    public final vn6 W0() {
        return null;
    }

    @Override // hp6
    public final boolean c(ip6 ip6Var, boolean z) {
        int intValue = ((Integer) ip6Var.getTag()).intValue();
        yh2 yh2Var = this.a;
        TLObject E = yh2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return yh2Var.E.j0((TLRPC.ChannelParticipant) E, !z, ip6Var);
    }

    @Override // f3a
    public final void o(int i) {
        yh2 yh2Var = this.a;
        zh2 zh2Var = yh2Var.E;
        if (yh2Var.h.e()) {
            return;
        }
        int i2 = yh2Var.r;
        yh2Var.f();
        if (yh2Var.r > i2) {
            zh2Var.D0(i2);
        }
        if (yh2Var.s || yh2Var.r != 0 || i == 0) {
            return;
        }
        zh2Var.b.e(false, true);
    }

    @Override // f3a
    public final void X1(ArrayList arrayList) {
    }
}

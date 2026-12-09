// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh2 implements ip6, o3a {
    public final /* synthetic */ zh2 a;

    public /* synthetic */ xh2(zh2 zh2Var) {
        this.a = zh2Var;
    }

    @Override // o3a
    public final boolean D1(int i) {
        return true;
    }

    @Override // o3a
    public final wn6 E0() {
        return null;
    }

    @Override // o3a
    public final wn6 Z0() {
        return null;
    }

    @Override // ip6
    public final boolean c(jp6 jp6Var, boolean z) {
        int intValue = ((Integer) jp6Var.getTag()).intValue();
        zh2 zh2Var = this.a;
        TLObject E = zh2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return zh2Var.E.i0((TLRPC.ChannelParticipant) E, !z, jp6Var);
    }

    @Override // o3a
    public final void p(int i) {
        zh2 zh2Var = this.a;
        ai2 ai2Var = zh2Var.E;
        if (zh2Var.h.e()) {
            return;
        }
        int i2 = zh2Var.r;
        zh2Var.f();
        if (zh2Var.r > i2) {
            ai2Var.C0(i2);
        }
        if (zh2Var.s || zh2Var.r != 0 || i == 0) {
            return;
        }
        ai2Var.b.e(false, true);
    }

    @Override // o3a
    public final void Y1(ArrayList arrayList) {
    }
}

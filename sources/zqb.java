// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class zqb extends an9 {
    public final /* synthetic */ arb c;

    public zqb(arb arbVar) {
        this.c = arbVar;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 2;
    }

    @Override // gn9
    public final int b() {
        return this.c.l1.size() + 2;
    }

    @Override // gn9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        boolean z;
        arb arbVar = this.c;
        int i2 = arbVar.k1;
        if (co9Var.f == 2) {
            trb trbVar = (trb) co9Var.a;
            trbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) arbVar.l1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                trbVar.setUser(ztc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                trbVar.setUser(ep7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                trbVar.a(0, ep7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                trbVar.a(0, ep7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            trbVar.f.setVisibility(8);
            trbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = arbVar.m1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? ztc.h(arbVar.k1).e() : gl3.m(inputPeer2)) != (z2 ? ztc.h(arbVar.k1).e() : gl3.m(inputPeer))) {
                    z = false;
                    trbVar.c(z, false);
                    trbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            trbVar.c(z, false);
            trbVar.setDivider(i != b() - 1);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        arb arbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(arbVar.getContext());
            view.setLayoutParams(new on9(-1, i == 0 ? (cm.q.y + cm.m) - cm.M(306.0f) : cm.M(54.0f)));
        } else {
            view = new trb(arbVar.getContext(), arbVar.K0);
        }
        return new lm9(view);
    }
}

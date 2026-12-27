// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class wrb extends on9 {
    public final /* synthetic */ xrb c;

    public wrb(xrb xrbVar) {
        this.c = xrbVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 2;
    }

    @Override // un9
    public final int b() {
        return this.c.l1.size() + 2;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        boolean z;
        xrb xrbVar = this.c;
        int i2 = xrbVar.k1;
        if (qo9Var.f == 2) {
            psb psbVar = (psb) qo9Var.a;
            psbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) xrbVar.l1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                psbVar.setUser(aee.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                psbVar.setUser(wp7.w1(i2).b2(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                psbVar.a(0, wp7.w1(i2).O0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                psbVar.a(0, wp7.w1(i2).O0(Long.valueOf(inputPeer.channel_id)));
            }
            psbVar.f.setVisibility(8);
            psbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = xrbVar.m1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? aee.h(xrbVar.k1).e() : cm3.m(inputPeer2)) != (z2 ? aee.h(xrbVar.k1).e() : cm3.m(inputPeer))) {
                    z = false;
                    psbVar.c(z, false);
                    psbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            psbVar.c(z, false);
            psbVar.setDivider(i != b() - 1);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        xrb xrbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(xrbVar.getContext());
            view.setLayoutParams(new co9(-1, i == 0 ? (an.q.y + an.m) - an.M(306.0f) : an.M(54.0f)));
        } else {
            view = new psb(xrbVar.getContext(), xrbVar.K0);
        }
        return new zm9(view);
    }
}

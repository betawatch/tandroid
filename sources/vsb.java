// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class vsb extends no9 {
    public final /* synthetic */ wsb c;

    public vsb(wsb wsbVar) {
        this.c = wsbVar;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 2;
    }

    @Override // to9
    public final int b() {
        return this.c.l1.size() + 2;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        wsb wsbVar = this.c;
        int i2 = wsbVar.k1;
        if (pp9Var.f == 2) {
            otb otbVar = (otb) pp9Var.a;
            otbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) wsbVar.l1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                otbVar.setUser(mfe.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                otbVar.setUser(kq7.w1(i2).b2(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                otbVar.a(0, kq7.w1(i2).O0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                otbVar.a(0, kq7.w1(i2).O0(Long.valueOf(inputPeer.channel_id)));
            }
            otbVar.f.setVisibility(8);
            otbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = wsbVar.m1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? mfe.h(wsbVar.k1).e() : dm3.m(inputPeer2)) != (z2 ? mfe.h(wsbVar.k1).e() : dm3.m(inputPeer))) {
                    z = false;
                    otbVar.c(z, false);
                    otbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            otbVar.c(z, false);
            otbVar.setDivider(i != b() - 1);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        wsb wsbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(wsbVar.getContext());
            view.setLayoutParams(new bp9(-1, i == 0 ? (an.q.y + an.m) - an.M(306.0f) : an.M(54.0f)));
        } else {
            view = new otb(wsbVar.getContext(), wsbVar.K0);
        }
        return new yn9(view);
    }
}

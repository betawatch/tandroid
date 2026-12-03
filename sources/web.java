// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class web extends kc9 {
    public final /* synthetic */ xeb c;

    public web(xeb xebVar) {
        this.c = xebVar;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f == 2;
    }

    @Override // rc9
    public final int b() {
        return this.c.i1.size() + 2;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        boolean z;
        xeb xebVar = this.c;
        int i2 = xebVar.h1;
        if (od9Var.f == 2) {
            qfb qfbVar = (qfb) od9Var.a;
            qfbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) xebVar.i1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                qfbVar.setUser(xgc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                qfbVar.setUser(yg7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                qfbVar.a(0, yg7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                qfbVar.a(0, yg7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            qfbVar.f.setVisibility(8);
            qfbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = xebVar.j1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? xgc.h(xebVar.h1).e() : uh3.m(inputPeer2)) != (z2 ? xgc.h(xebVar.h1).e() : uh3.m(inputPeer))) {
                    z = false;
                    qfbVar.c(z, false);
                    qfbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            qfbVar.c(z, false);
            qfbVar.setDivider(i != b() - 1);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        xeb xebVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(xebVar.getContext());
            view.setLayoutParams(new ad9(-1, i == 0 ? (ol.q.y + ol.m) - ol.M(306.0f) : ol.M(54.0f)));
        } else {
            view = new qfb(xebVar.getContext(), xebVar.H0);
        }
        return new vb9(view);
    }
}

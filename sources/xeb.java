// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class xeb extends lc9 {
    public final /* synthetic */ yeb c;

    public xeb(yeb yebVar) {
        this.c = yebVar;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 2;
    }

    @Override // sc9
    public final int b() {
        return this.c.i1.size() + 2;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        yeb yebVar = this.c;
        int i2 = yebVar.h1;
        if (pd9Var.f == 2) {
            rfb rfbVar = (rfb) pd9Var.a;
            rfbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) yebVar.i1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                rfbVar.setUser(ygc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                rfbVar.setUser(ah7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                rfbVar.a(0, ah7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                rfbVar.a(0, ah7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            rfbVar.f.setVisibility(8);
            rfbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = yebVar.j1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? ygc.h(yebVar.h1).e() : vh3.m(inputPeer2)) != (z2 ? ygc.h(yebVar.h1).e() : vh3.m(inputPeer))) {
                    z = false;
                    rfbVar.c(z, false);
                    rfbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            rfbVar.c(z, false);
            rfbVar.setDivider(i != b() - 1);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        yeb yebVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(yebVar.getContext());
            view.setLayoutParams(new bd9(-1, i == 0 ? (pl.q.y + pl.m) - pl.M(306.0f) : pl.M(54.0f)));
        } else {
            view = new rfb(yebVar.getContext(), yebVar.H0);
        }
        return new wb9(view);
    }
}

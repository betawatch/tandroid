// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class wib extends zf9 {
    public final /* synthetic */ xib c;

    public wib(xib xibVar) {
        this.c = xibVar;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 2;
    }

    @Override // fg9
    public final int b() {
        return this.c.i1.size() + 2;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        xib xibVar = this.c;
        int i2 = xibVar.h1;
        if (bh9Var.f == 2) {
            qjb qjbVar = (qjb) bh9Var.a;
            qjbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) xibVar.i1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                qjbVar.setUser(wkc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                qjbVar.setUser(ij7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                qjbVar.a(0, ij7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                qjbVar.a(0, ij7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            qjbVar.f.setVisibility(8);
            qjbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = xibVar.j1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? wkc.h(xibVar.h1).e() : ri3.m(inputPeer2)) != (z2 ? wkc.h(xibVar.h1).e() : ri3.m(inputPeer))) {
                    z = false;
                    qjbVar.c(z, false);
                    qjbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            qjbVar.c(z, false);
            qjbVar.setDivider(i != b() - 1);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        xib xibVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(xibVar.getContext());
            view.setLayoutParams(new ng9(-1, i == 0 ? (bm.q.y + bm.m) - bm.M(306.0f) : bm.M(54.0f)));
        } else {
            view = new qjb(xibVar.getContext(), xibVar.H0);
        }
        return new kf9(view);
    }
}

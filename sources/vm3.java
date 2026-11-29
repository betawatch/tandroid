// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class vm3 extends t99 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final wqb h;

    public vm3(int i, wqb wqbVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = wqbVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override // aa9
    public final int b() {
        return iu6.d0(this.d).j1.size();
    }

    @Override // aa9
    public void t(xa9 xa9Var, int i) {
        TLRPC.Chat chat;
        yh5 yh5Var = (yh5) xa9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) iu6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = ye7.t1(i2).Y1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = ye7.t1(i2).N0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = ye7.t1(i2).N0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        yh5Var.setTag(Long.valueOf(j));
        yh5Var.a(j, true, user != null ? nec.k(user, true) : chat != null ? chat.monoforum ? up4.j(i2, chat, false) : chat.title : "");
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        yh5 yh5Var = new yh5(this.h, this.c, this.e);
        if (this.f && !yh5Var.y) {
            yh5Var.y = true;
            op7.f(yh5Var.h).h(yh5Var, op7.j3, new gl3(yh5Var, (byte) 17));
        }
        yh5Var.setLayoutParams(new ja9(hm.L(80.0f), hm.L(86.0f)));
        return new e99(yh5Var);
    }
}

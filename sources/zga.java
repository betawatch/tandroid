// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zga extends vm3 {
    public final /* synthetic */ aha n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zga(aha ahaVar, Context context, int i, wqb wqbVar) {
        super(i, wqbVar, context, true, true);
        this.n = ahaVar;
    }

    @Override // vm3, aa9
    public final void t(xa9 xa9Var, int i) {
        TLRPC.Chat chat;
        yh5 yh5Var = (yh5) xa9Var.a;
        dha dhaVar = this.n.L;
        TLRPC.User user = null;
        if (dhaVar.c2 || dhaVar.d2) {
            int i2 = brb.eh;
            int i3 = brb.Wg;
            asb.X(yh5Var.b, i2, null);
            yh5Var.I = i3;
            yh5Var.w.b(brb.B5, i3, brb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) iu6.d0(dhaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = ye7.t1(dhaVar.a).Y1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = ye7.t1(dhaVar.a).N0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = ye7.t1(dhaVar.a).N0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == yh5Var.getDialogId();
        yh5Var.setTag(Long.valueOf(j));
        yh5Var.a(j, true, user != null ? nec.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = dhaVar.P1.h(j) >= 0;
        if (yh5Var.x) {
            yh5Var.w.a(z2, z);
        }
    }
}

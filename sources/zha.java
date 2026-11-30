// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zha extends am3 {
    public final /* synthetic */ aia n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zha(aia aiaVar, Context context, int i, trb trbVar) {
        super(i, trbVar, context, true, true);
        this.n = aiaVar;
    }

    @Override // am3, xa9
    public final void t(ub9 ub9Var, int i) {
        TLRPC.Chat chat;
        hi5 hi5Var = (hi5) ub9Var.a;
        dia diaVar = this.n.L;
        TLRPC.User user = null;
        if (diaVar.c2 || diaVar.d2) {
            int i2 = xrb.eh;
            int i3 = xrb.Wg;
            vsb.X(hi5Var.b, i2, null);
            hi5Var.I = i3;
            hi5Var.w.b(xrb.B5, i3, xrb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) qu6.d0(diaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = ef7.s1(diaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = ef7.s1(diaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = ef7.s1(diaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == hi5Var.getDialogId();
        hi5Var.setTag(Long.valueOf(j));
        hi5Var.a(j, true, user != null ? jfc.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = diaVar.P1.h(j) >= 0;
        if (hi5Var.x) {
            hi5Var.w.a(z2, z);
        }
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class vja extends ln3 {
    public final /* synthetic */ wja n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vja(wja wjaVar, Context context, int i, stb stbVar) {
        super(i, stbVar, context, true, true);
        this.n = wjaVar;
    }

    @Override // ln3, sc9
    public final void t(pd9 pd9Var, int i) {
        TLRPC.Chat chat;
        zj5 zj5Var = (zj5) pd9Var.a;
        zja zjaVar = this.n.L;
        TLRPC.User user = null;
        if (zjaVar.Y1 || zjaVar.Z1) {
            int i2 = xtb.eh;
            int i3 = xtb.Wg;
            vub.X(zj5Var.b, i2, null);
            zj5Var.I = i3;
            zj5Var.w.b(xtb.B5, i3, xtb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) hw6.d0(zjaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = zg7.s1(zjaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = zg7.s1(zjaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = zg7.s1(zjaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == zj5Var.getDialogId();
        zj5Var.setTag(Long.valueOf(j));
        zj5Var.a(j, true, user != null ? mhc.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = zjaVar.L1.h(j) >= 0;
        if (zj5Var.x) {
            zj5Var.w.a(z2, z);
        }
    }
}

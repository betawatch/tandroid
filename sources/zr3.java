// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class zr3 extends to9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final h8c h;

    public zr3(int i, h8c h8cVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = h8cVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override // zo9
    public final int b() {
        return x57.e0(this.d).m1.size();
    }

    @Override // zo9
    public void t(vp9 vp9Var, int i) {
        TLRPC.Chat chat;
        qs5 qs5Var = (qs5) vp9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) x57.e0(i2).m1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = pq7.v1(i2).a2(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = pq7.v1(i2).N0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = pq7.v1(i2).N0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        qs5Var.setTag(Long.valueOf(j));
        qs5Var.a(j, true, user != null ? uwc.k(user, true) : chat != null ? chat.monoforum ? px4.i(i2, chat, false) : chat.title : "");
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        qs5 qs5Var = new qs5(this.h, this.c, this.e);
        if (this.f && !qs5Var.y) {
            qs5Var.y = true;
            j38.f(qs5Var.h).h(qs5Var, j38.o3, new lq3(qs5Var, (byte) 18));
        }
        qs5Var.setLayoutParams(new hp9(cn.M(80.0f), cn.M(86.0f)));
        return new eo9(qs5Var);
    }
}

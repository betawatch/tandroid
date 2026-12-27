// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xva extends sr3 {
    public final /* synthetic */ yva n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xva(yva yvaVar, Context context, int i, bqd bqdVar) {
        super(i, bqdVar, context, true, true);
        this.n = yvaVar;
    }

    @Override // sr3, un9
    public final void t(qo9 qo9Var, int i) {
        TLRPC.Chat chat;
        fs5 fs5Var = (fs5) qo9Var.a;
        bwa bwaVar = this.n.O;
        TLRPC.User user = null;
        if (bwaVar.b2 || bwaVar.c2) {
            int i2 = fqd.Wg;
            int i3 = fqd.Og;
            hrd.X(fs5Var.b, i2, null);
            fs5Var.L = i3;
            fs5Var.w.b(fqd.v5, i3, fqd.w5);
        }
        l8c l8cVar = (l8c) c57.e0(bwaVar.a).m1.get(i);
        TLRPC.Peer peer = l8cVar.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = wp7.w1(bwaVar.a).b2(Long.valueOf(l8cVar.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = wp7.w1(bwaVar.a).O0(Long.valueOf(l8cVar.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = wp7.w1(bwaVar.a).O0(Long.valueOf(l8cVar.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == fs5Var.getDialogId();
        fs5Var.setTag(Long.valueOf(j));
        fs5Var.a(j, true, user != null ? nee.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = bwaVar.O1.h(j) >= 0;
        if (fs5Var.x) {
            fs5Var.w.a(z2, z);
        }
    }
}

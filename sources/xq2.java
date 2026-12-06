// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq2 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ar2 b;

    public /* synthetic */ xq2(ar2 ar2Var, byte b) {
        this.a = b;
        this.b = ar2Var;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ar2 ar2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ar2Var.q.dismiss();
                ar2Var.q = null;
                ar2Var.r = 0;
                if (tL_error == null) {
                    zq2 zq2Var = ar2Var.h;
                    if (zq2Var != null) {
                        zq2Var.close();
                        break;
                    }
                } else {
                    ar2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                ar2Var.m = false;
                if (peerLinkRequests != null) {
                    ar2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    ar2Var.k = str;
                    ar2Var.l = peerLinkRequests.total_count;
                    ar2Var.n = str == null;
                    ar2Var.a();
                    zq2 zq2Var2 = ar2Var.h;
                    if (zq2Var2 != null) {
                        zq2Var2.b0();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    ar2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}

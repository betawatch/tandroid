// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vt2 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt2 b;

    public /* synthetic */ vt2(yt2 yt2Var, byte b) {
        this.a = b;
        this.b = yt2Var;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        yt2 yt2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                yt2Var.q.dismiss();
                yt2Var.q = null;
                yt2Var.r = 0;
                if (tL_error == null) {
                    xt2 xt2Var = yt2Var.h;
                    if (xt2Var != null) {
                        xt2Var.close();
                        break;
                    }
                } else {
                    yt2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                yt2Var.m = false;
                if (peerLinkRequests != null) {
                    yt2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    yt2Var.k = str;
                    yt2Var.l = peerLinkRequests.total_count;
                    yt2Var.n = str == null;
                    yt2Var.a();
                    xt2 xt2Var2 = yt2Var.h;
                    if (xt2Var2 != null) {
                        xt2Var2.y();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    yt2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}

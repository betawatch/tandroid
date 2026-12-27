// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wj2 implements zj2 {
    public final /* synthetic */ gk2 a;

    public wj2(gk2 gk2Var) {
        this.a = gk2Var;
    }

    @Override // zj2
    public final void a(TLRPC.User user) {
        this.a.E0(user);
    }

    @Override // zj2
    public final void b(long j) {
        gk2 gk2Var = this.a;
        wp7 messagesController = gk2Var.getMessagesController();
        ArrayList arrayList = gk2Var.I;
        dv6 dv6Var = gk2Var.N;
        TLRPC.User b2 = messagesController.b2(Long.valueOf(j));
        if (b2 != null) {
            an.i3(new be2(this, b2, (byte) 16), 200L);
        }
        if (dv6Var.f(j) == null) {
            ak2 I0 = gk2Var.I0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = b2.id;
            tL_channelParticipantAdmin.date = gk2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = aee.h(gk2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            dv6Var.k(b2.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new wa((byte) 26));
            gk2Var.L0(I0);
        }
    }

    @Override // zj2
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            gk2 gk2Var = this.a;
            dv6 dv6Var = gk2Var.N;
            ArrayList arrayList = gk2Var.I;
            if (dv6Var.f(j) == null) {
                ak2 I0 = gk2Var.I0();
                arrayList.add(tLObject);
                gk2Var.N.k(j, tLObject);
                Collections.sort(arrayList, new wa((byte) 26));
                gk2Var.L0(I0);
            }
        }
    }

    @Override // zj2
    public final void d(long j) {
    }
}

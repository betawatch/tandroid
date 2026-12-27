// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vj2 implements zj2 {
    public final /* synthetic */ gk2 a;

    public vj2(gk2 gk2Var) {
        this.a = gk2Var;
    }

    @Override // zj2
    public final void c(long j, TLObject tLObject) {
        gk2 gk2Var = this.a;
        dv6 dv6Var = gk2Var.N;
        ArrayList arrayList = gk2Var.I;
        if (dv6Var.f(j) == null) {
            ak2 I0 = gk2Var.I0();
            arrayList.add(tLObject);
            gk2Var.N.k(j, tLObject);
            Collections.sort(arrayList, new mj2(gk2Var, gk2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            gk2Var.L0(I0);
        }
    }

    @Override // zj2
    public final void d(long j) {
        gk2 gk2Var = this.a;
        dv6 dv6Var = gk2Var.N;
        ArrayList arrayList = gk2Var.I;
        if (dv6Var.f(j) == null) {
            ak2 I0 = gk2Var.I0();
            TLRPC.TL_channelParticipantBanned tL_channelParticipantBanned = new TLRPC.TL_channelParticipantBanned();
            if (j > 0) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_channelParticipantBanned.peer = tL_peerUser;
                tL_peerUser.user_id = j;
            } else {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                tL_channelParticipantBanned.peer = tL_peerChannel;
                tL_peerChannel.channel_id = -j;
            }
            tL_channelParticipantBanned.date = gk2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = aee.h(gk2Var.getAccountInstance().a).n;
            gk2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            gk2Var.N.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new mj2(gk2Var, gk2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            gk2Var.L0(I0);
        }
    }

    @Override // zj2
    public final void a(TLRPC.User user) {
    }

    @Override // zj2
    public final void b(long j) {
    }
}

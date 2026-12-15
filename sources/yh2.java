// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yh2 implements ci2 {
    public final /* synthetic */ ji2 a;

    public yh2(ji2 ji2Var) {
        this.a = ji2Var;
    }

    @Override // ci2
    public final void c(long j, TLObject tLObject) {
        ji2 ji2Var = this.a;
        wo6 wo6Var = ji2Var.K;
        ArrayList arrayList = ji2Var.F;
        if (wo6Var.f(j) == null) {
            di2 B0 = ji2Var.B0();
            arrayList.add(tLObject);
            ji2Var.K.k(j, tLObject);
            Collections.sort(arrayList, new ph2(ji2Var, ji2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            ji2Var.E0(B0);
        }
    }

    @Override // ci2
    public final void d(long j) {
        ji2 ji2Var = this.a;
        wo6 wo6Var = ji2Var.K;
        ArrayList arrayList = ji2Var.F;
        if (wo6Var.f(j) == null) {
            di2 B0 = ji2Var.B0();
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
            tL_channelParticipantBanned.date = ji2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = ilc.h(ji2Var.getAccountInstance().a).n;
            ji2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            ji2Var.K.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new ph2(ji2Var, ji2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            ji2Var.E0(B0);
        }
    }

    @Override // ci2
    public final void a(TLRPC.User user) {
    }

    @Override // ci2
    public final void b(long j) {
    }
}

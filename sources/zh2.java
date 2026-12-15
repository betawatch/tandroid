// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zh2 implements ci2 {
    public final /* synthetic */ ji2 a;

    public zh2(ji2 ji2Var) {
        this.a = ji2Var;
    }

    @Override // ci2
    public final void a(TLRPC.User user) {
        this.a.x0(user);
    }

    @Override // ci2
    public final void b(long j) {
        ji2 ji2Var = this.a;
        oj7 messagesController = ji2Var.getMessagesController();
        ArrayList arrayList = ji2Var.F;
        wo6 wo6Var = ji2Var.K;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 != null) {
            bm.g3(new kc2(this, X1, (byte) 14), 200L);
        }
        if (wo6Var.f(j) == null) {
            di2 B0 = ji2Var.B0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = X1.id;
            tL_channelParticipantAdmin.date = ji2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = ilc.h(ji2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            wo6Var.k(X1.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new wa((byte) 26));
            ji2Var.E0(B0);
        }
    }

    @Override // ci2
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            ji2 ji2Var = this.a;
            wo6 wo6Var = ji2Var.K;
            ArrayList arrayList = ji2Var.F;
            if (wo6Var.f(j) == null) {
                di2 B0 = ji2Var.B0();
                arrayList.add(tLObject);
                ji2Var.K.k(j, tLObject);
                Collections.sort(arrayList, new wa((byte) 26));
                ji2Var.E0(B0);
            }
        }
    }

    @Override // ci2
    public final void d(long j) {
    }
}

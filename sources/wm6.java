// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm6 implements kb9, ed {
    public final /* synthetic */ in6 a;

    public /* synthetic */ wm6(in6 in6Var) {
        this.a = in6Var;
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        in6 in6Var = this.a;
        if ((i < in6Var.E || i >= in6Var.F) && (i < in6Var.I || i >= in6Var.J)) {
            return false;
        }
        ((fn6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        TLRPC.TL_messages_deleteRevokedExportedChatInvites tL_messages_deleteRevokedExportedChatInvites = new TLRPC.TL_messages_deleteRevokedExportedChatInvites();
        in6 in6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = in6Var.getMessagesController().j1(-in6Var.n);
        long j = in6Var.f;
        if (j == in6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = in6Var.getMessagesController().q1(in6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = in6Var.getMessagesController().o1(j);
        }
        in6Var.d0 = true;
        in6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new tm6(in6Var, (byte) 0));
    }
}

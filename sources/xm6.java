// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm6 implements jb9, ed {
    public final /* synthetic */ jn6 a;

    public /* synthetic */ xm6(jn6 jn6Var) {
        this.a = jn6Var;
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        jn6 jn6Var = this.a;
        if ((i < jn6Var.E || i >= jn6Var.F) && (i < jn6Var.I || i >= jn6Var.J)) {
            return false;
        }
        ((gn6) view).y.callOnClick();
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
        jn6 jn6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = jn6Var.getMessagesController().j1(-jn6Var.n);
        long j = jn6Var.f;
        if (j == jn6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = jn6Var.getMessagesController().q1(jn6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = jn6Var.getMessagesController().o1(j);
        }
        jn6Var.d0 = true;
        jn6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new um6(jn6Var, (byte) 0));
    }
}

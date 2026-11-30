// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y92 extends ry5 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ ca2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y92(ca2 ca2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = ca2Var;
        this.x = context2;
    }

    @Override // ry5
    public final boolean a(final boolean z, py5 py5Var) {
        TLRPC.ChatFull chatFull;
        int i;
        trb trbVar;
        ca2 ca2Var = this.y;
        final byte b = 1;
        if (!ca2Var.W || (chatFull = ca2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = ca2Var.b0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        trbVar = ((e) ca2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        String M0 = xd6.M0(2131754189, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = hl.T2(xd6.G(i, str, new Object[0]));
        alertDialog$Builder.j(xd6.M0(2131754191, null), new fd(this) { // from class: x92
            public final /* synthetic */ y92 b;

            {
                this.b = this;
            }

            @Override // fd
            public final void u(id idVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                y92 y92Var = this.b;
                switch (b3) {
                    case 0:
                        y92Var.setJoinRequest(z2);
                        y92Var.y.X = true;
                        break;
                    default:
                        y92Var.setJoinRequest(z2);
                        y92Var.y.X = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(xd6.M0(2131754190, null), new fd(this) { // from class: x92
            public final /* synthetic */ y92 b;

            {
                this.b = this;
            }

            @Override // fd
            public final void u(id idVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                y92 y92Var = this.b;
                switch (b3) {
                    case 0:
                        y92Var.setJoinRequest(z2);
                        y92Var.y.X = true;
                        break;
                    default:
                        y92Var.setJoinRequest(z2);
                        y92Var.y.X = false;
                        break;
                }
            }
        });
        ca2Var.showDialog(idVar);
        return false;
    }
}

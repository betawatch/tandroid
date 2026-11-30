// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x92 extends ox5 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ ba2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x92(ba2 ba2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = ba2Var;
        this.x = context2;
    }

    @Override // ox5
    public final boolean a(final boolean z, mx5 mx5Var) {
        TLRPC.ChatFull chatFull;
        int i;
        kqb kqbVar;
        ba2 ba2Var = this.y;
        final byte b = 1;
        if (!ba2Var.W || (chatFull = ba2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = ba2Var.b0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        kqbVar = ((e) ba2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        String M0 = sc6.M0(2131754189, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(sc6.G(i, str, new Object[0]));
        alertDialog$Builder.j(sc6.M0(2131754191, null), new ed(this) { // from class: w92
            public final /* synthetic */ x92 b;

            {
                this.b = this;
            }

            @Override // ed
            public final void w(hd hdVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                x92 x92Var = this.b;
                switch (b3) {
                    case 0:
                        x92Var.setJoinRequest(z2);
                        x92Var.y.X = true;
                        break;
                    default:
                        x92Var.setJoinRequest(z2);
                        x92Var.y.X = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(sc6.M0(2131754190, null), new ed(this) { // from class: w92
            public final /* synthetic */ x92 b;

            {
                this.b = this;
            }

            @Override // ed
            public final void w(hd hdVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                x92 x92Var = this.b;
                switch (b3) {
                    case 0:
                        x92Var.setJoinRequest(z2);
                        x92Var.y.X = true;
                        break;
                    default:
                        x92Var.setJoinRequest(z2);
                        x92Var.y.X = false;
                        break;
                }
            }
        });
        ba2Var.showDialog(hdVar);
        return false;
    }
}

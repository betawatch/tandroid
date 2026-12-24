// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class x09 implements uf2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ xf2 b;
    public final /* synthetic */ ProfileActivity c;

    public x09(ProfileActivity profileActivity, TLRPC.Chat chat, xf2 xf2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = xf2Var;
    }

    @Override // uf2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.M.m(-profileActivity.f1, user, profileActivity.F2.megagroup ? 10 : 9);
    }

    @Override // uf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User Z1 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1));
        if (Z1 == null || (chat = this.a) == null || profileActivity.e1 == 0) {
            return;
        }
        xf2 xf2Var = this.b;
        if (!xf2Var.R || xf2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : xf2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof fh1) {
                fh1 fh1Var = (fh1) eVar;
                fh1Var.a1();
                bm.g3(new w38(fh1Var, Z1, chat, (byte) 24));
                return;
            }
        }
    }
}

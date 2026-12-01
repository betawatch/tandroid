// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yu8 implements qe2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ te2 b;
    public final /* synthetic */ ProfileActivity c;

    public yu8(ProfileActivity profileActivity, TLRPC.Chat chat, te2 te2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = te2Var;
    }

    @Override // qe2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.M.m(-profileActivity.f1, user, profileActivity.F2.megagroup ? 10 : 9);
    }

    @Override // qe2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
        if (X1 == null || (chat = this.a) == null || profileActivity.e1 == 0) {
            return;
        }
        te2 te2Var = this.b;
        if (!te2Var.R || te2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : te2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof kg1) {
                kg1 kg1Var = (kg1) eVar;
                kg1Var.Y0();
                gl.d3(new pa8(kg1Var, X1, chat, (byte) 13));
                return;
            }
        }
    }
}

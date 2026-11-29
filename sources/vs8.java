// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vs8 implements te2 {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ we2 b;
    public final /* synthetic */ ProfileActivity c;

    public vs8(ProfileActivity profileActivity, TLRPC.Chat chat, we2 we2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = we2Var;
    }

    @Override // te2
    public final void a(TLRPC.User user) {
        ProfileActivity profileActivity = this.c;
        profileActivity.M.m(-profileActivity.f1, user, profileActivity.F2.megagroup ? 10 : 9);
    }

    @Override // te2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User Y1 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
        if (Y1 == null || (chat = this.a) == null || profileActivity.e1 == 0) {
            return;
        }
        we2 we2Var = this.b;
        if (!we2Var.R || we2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : we2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof wg1) {
                wg1 wg1Var = (wg1) eVar;
                wg1Var.Z0();
                hm.c3(new bd8(wg1Var, Y1, chat, (byte) 9));
                return;
            }
        }
    }
}

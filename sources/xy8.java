// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xy8 implements if2 {
    public final /* synthetic */ tub a;
    public final /* synthetic */ lf2 b;
    public final /* synthetic */ ProfileActivity c;

    public xy8(ProfileActivity profileActivity, tub tubVar, lf2 lf2Var) {
        this.c = profileActivity;
        this.a = tubVar;
        this.b = lf2Var;
    }

    @Override // if2
    public final void a(qzc qzcVar) {
        ProfileActivity profileActivity = this.c;
        profileActivity.P.m(-profileActivity.i1, qzcVar, profileActivity.I2.megagroup ? 10 : 9);
    }

    @Override // if2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        tub tubVar;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        qzc b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
        if (b2 == null || (tubVar = this.a) == null || profileActivity.h1 == 0) {
            return;
        }
        lf2 lf2Var = this.b;
        if (!lf2Var.U || lf2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : lf2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof jh1) {
                jh1 jh1Var = (jh1) eVar;
                jh1Var.h1();
                nm.h3(new o28(jh1Var, b2, tubVar, (byte) 25));
                return;
            }
        }
    }
}

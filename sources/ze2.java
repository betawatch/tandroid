// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf2 b;

    public /* synthetic */ ze2(gf2 gf2Var, byte b) {
        this.a = b;
        this.b = gf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gf2 gf2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = gf2Var.w;
                df2 df2Var = gf2Var.Y0;
                if (df2Var != null) {
                    df2Var.b(0, gf2Var.L ? gf2Var.N : null, null, gf2Var.T);
                }
                Bundle l = wt2.l("scrollToTopOnResume", true);
                l.putLong("chat_id", gf2Var.x.id);
                if (!gf2Var.getMessagesController().C(l, gf2Var, null, null)) {
                    gf2Var.q0(false);
                    break;
                } else {
                    bw1 bw1Var = new bw1(l);
                    gf2Var.presentFragment(bw1Var, true);
                    if (b41.a(bw1Var)) {
                        if (!gf2Var.a1) {
                            if (!gf2Var.M && gf2Var.L) {
                                b41.C(user.first_name, bw1Var).j();
                                break;
                            }
                        } else if (gf2Var.L) {
                            String str = user.first_name;
                            a31 a31Var = new a31(bw1Var.getParentActivity(), bw1Var.Da);
                            a31Var.h(R.raw.ic_admin, "Shield");
                            dn9.r("UserAddedAsAdminHint", null, 2131743409, new Object[]{str}, a31Var.b);
                            t31.g(bw1Var, a31Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                gf2Var.o0(false);
                break;
            default:
                if (gf2Var.r) {
                    long j = gf2Var.n;
                    pd[] pdVarArr = {new pd(3, null, gf2Var.getParentActivity())};
                    gf2Var.getMessagesController().p5(gf2Var.s, j, true, false, true, new ui0(pdVarArr, (byte) 4), new ui0(pdVarArr, (byte) 5));
                    pdVarArr[0].q(300L);
                }
                df2 df2Var2 = gf2Var.Y0;
                if (df2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = gf2Var.N;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!gf2Var.H || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!gf2Var.F || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    df2Var2.b(i, tL_chatAdminRights, gf2Var.P, gf2Var.T);
                    gf2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}

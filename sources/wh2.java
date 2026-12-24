// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ di2 b;

    public /* synthetic */ wh2(di2 di2Var, byte b) {
        this.a = b;
        this.b = di2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        di2 di2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = di2Var.w;
                ai2 ai2Var = di2Var.b1;
                if (ai2Var != null) {
                    ai2Var.b(0, di2Var.O ? di2Var.Q : null, null, di2Var.W);
                }
                Bundle m = ax2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", di2Var.x.id);
                if (!di2Var.getMessagesController().C(m, di2Var, null, null)) {
                    di2Var.y0(false);
                    break;
                } else {
                    yx1 yx1Var = new yx1(m);
                    di2Var.presentFragment(yx1Var, true);
                    if (d61.a(yx1Var)) {
                        if (!di2Var.d1) {
                            if (!di2Var.P && di2Var.O) {
                                d61.C(user.first_name, yx1Var).j();
                                break;
                            }
                        } else if (di2Var.O) {
                            String str = user.first_name;
                            d51 d51Var = new d51(yx1Var.getParentActivity(), yx1Var.Ma);
                            d51Var.h(R.raw.ic_admin, "Shield");
                            dg9.r("UserAddedAsAdminHint", null, 2131743214, new Object[]{str}, d51Var.b);
                            w51.g(yx1Var, d51Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                di2Var.w0(false);
                break;
            default:
                if (di2Var.r) {
                    long j = di2Var.n;
                    ef[] efVarArr = {new ef(3, null, di2Var.getParentActivity())};
                    di2Var.getMessagesController().v5(di2Var.s, j, true, false, true, new sk0(efVarArr, (byte) 4), new sk0(efVarArr, (byte) 5));
                    efVarArr[0].r(300L);
                }
                ai2 ai2Var2 = di2Var.b1;
                if (ai2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = di2Var.Q;
                    if (!tL_chatAdminRights.change_info && !tL_chatAdminRights.post_messages && !tL_chatAdminRights.manage_direct_messages && !tL_chatAdminRights.manage_welcome_messages && !tL_chatAdminRights.edit_messages && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && ((!di2Var.K || !tL_chatAdminRights.manage_topics) && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.manage_ranks && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.anonymous && !tL_chatAdminRights.manage_call && ((!di2Var.I || (!tL_chatAdminRights.post_stories && !tL_chatAdminRights.edit_stories && !tL_chatAdminRights.delete_stories)) && !tL_chatAdminRights.other))) {
                        i = 0;
                    }
                    ai2Var2.b(i, tL_chatAdminRights, di2Var.S, di2Var.W);
                    di2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}

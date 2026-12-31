// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce2 b;

    public /* synthetic */ vd2(ce2 ce2Var, byte b) {
        this.a = b;
        this.b = ce2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ce2 ce2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                s8d s8dVar = ce2Var.w;
                zd2 zd2Var = ce2Var.b1;
                if (zd2Var != null) {
                    zd2Var.b(0, ce2Var.O ? ce2Var.Q : null, null, ce2Var.W);
                }
                Bundle m = os2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", ce2Var.x.id);
                if (!ce2Var.getMessagesController().C(m, ce2Var, null, null)) {
                    ce2Var.x0(false);
                    break;
                } else {
                    wu1 wu1Var = new wu1(m);
                    ce2Var.presentFragment(wu1Var, true);
                    if (j41.a(wu1Var)) {
                        if (!ce2Var.d1) {
                            if (!ce2Var.P && ce2Var.O) {
                                j41.C(s8dVar.first_name, wu1Var).j();
                                break;
                            }
                        } else if (ce2Var.O) {
                            String str = s8dVar.first_name;
                            j31 j31Var = new j31(wu1Var.getParentActivity(), wu1Var.Na);
                            j31Var.h(R.raw.ic_admin, "Shield");
                            dd8.p("UserAddedAsAdminHint", null, 2131743181, new Object[]{str}, j31Var.b);
                            c41.g(wu1Var, j31Var, 1500).j();
                            break;
                        }
                    }
                }
                break;
            case 1:
                ce2Var.v0(false);
                break;
            default:
                if (ce2Var.r) {
                    long j = ce2Var.n;
                    bf[] bfVarArr = {new bf(3, null, ce2Var.getParentActivity())};
                    ce2Var.getMessagesController().v5(ce2Var.s, j, true, false, true, new qj0(bfVarArr, (byte) 4), new qj0(bfVarArr, (byte) 5));
                    bfVarArr[0].r(300L);
                }
                zd2 zd2Var2 = ce2Var.b1;
                if (zd2Var2 != null) {
                    jqb jqbVar = ce2Var.Q;
                    if (!jqbVar.change_info && !jqbVar.post_messages && !jqbVar.manage_direct_messages && !jqbVar.manage_welcome_messages && !jqbVar.edit_messages && !jqbVar.delete_messages && !jqbVar.ban_users && !jqbVar.invite_users && ((!ce2Var.K || !jqbVar.manage_topics) && !jqbVar.pin_messages && !jqbVar.manage_ranks && !jqbVar.add_admins && !jqbVar.anonymous && !jqbVar.manage_call && ((!ce2Var.I || (!jqbVar.post_stories && !jqbVar.edit_stories && !jqbVar.delete_stories)) && !jqbVar.other))) {
                        i = 0;
                    }
                    zd2Var2.b(i, jqbVar, ce2Var.S, ce2Var.W);
                    ce2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}

// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zj6 implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk6 b;

    public /* synthetic */ zj6(fk6 fk6Var, byte b) {
        this.a = b;
        this.b = fk6Var;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        fk6 fk6Var = this.b;
        switch (b) {
            case 0:
                fk6Var.c(true);
                fk6Var.Q.J1(0, true, null, true);
                fk6Var.n();
                break;
            case 1:
                fk6Var.Q.s0.popup = false;
                fk6Var.h(null);
                break;
            case 2:
                tl6 tl6Var = fk6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                String M0 = qf6.M0(2131743834, "TermsOfService");
                qd qdVar2 = alertDialog$Builder.a;
                qdVar2.S = M0;
                qdVar2.U = qf6.M0(2131743615, "TosDecline");
                alertDialog$Builder.j(qf6.M0(2131745032, "SignUp"), new zj6(fk6Var, (byte) 3));
                alertDialog$Builder.g(qf6.M0(2131751561, "Decline"), new zj6(fk6Var, (byte) 4));
                tl6Var.showDialog(qdVar2);
                break;
            case 3:
                fk6Var.Q.s0.popup = false;
                fk6Var.h(null);
                break;
            default:
                fk6Var.c(true);
                fk6Var.Q.J1(0, true, null, true);
                break;
        }
    }
}

// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj6 implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek6 b;

    public /* synthetic */ yj6(ek6 ek6Var, byte b) {
        this.a = b;
        this.b = ek6Var;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                ek6Var.c(true);
                ek6Var.Q.J1(0, true, null, true);
                ek6Var.n();
                break;
            case 1:
                ek6Var.Q.s0.popup = false;
                ek6Var.h(null);
                break;
            case 2:
                sl6 sl6Var = ek6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl6Var.getParentActivity());
                String M0 = pf6.M0(2131743837, "TermsOfService");
                pd pdVar2 = alertDialog$Builder.a;
                pdVar2.S = M0;
                pdVar2.U = pf6.M0(2131743618, "TosDecline");
                alertDialog$Builder.j(pf6.M0(2131745035, "SignUp"), new yj6(ek6Var, (byte) 3));
                alertDialog$Builder.g(pf6.M0(2131751561, "Decline"), new yj6(ek6Var, (byte) 4));
                sl6Var.showDialog(pdVar2);
                break;
            case 3:
                ek6Var.Q.s0.popup = false;
                ek6Var.h(null);
                break;
            default:
                ek6Var.c(true);
                ek6Var.Q.J1(0, true, null, true);
                break;
        }
    }
}

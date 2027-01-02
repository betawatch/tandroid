// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ yn1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        n57 n57Var;
        n57 n57Var2;
        byte b = this.a;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                return ku1Var.X9();
            case 1:
                ku1 ku1Var2 = this.b;
                byte b2 = ku1Var2.wc;
                if (b2 == 1 && (n57Var2 = ku1Var2.M5) != null) {
                    ku1Var2.m(n57Var2.j1(), 0, true, 0, true, 0);
                    return true;
                }
                if (ku1Var2.C5 == null || b2 != 2 || (n57Var = ku1Var2.K5) == null) {
                    return false;
                }
                ku1Var2.m(n57Var.j1(), 0, true, 0, true, 0);
                return true;
            default:
                n57 n57Var3 = ku1Var.A5;
                if (n57Var3 == null) {
                    return false;
                }
                if (!pm.g(n57Var3.T0)) {
                    return true;
                }
                new d41(r21.a(ku1Var.getParentActivity()), ku1Var.Na).k(false).j();
                return true;
        }
    }
}

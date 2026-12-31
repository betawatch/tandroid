// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ gg7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ zm1(wu1 wu1Var, gg7 gg7Var, CharSequence charSequence, boolean z) {
        this.b = wu1Var;
        this.c = gg7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.M9(this.d, this.c, this.e);
                break;
            default:
                wu1 wu1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var.Na, wu1Var.getParentActivity());
                String M0 = rf6.M0(R.string.AppName, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                String M02 = rf6.M0(2131747363, null);
                gg7 gg7Var = this.c;
                alertDialog$Builder.j(M02, new th((e) wu1Var, (ss7) gg7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                bfVar.X = rf6.M0(2131745214, null);
                wu1Var.showDialog(bfVar);
                gg7Var.E2 = 0;
                gg7.g1().edit().putInt("secretWebpage2", gg7Var.E2).commit();
                break;
        }
    }

    public /* synthetic */ zm1(wu1 wu1Var, CharSequence charSequence, gg7 gg7Var, boolean z) {
        this.b = wu1Var;
        this.d = charSequence;
        this.c = gg7Var;
        this.e = z;
    }
}

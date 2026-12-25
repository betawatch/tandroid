// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp3 b;

    public /* synthetic */ wp3(xp3 xp3Var, byte b) {
        this.a = b;
        this.b = xp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        xp3 xp3Var = this.b;
        switch (b) {
            case 0:
                eq3 eq3Var = xp3Var.i0;
                Context context = xp3Var.getContext();
                i = ((e) eq3Var).currentAccount;
                eq3Var.showDialog(new ph6(3, i, null, context, eq3Var));
                break;
            default:
                eq3 eq3Var2 = xp3Var.i0;
                yo3 yo3Var = eq3Var2.Q0;
                if (yo3Var != null) {
                    yo3Var.dismiss();
                    eq3Var2.Q0 = null;
                    break;
                }
                break;
        }
    }
}

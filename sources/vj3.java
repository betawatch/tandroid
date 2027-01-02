// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj3 b;

    public /* synthetic */ vj3(wj3 wj3Var, byte b) {
        this.a = b;
        this.b = wj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        wj3 wj3Var = this.b;
        switch (b) {
            case 0:
                dk3 dk3Var = wj3Var.i0;
                Context context = wj3Var.getContext();
                i = ((e) dk3Var).currentAccount;
                dk3Var.showDialog(new u56(3, i, null, context, dk3Var));
                break;
            default:
                dk3 dk3Var2 = wj3Var.i0;
                bj3 bj3Var = dk3Var2.Q0;
                if (bj3Var != null) {
                    bj3Var.dismiss();
                    dk3Var2.Q0 = null;
                    break;
                }
                break;
        }
    }
}

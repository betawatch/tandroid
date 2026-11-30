// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj3 b;

    public /* synthetic */ xj3(zj3 zj3Var, byte b) {
        this.a = b;
        this.b = zj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        zj3 zj3Var = this.b;
        switch (b) {
            case 0:
                gk3 gk3Var = zj3Var.u0;
                Context context = zj3Var.getContext();
                i = ((e) gk3Var).currentAccount;
                gk3Var.showDialog(new s66(3, i, null, context, gk3Var));
                break;
            default:
                gk3 gk3Var2 = zj3Var.u0;
                zi3 zi3Var = gk3Var2.N0;
                if (zi3Var != null) {
                    zi3Var.dismiss();
                    gk3Var2.N0 = null;
                    break;
                }
                break;
        }
    }
}

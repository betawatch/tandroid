// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                dk3 dk3Var = wj3Var.o0;
                Context context = wj3Var.getContext();
                i = ((e) dk3Var).currentAccount;
                dk3Var.showDialog(new o56(3, i, null, context, dk3Var));
                break;
            default:
                dk3 dk3Var2 = wj3Var.o0;
                wi3 wi3Var = dk3Var2.N0;
                if (wi3Var != null) {
                    wi3Var.dismiss();
                    dk3Var2.N0 = null;
                    break;
                }
                break;
        }
    }
}

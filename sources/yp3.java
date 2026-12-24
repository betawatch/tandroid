// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;

    public /* synthetic */ yp3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                gq3 gq3Var = zp3Var.i0;
                Context context = zp3Var.getContext();
                i = ((e) gq3Var).currentAccount;
                gq3Var.showDialog(new rh6(3, i, null, context, gq3Var));
                break;
            default:
                gq3 gq3Var2 = zp3Var.i0;
                ap3 ap3Var = gq3Var2.Q0;
                if (ap3Var != null) {
                    ap3Var.dismiss();
                    gq3Var2.Q0 = null;
                    break;
                }
                break;
        }
    }
}

// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo4 b;

    public /* synthetic */ xo4(zo4 zo4Var, byte b) {
        this.a = b;
        this.b = zo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zo4 zo4Var = this.b;
        switch (b) {
            case 0:
                View view = zo4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    yo4 yo4Var = zo4Var.s;
                    yo4Var.getClass();
                    System.currentTimeMillis();
                    yo4Var.c = false;
                    zo4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = zo4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    yo4 yo4Var2 = zo4Var.s;
                    yo4Var2.b = false;
                    yo4Var2.a();
                    break;
                }
                break;
        }
    }
}

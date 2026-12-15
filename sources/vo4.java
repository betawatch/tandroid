// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo4 b;

    public /* synthetic */ vo4(xo4 xo4Var, byte b) {
        this.a = b;
        this.b = xo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xo4 xo4Var = this.b;
        switch (b) {
            case 0:
                View view = xo4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    wo4 wo4Var = xo4Var.s;
                    wo4Var.getClass();
                    System.currentTimeMillis();
                    wo4Var.c = false;
                    xo4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = xo4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    wo4 wo4Var2 = xo4Var.s;
                    wo4Var2.b = false;
                    wo4Var2.a();
                    break;
                }
                break;
        }
    }
}

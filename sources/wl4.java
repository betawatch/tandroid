// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl4 b;

    public /* synthetic */ wl4(yl4 yl4Var, byte b) {
        this.a = b;
        this.b = yl4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yl4 yl4Var = this.b;
        switch (b) {
            case 0:
                View view = yl4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    xl4 xl4Var = yl4Var.s;
                    xl4Var.getClass();
                    System.currentTimeMillis();
                    xl4Var.c = false;
                    yl4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = yl4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    xl4 xl4Var2 = yl4Var.s;
                    xl4Var2.b = false;
                    xl4Var2.a();
                    break;
                }
                break;
        }
    }
}

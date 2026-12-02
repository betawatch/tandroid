// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ym4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an4 b;

    public /* synthetic */ ym4(an4 an4Var, byte b) {
        this.a = b;
        this.b = an4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        an4 an4Var = this.b;
        switch (b) {
            case 0:
                View view = an4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    zm4 zm4Var = an4Var.s;
                    zm4Var.getClass();
                    System.currentTimeMillis();
                    zm4Var.c = false;
                    an4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = an4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    zm4 zm4Var2 = an4Var.s;
                    zm4Var2.b = false;
                    zm4Var2.a();
                    break;
                }
                break;
        }
    }
}

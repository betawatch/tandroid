// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class wo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yo4 b;

    public /* synthetic */ wo4(yo4 yo4Var, byte b) {
        this.a = b;
        this.b = yo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yo4 yo4Var = this.b;
        switch (b) {
            case 0:
                View view = yo4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    xo4 xo4Var = yo4Var.s;
                    xo4Var.getClass();
                    System.currentTimeMillis();
                    xo4Var.c = false;
                    yo4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = yo4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    xo4 xo4Var2 = yo4Var.s;
                    xo4Var2.b = false;
                    xo4Var2.a();
                    break;
                }
                break;
        }
    }
}

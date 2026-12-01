// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn4 b;

    public /* synthetic */ zm4(bn4 bn4Var, byte b) {
        this.a = b;
        this.b = bn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bn4 bn4Var = this.b;
        switch (b) {
            case 0:
                View view = bn4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    an4 an4Var = bn4Var.s;
                    an4Var.getClass();
                    System.currentTimeMillis();
                    an4Var.c = false;
                    bn4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = bn4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    an4 an4Var2 = bn4Var.s;
                    an4Var2.b = false;
                    an4Var2.a();
                    break;
                }
                break;
        }
    }
}

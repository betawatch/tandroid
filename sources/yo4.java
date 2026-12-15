// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap4 b;

    public /* synthetic */ yo4(ap4 ap4Var, byte b) {
        this.a = b;
        this.b = ap4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ap4 ap4Var = this.b;
        switch (b) {
            case 0:
                View view = ap4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    zo4 zo4Var = ap4Var.s;
                    zo4Var.getClass();
                    System.currentTimeMillis();
                    zo4Var.c = false;
                    ap4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = ap4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    zo4 zo4Var2 = ap4Var.s;
                    zo4Var2.b = false;
                    zo4Var2.a();
                    break;
                }
                break;
        }
    }
}

// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt4 b;

    public /* synthetic */ wt4(yt4 yt4Var, byte b) {
        this.a = b;
        this.b = yt4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yt4 yt4Var = this.b;
        switch (b) {
            case 0:
                View view = yt4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    xt4 xt4Var = yt4Var.s;
                    xt4Var.getClass();
                    System.currentTimeMillis();
                    xt4Var.c = false;
                    yt4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = yt4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    xt4 xt4Var2 = yt4Var.s;
                    xt4Var2.b = false;
                    xt4Var2.a();
                    break;
                }
                break;
        }
    }
}

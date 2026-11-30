// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xk3 b;

    public /* synthetic */ wk3(xk3 xk3Var, byte b) {
        this.a = b;
        this.b = xk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xk3 xk3Var = this.b;
        switch (b) {
            case 0:
                xk3Var.c = false;
                xk3Var.b.run();
                ArrayList arrayList = xk3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - xk3Var.f > 3600000) {
                    arrayList.clear();
                    xk3Var.e = false;
                    xk3Var.g = null;
                    xk3Var.a();
                    break;
                }
                break;
            default:
                xk3Var.i = false;
                break;
        }
    }
}

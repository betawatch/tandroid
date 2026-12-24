// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq3 b;

    public /* synthetic */ wq3(xq3 xq3Var, byte b) {
        this.a = b;
        this.b = xq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xq3 xq3Var = this.b;
        switch (b) {
            case 0:
                xq3Var.c = false;
                xq3Var.b.run();
                ArrayList arrayList = xq3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - xq3Var.f > 3600000) {
                    arrayList.clear();
                    xq3Var.e = false;
                    xq3Var.g = null;
                    xq3Var.a();
                    break;
                }
                break;
            default:
                xq3Var.i = false;
                break;
        }
    }
}

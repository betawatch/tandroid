// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class wv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xv6 b;

    public /* synthetic */ wv6(xv6 xv6Var, byte b) {
        this.a = b;
        this.b = xv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xv6 xv6Var = this.b;
        switch (b) {
            case 0:
                xv6Var.d();
                bm.g3(new wv6(xv6Var, (byte) 1));
                break;
            default:
                xv6Var.X = false;
                xv6Var.Y = false;
                xv6Var.Z = null;
                ArrayList arrayList = xv6Var.a0;
                xv6Var.a0 = null;
                if (arrayList != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((Runnable) arrayList.get(i)).run();
                    }
                    break;
                }
                break;
        }
    }
}

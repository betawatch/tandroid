// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms7 b;
    public final /* synthetic */ ns7 c;

    public /* synthetic */ wr7(ms7 ms7Var, ns7 ns7Var, byte b) {
        this.a = b;
        this.b = ms7Var;
        this.c = ns7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ns7 ns7Var = this.c;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                ms7Var.z0(ns7Var.g);
                break;
            case 1:
                ms7Var.z0(ns7Var.h);
                break;
            case 2:
                ms7Var.z0(ns7Var.d);
                break;
            default:
                ms7Var.getClass();
                if (!ns7Var.j) {
                    ns7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        hs7 hs7Var = ms7Var.b[i].g;
                        if (hs7Var != null) {
                            hs7Var.h3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}

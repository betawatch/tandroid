// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk9 b;

    public /* synthetic */ wk9(zk9 zk9Var, byte b) {
        this.a = b;
        this.b = zk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zk9 zk9Var = this.b;
        switch (b) {
            case 0:
                sk9 sk9Var = zk9Var.c;
                if (!sk9Var.k.isEmpty()) {
                    sk9Var.k.clear();
                    sk9Var.q();
                    break;
                }
                break;
            case 1:
                sk9 sk9Var2 = zk9Var.c;
                if (!sk9Var2.l.isEmpty()) {
                    sk9Var2.l.clear();
                    sk9Var2.q();
                    break;
                }
                break;
            case 2:
                sk9 sk9Var3 = zk9Var.c;
                if (!sk9Var3.m.isEmpty()) {
                    sk9Var3.m.clear();
                    sk9Var3.q();
                    break;
                }
                break;
            case 3:
                zk9Var.c.v(rk9.b);
                break;
            case 4:
                zk9Var.c.v(rk9.d);
                break;
            default:
                zk9Var.c.v(rk9.e);
                break;
        }
    }
}

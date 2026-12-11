// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class vu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e37 b;
    public final /* synthetic */ d27 c;

    public /* synthetic */ vu2(e37 e37Var, d27 d27Var, byte b) {
        this.a = b;
        this.b = e37Var;
        this.c = d27Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d27 d27Var = this.c;
        e37 e37Var = this.b;
        switch (b) {
            case 0:
                if (!e37Var.i()) {
                    if (e37Var.x) {
                        if (!e37.j(d27Var)) {
                            if (e37Var.h(d27Var)) {
                                e37Var.x = false;
                            }
                        }
                    }
                    e37Var.e.getClass();
                    break;
                }
                break;
            case 1:
                e37Var.g.S(d27Var, TLObject.FLAG_31, 1, y47.X(new k47((byte) 7)));
                break;
            case 2:
                e37Var.g.S(d27Var, TLObject.FLAG_31, 9, y47.X(new k47((byte) 12)));
                break;
            case 3:
                e37Var.g.S(d27Var, TLObject.FLAG_31, 7, y47.X(new k47((byte) 9)));
                break;
            case 4:
                e37Var.g.S(d27Var, TLObject.FLAG_31, 12, y47.X(new k47((byte) 11)));
                break;
            case 5:
                e37Var.g.S(d27Var, TLObject.FLAG_31, 11, y47.X(new k47((byte) 8)));
                break;
            case 6:
                e37Var.g.S(d27Var, TLObject.FLAG_31, 3, y47.X(new k47((byte) 13)));
                break;
            case 7:
                e37Var.g.S(d27Var, TLObject.FLAG_31, 1, y47.X(new k47((byte) 7)));
                break;
            case 8:
                e37Var.g.Q(d27Var, TLObject.FLAG_31);
                break;
            default:
                e37Var.g.Q(d27Var, TLObject.FLAG_31);
                break;
        }
    }
}

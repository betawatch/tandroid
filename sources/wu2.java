// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class wu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q37 b;
    public final /* synthetic */ p27 c;

    public /* synthetic */ wu2(q37 q37Var, p27 p27Var, byte b) {
        this.a = b;
        this.b = q37Var;
        this.c = p27Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p27 p27Var = this.c;
        q37 q37Var = this.b;
        switch (b) {
            case 0:
                if (!q37Var.i()) {
                    if (q37Var.x) {
                        if (!q37.j(p27Var)) {
                            if (q37Var.h(p27Var)) {
                                q37Var.x = false;
                            }
                        }
                    }
                    q37Var.e.getClass();
                    break;
                }
                break;
            case 1:
                q37Var.g.S(p27Var, TLObject.FLAG_31, 1, k57.X(new w47((byte) 7)));
                break;
            case 2:
                q37Var.g.S(p27Var, TLObject.FLAG_31, 9, k57.X(new w47((byte) 12)));
                break;
            case 3:
                q37Var.g.S(p27Var, TLObject.FLAG_31, 7, k57.X(new w47((byte) 9)));
                break;
            case 4:
                q37Var.g.S(p27Var, TLObject.FLAG_31, 12, k57.X(new w47((byte) 11)));
                break;
            case 5:
                q37Var.g.S(p27Var, TLObject.FLAG_31, 11, k57.X(new w47((byte) 8)));
                break;
            case 6:
                q37Var.g.S(p27Var, TLObject.FLAG_31, 3, k57.X(new w47((byte) 13)));
                break;
            case 7:
                q37Var.g.S(p27Var, TLObject.FLAG_31, 1, k57.X(new w47((byte) 7)));
                break;
            case 8:
                q37Var.g.Q(p27Var, TLObject.FLAG_31);
                break;
            default:
                q37Var.g.Q(p27Var, TLObject.FLAG_31);
                break;
        }
    }
}

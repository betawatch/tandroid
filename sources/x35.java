// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class x35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w04 b;
    public final /* synthetic */ int c;

    public /* synthetic */ x35(w04 w04Var, int i, byte b) {
        this.a = b;
        this.b = w04Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        w04 w04Var = this.b;
        switch (b) {
            case 0:
                x07 x07Var = ((z35) ((uo3) w04Var.f).d).d;
                if (x07Var != null) {
                    x07Var.j(i);
                    break;
                }
                break;
            default:
                x07 x07Var2 = ((z35) ((uo3) w04Var.f).d).d;
                if (x07Var2 != null) {
                    x07Var2.k(i);
                    break;
                }
                break;
        }
    }
}

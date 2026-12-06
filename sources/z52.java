// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class z52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h62 b;
    public final /* synthetic */ go5 c;

    public /* synthetic */ z52(h62 h62Var, go5 go5Var, byte b) {
        this.a = b;
        this.b = h62Var;
        this.c = go5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        go5 go5Var = this.c;
        h62 h62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((vn2) go5Var).y();
                } catch (Exception unused) {
                }
                ul.e3(new z52(h62Var, go5Var, (byte) 1));
                break;
            default:
                h62Var.i0(go5Var);
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class zc7 implements fy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr b;
    public final /* synthetic */ kn6 c;
    public final /* synthetic */ p67 d;

    public /* synthetic */ zc7(jr jrVar, kn6 kn6Var, p67 p67Var, byte b) {
        this.a = b;
        this.b = jrVar;
        this.c = kn6Var;
        this.d = p67Var;
    }

    @Override // fy2
    public final void accept(Object obj) {
        byte b = this.a;
        p67 p67Var = this.d;
        kn6 kn6Var = this.c;
        jr jrVar = this.b;
        bd7 bd7Var = (bd7) obj;
        switch (b) {
            case 0:
                bd7Var.v(jrVar.b, (xc7) jrVar.c, kn6Var, p67Var);
                break;
            default:
                bd7Var.t(jrVar.b, (xc7) jrVar.c, kn6Var, p67Var);
                break;
        }
    }
}

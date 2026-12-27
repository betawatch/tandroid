// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ya7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb7 b;
    public final /* synthetic */ kw8 c;

    public /* synthetic */ ya7(eb7 eb7Var, kw8 kw8Var, byte b) {
        this.a = b;
        this.b = eb7Var;
        this.c = kw8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kw8 kw8Var = this.c;
        eb7 eb7Var = this.b;
        switch (b) {
            case 0:
                eb7Var.p.I(eb7Var.f0(kw8Var));
                eb7Var.l.w(kw8Var.q().a(17) ? kw8Var.y0() : nud.a);
                break;
            default:
                eb7Var.p.I(eb7Var.f0(kw8Var));
                break;
        }
    }
}

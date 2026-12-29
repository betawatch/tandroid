// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class xl0 implements lef {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl0 b;

    public /* synthetic */ xl0(zl0 zl0Var, byte b) {
        this.a = b;
        this.b = zl0Var;
    }

    @Override // lef
    public final void run() {
        byte b = this.a;
        zl0 zl0Var = this.b;
        switch (b) {
            case 0:
                if (!zl0Var.d.isEmpty()) {
                    zl0Var.s = true;
                    break;
                } else {
                    nf3 nf3Var = zl0Var.h;
                    nf3Var.getClass();
                    nf3Var.b();
                    nb3.c();
                    break;
                }
            case 1:
                zl0Var.r++;
                zl0Var.u();
                break;
            default:
                n55 n55Var = zl0Var.n;
                if (n55Var != null) {
                    n55Var.a();
                }
                zl0Var.d.clear();
                break;
        }
    }
}
